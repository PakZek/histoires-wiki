#!/usr/bin/env python3
"""Validation mécanique des histoires avant publication.

Bloque toute histoire qui ne respecte pas le contrat :
- schéma JSON (pipeline/schema/story.schema.json) ;
- nombre de cartes et longueur de chaque carte ;
- chaque `extrait_source` est une citation exacte du texte source figé, de 30 à 800 caractères ;
- la révision Wikipédia correspond à celle de la source ;
- les images ont une licence autorisée, un auteur, et sont référencées correctement ;
- content/index.json liste exactement les histoires vérifiées (rapport publiable ou corrigée).

Usage :
    python pipeline/validate.py                 # toutes les histoires + index
    python pipeline/validate.py content/stories/tour-eiffel.json

Code de sortie : 0 si tout est valide, 1 sinon.
"""

from __future__ import annotations

import argparse
import json
import re
import sys
import unicodedata
from pathlib import Path

from jsonschema import Draft202012Validator

RACINE = Path(__file__).resolve().parent.parent
SCHEMA_PATH = RACINE / "pipeline" / "schema" / "story.schema.json"
DOSSIER_HISTOIRES = RACINE / "content" / "stories"
DOSSIER_SOURCES = RACINE / "pipeline" / "sources"
INDEX_PATH = RACINE / "content" / "index.json"
DOSSIER_RAPPORTS = RACINE / "pipeline" / "rapports"
VERDICTS_PUBLIABLES = {"publiable", "corrigee"}

# Bornes dures. La cible donnée au générateur est plus étroite (50-70 mots, ~18 cartes).
MIN_CARTES = 15
MAX_CARTES = 20  # plafond validé en relecture humaine : pas plus long
MIN_MOTS_CARTE = 45
MAX_MOTS_CARTE = 75
MIN_CARACTERES_EXTRAIT = 30
# L'extrait est affiché au lecteur (fiche « Source ») : au-delà, la carte en dit trop ou
# l'extrait déborde de ce qu'elle utilise. Cible donnée au générateur : ≤ 500.
MAX_CARACTERES_EXTRAIT = 800
MAX_MOTS_TOTAL = 1200  # plafond validé en relecture humaine : ~5 min, pas plus long
MOTS_PAR_MINUTE = 220  # vitesse de lecture sur mobile, en français
TOLERANCE_DUREE_MIN = 1

# Licences Commons acceptées (valeur LicenseShortName), y compris les versions
# adaptées à un pays (« CC BY-SA 2.0 fr »). NC, ND, GFDL seule, fair use : refusées.
LICENCES_AUTORISEES = re.compile(
    r"^(Public domain|Domaine public|CC0( 1\.0)?|CC BY(-SA)? [1-4]\.[05]( [a-z]{2,3})?)$",
    re.IGNORECASE,
)
LICENCES_DOMAINE_PUBLIC = re.compile(r"^(Public domain|Domaine public|CC0( 1\.0)?)$", re.IGNORECASE)
# Hôtes de fichiers Wikimedia (thumb.wikimedia.org sert désormais les vignettes).
HOTES_IMAGES = ("https://upload.wikimedia.org/", "https://thumb.wikimedia.org/")

_ESPACES = re.compile(r"\s+")
_TRADUCTIONS_TYPO = str.maketrans(
    {
        "’": "'",  # apostrophe typographique
        "‘": "'",
        " ": " ",  # espace insécable
        " ": " ",  # espace fine insécable
        " ": " ",  # espace fine
    }
)


def normaliser(texte: str) -> str:
    """Normalisation minimale : Unicode NFC, apostrophes et espaces typographiques, blancs."""
    texte = unicodedata.normalize("NFC", texte).translate(_TRADUCTIONS_TYPO)
    return _ESPACES.sub(" ", texte).strip()


def compter_mots(texte: str) -> int:
    return len(re.findall(r"\S+", texte))


def charger_schema() -> Draft202012Validator:
    schema = json.loads(SCHEMA_PATH.read_text(encoding="utf-8"))
    Draft202012Validator.check_schema(schema)
    return Draft202012Validator(schema)


def valider_histoire(
    histoire: dict,
    source: dict | None,
    validateur: Draft202012Validator,
    nom_fichier: str | None = None,
) -> list[str]:
    """Retourne la liste des erreurs (vide si l'histoire est valide)."""
    erreurs = [
        f"schéma : {'/'.join(str(p) for p in e.absolute_path) or '<racine>'} : {e.message}"
        for e in sorted(validateur.iter_errors(histoire), key=lambda e: list(e.absolute_path))
    ]
    if erreurs:
        # Les contrôles suivants supposent une structure valide.
        return erreurs

    if nom_fichier is not None and histoire["id"] != nom_fichier:
        erreurs.append(f"id « {histoire['id']} » différent du nom de fichier « {nom_fichier} »")

    cartes = histoire["cartes"]
    if not MIN_CARTES <= len(cartes) <= MAX_CARTES:
        erreurs.append(f"{len(cartes)} cartes (attendu {MIN_CARTES}-{MAX_CARTES})")

    total_mots = 0
    for i, carte in enumerate(cartes, start=1):
        mots = compter_mots(carte["texte"])
        total_mots += mots
        if not MIN_MOTS_CARTE <= mots <= MAX_MOTS_CARTE:
            erreurs.append(f"carte {i} : {mots} mots (attendu {MIN_MOTS_CARTE}-{MAX_MOTS_CARTE})")
        if len(normaliser(carte["extrait_source"])) < MIN_CARACTERES_EXTRAIT:
            erreurs.append(
                f"carte {i} : extrait_source trop court (< {MIN_CARACTERES_EXTRAIT} caractères)"
            )
        if len(carte["extrait_source"]) > MAX_CARACTERES_EXTRAIT:
            erreurs.append(
                f"carte {i} : extrait_source trop long ({len(carte['extrait_source'])} caractères, "
                f"maximum {MAX_CARACTERES_EXTRAIT})"
            )

    if total_mots > MAX_MOTS_TOTAL:
        erreurs.append(f"{total_mots} mots au total (maximum {MAX_MOTS_TOTAL})")

    duree_estimee = total_mots / MOTS_PAR_MINUTE
    if abs(histoire["duree_min"] - duree_estimee) > TOLERANCE_DUREE_MIN:
        erreurs.append(
            f"duree_min = {histoire['duree_min']} mais {total_mots} mots "
            f"≈ {duree_estimee:.1f} min"
        )

    # Citations exactes contre la source figée.
    if source is None:
        erreurs.append("source introuvable : impossible de vérifier les extraits")
    else:
        if source.get("revision") != histoire["revision_wiki"]:
            erreurs.append(
                f"revision_wiki {histoire['revision_wiki']} ≠ révision de la source "
                f"{source.get('revision')}"
            )
        texte_source = normaliser(source.get("texte", ""))
        for i, carte in enumerate(cartes, start=1):
            if normaliser(carte["extrait_source"]) not in texte_source:
                erreurs.append(f"carte {i} : extrait_source absent du texte source (citation non exacte)")

    # Images : licences, unicité, références.
    ids_images: set[str] = set()
    for image in histoire["images"]:
        if image["id"] in ids_images:
            erreurs.append(f"image « {image['id']} » en double")
        ids_images.add(image["id"])
        if not LICENCES_AUTORISEES.match(image["licence"].strip()):
            erreurs.append(f"image « {image['id']} » : licence non autorisée « {image['licence']} »")
        if not image["auteur"].strip():
            erreurs.append(f"image « {image['id']} » : auteur vide")

    for i, carte in enumerate(cartes, start=1):
        if "image" in carte and carte["image"] not in ids_images:
            erreurs.append(f"carte {i} : image « {carte['image']} » inconnue")
    if "couverture" in histoire and histoire["couverture"] not in ids_images:
        erreurs.append(f"couverture « {histoire['couverture']} » inconnue")

    return erreurs


def est_verifiee(histoire: dict, rapport: dict | None) -> bool:
    """Une histoire est publiable si son rapport de vérification l'accepte pour la même révision."""
    return (
        rapport is not None
        and rapport.get("verdict") in VERDICTS_PUBLIABLES
        and rapport.get("revision_wiki") == histoire.get("revision_wiki")
    )


def charger_rapports(dossier: Path = DOSSIER_RAPPORTS) -> dict[str, dict]:
    if not dossier.exists():
        return {}
    return {p.stem: json.loads(p.read_text(encoding="utf-8")) for p in sorted(dossier.glob("*.json"))}


def valider_index(index: dict, histoires: dict[str, dict], rapports: dict[str, dict]) -> list[str]:
    """Vérifie que content/index.json liste exactement les histoires vérifiées, sans divergence.

    Une histoire présente dans content/stories mais pas encore vérifiée n'est pas une erreur :
    elle attend sa relecture et ne doit simplement pas être dans l'index.
    """
    erreurs: list[str] = []
    if not isinstance(index.get("version"), int) or index["version"] < 0:
        erreurs.append("index : « version » doit être un entier ≥ 0")
    entrees = index.get("histoires")
    if not isinstance(entrees, list):
        return erreurs + ["index : « histoires » doit être une liste"]

    verifiees = {id_ for id_, h in histoires.items() if est_verifiee(h, rapports.get(id_))}
    vus: set[str] = set()
    for entree in entrees:
        id_ = entree.get("id")
        if id_ in vus:
            erreurs.append(f"index : « {id_} » listé deux fois")
        vus.add(id_)
        histoire = histoires.get(id_)
        if histoire is None:
            erreurs.append(f"index : « {id_} » listé mais fichier absent")
            continue
        if id_ not in verifiees:
            erreurs.append(f"index : « {id_} » listé sans rapport de vérification publiable")
        for champ in ("titre", "theme"):
            if entree.get(champ) != histoire.get(champ):
                erreurs.append(f"index : « {id_} » : {champ} différent du fichier d'histoire")

    for id_ in sorted(verifiees - vus):
        erreurs.append(f"index : « {id_} » vérifiée mais absente de l'index (lancer build_index.py)")
    return erreurs


def charger_source(id_: str, dossier_sources: Path) -> dict | None:
    chemin = dossier_sources / f"{id_}.json"
    if not chemin.exists():
        return None
    return json.loads(chemin.read_text(encoding="utf-8"))


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    parser.add_argument("fichiers", nargs="*", type=Path, help="histoires à valider (défaut : toutes)")
    parser.add_argument("--sources", type=Path, default=DOSSIER_SOURCES, help="dossier des sources figées")
    args = parser.parse_args(argv)

    validateur = charger_schema()
    tout_valider = not args.fichiers
    fichiers = args.fichiers or sorted(DOSSIER_HISTOIRES.glob("*.json"))

    nb_erreurs = 0
    histoires: dict[str, dict] = {}
    for chemin in fichiers:
        try:
            histoire = json.loads(chemin.read_text(encoding="utf-8"))
        except (OSError, json.JSONDecodeError) as exc:
            print(f"✗ {chemin} : lecture impossible : {exc}")
            nb_erreurs += 1
            continue
        id_ = histoire.get("id") if isinstance(histoire, dict) else None
        source = charger_source(id_, args.sources) if isinstance(id_, str) else None
        erreurs = valider_histoire(histoire, source, validateur, nom_fichier=chemin.stem)
        if isinstance(id_, str):
            histoires[id_] = histoire
        if erreurs:
            nb_erreurs += len(erreurs)
            print(f"✗ {chemin}")
            for e in erreurs:
                print(f"    - {e}")
        else:
            print(f"✓ {chemin}")

    if tout_valider:
        if INDEX_PATH.exists():
            erreurs_index = valider_index(
                json.loads(INDEX_PATH.read_text(encoding="utf-8")), histoires, charger_rapports()
            )
        else:
            erreurs_index = ["index : content/index.json absent"]
        for e in erreurs_index:
            print(f"✗ {e}")
        nb_erreurs += len(erreurs_index)

    print(f"\n{len(fichiers)} histoire(s), {nb_erreurs} erreur(s).")
    return 1 if nb_erreurs else 0


if __name__ == "__main__":
    sys.exit(main())
