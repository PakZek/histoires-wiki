#!/usr/bin/env python3
"""Collecte des articles de Wikipédia FR vers pipeline/sources/<id>.json.

Par défaut, seuls les articles labellisés (AdQ, BA) sont retenus. Avec --non-labellises,
un article non labellisé demandé par --titres est accepté s'il passe un contrôle de
qualité (longueur, densité de références, pas de bandeau d'avertissement).

Pour chaque article retenu, le fichier source fige :
- le texte brut nettoyé (sans notes, références, liens externes…) ;
- l'identifiant de révision, pour que les citations restent vérifiables ;
- les images Wikimedia Commons sous licence autorisée, avec auteur et licence.

À lancer depuis une machine dont l'IP n'est pas limitée par Wikimedia (ton PC),
pas depuis un conteneur cloud partagé.

Exemples :
    python pipeline/fetch_articles.py --nombre 25
    python pipeline/fetch_articles.py --titres "Tour Eiffel" "Lascaux"
    python pipeline/fetch_articles.py --nombre 5 --labels adq --graine 7
    python pipeline/fetch_articles.py --non-labellises --titres "Stuxnet"
"""

from __future__ import annotations

import argparse
import html
import json
import random
import re
import sys
import time
import unicodedata
import urllib.error
import urllib.parse
import urllib.request
from pathlib import Path
from typing import Callable

sys.path.insert(0, str(Path(__file__).resolve().parent))
from validate import (  # noqa: E402
    DOSSIER_SOURCES,
    HOTES_IMAGES,
    LICENCES_AUTORISEES,
    LICENCES_DOMAINE_PUBLIC,
    compter_mots,
)

API = "https://fr.wikipedia.org/w/api.php"
# Politique Wikimedia : User-Agent descriptif avec un moyen de contact.
USER_AGENT = "histoires-wiki/0.1 (https://github.com/PakZek/histoires-wiki) python-urllib"

CATEGORIES_LABELS = {
    "adq": "Catégorie:Article de qualité",
    "ba": "Catégorie:Bon article",
}

# Sections de fin d'article qui ne racontent rien : on coupe le texte à la première rencontrée.
SECTIONS_EXCLUES = {
    "notes et références",
    "notes",
    "références",
    "sources",
    "bibliographie",
    "voir aussi",
    "articles connexes",
    "liens externes",
    "annexes",
    "lien externe",
    "galerie",
}

# Contrôle des articles non labellisés : à défaut de relecture par la communauté, on exige
# un article long, dense en références, sans bandeau ni passage douteux en nombre.
MIN_MOTS_NON_LABELLISE = 2500
MOTS_PAR_REFERENCE_MAX = 150  # au moins une référence pour 150 mots
MAX_REFERENCES_NECESSAIRES = 3
# Catégories de maintenance posées par les bandeaux d'avertissement (comparaison en minuscules).
BANDEAUX_REFUSES = (
    "à sourcer",
    "manquant de références",
    "non neutre",
    "neutralité",
    "partialité",
    "travail inédit",
    "à recycler",
    "à vérifier",
    "admissibilité",
    "promotionnel",
    "publicitaire",
)
_REFERENCE = re.compile(r"<ref[\s>/]|\{\{\s*(?:sfn|harvsp|harvnb)\b", re.IGNORECASE)
_REFERENCE_NECESSAIRE = re.compile(
    r"\{\{\s*(?:référence nécessaire|refnec|réf nec|ref nec|citation nécessaire)\s*[|}]", re.IGNORECASE
)

MIN_MOTS_DEFAUT = 1500  # assez de matière pour 5 min de lecture
MAX_MOTS_DEFAUT = 15000  # au-delà, la condensation devient trop sélective
MIN_LARGEUR_IMAGE = 600  # écarte icônes, drapeaux et logos
MAX_IMAGES = 15
LARGEUR_VIGNETTE = 1080  # largeur demandée à Commons (écran de téléphone)
MIMES_IMAGES = {"image/jpeg", "image/png", "image/webp", "image/tiff"}

_TITRE_SECTION = re.compile(r"^(={2,})\s*(.+?)\s*\1\s*$")
_BALISES = re.compile(r"<[^>]+>")
_ESPACES = re.compile(r"[ \t ]+")
_LIGNES_VIDES = re.compile(r"\n{3,}")


class ErreurWiki(RuntimeError):
    pass


class ClientWiki:
    """Client minimal et poli pour l'API Action de MediaWiki (requêtes séquentielles)."""

    def __init__(
        self,
        pause: float = 1.0,
        tentatives: int = 5,
        ouvrir: Callable = urllib.request.urlopen,
        dormir: Callable[[float], None] = time.sleep,
    ) -> None:
        self.pause = pause
        self.tentatives = tentatives
        self._ouvrir = ouvrir
        self._dormir = dormir

    def appeler(self, params: dict) -> dict:
        params = {"format": "json", "formatversion": "2", "maxlag": "5", **params}
        url = f"{API}?{urllib.parse.urlencode(params)}"
        requete = urllib.request.Request(url, headers={"User-Agent": USER_AGENT})
        attente = 5.0
        for essai in range(1, self.tentatives + 1):
            self._dormir(self.pause)
            try:
                with self._ouvrir(requete, timeout=30) as reponse:
                    donnees = json.loads(reponse.read().decode("utf-8"))
            except urllib.error.HTTPError as exc:
                if exc.code in (429, 500, 502, 503, 504) and essai < self.tentatives:
                    delai = _retry_after(exc) or attente
                    print(f"  … HTTP {exc.code}, nouvel essai dans {delai:.0f} s", file=sys.stderr)
                    self._dormir(delai)
                    attente *= 2
                    continue
                raise ErreurWiki(f"HTTP {exc.code} sur {url}") from exc
            except (urllib.error.URLError, TimeoutError, json.JSONDecodeError) as exc:
                if essai < self.tentatives:
                    self._dormir(attente)
                    attente *= 2
                    continue
                raise ErreurWiki(f"échec réseau sur {url} : {exc}") from exc

            erreur = donnees.get("error")
            if erreur:
                if erreur.get("code") == "maxlag" and essai < self.tentatives:
                    self._dormir(attente)
                    attente *= 2
                    continue
                raise ErreurWiki(f"erreur API {erreur.get('code')} : {erreur.get('info')}")
            return donnees
        raise ErreurWiki(f"abandon après {self.tentatives} tentatives sur {url}")


def _retry_after(exc: urllib.error.HTTPError) -> float | None:
    valeur = exc.headers.get("Retry-After") if exc.headers else None
    try:
        return float(valeur) if valeur else None
    except ValueError:
        return None


# --- Sélection --------------------------------------------------------------


def lister_membres(client: ClientWiki, categorie: str) -> list[str]:
    titres: list[str] = []
    params = {
        "action": "query",
        "list": "categorymembers",
        "cmtitle": categorie,
        "cmnamespace": "0",
        "cmtype": "page",
        "cmlimit": "max",
    }
    while True:
        donnees = client.appeler(params)
        titres += [m["title"] for m in donnees.get("query", {}).get("categorymembers", [])]
        suite = donnees.get("continue")
        if not suite:
            return titres
        params = {**params, **suite}


def est_candidat(titre: str) -> bool:
    """Écarte les listes et chronologies, qui ne se racontent pas."""
    t = titre.lower()
    return not (t.startswith("liste ") or t.startswith("chronologie ") or t.startswith("discographie "))


# --- Extraction -------------------------------------------------------------


def recuperer_article(client: ClientWiki, titre: str) -> dict | None:
    donnees = client.appeler(
        {
            "action": "query",
            "titles": titre,
            "redirects": "1",
            "prop": "extracts|revisions|categories|pageprops",
            "explaintext": "1",
            "exsectionformat": "wiki",
            "rvprop": "ids",
            "clshow": "!hidden",
            "cllimit": "max",
        }
    )
    pages = donnees.get("query", {}).get("pages", [])
    if not pages or pages[0].get("missing") or pages[0].get("invalid"):
        return None
    page = pages[0]
    revisions = page.get("revisions") or []
    if not revisions or not page.get("extract"):
        return None
    return {
        "titre": page["title"],
        "revision": revisions[0]["revid"],
        "texte_brut": page["extract"],
        "categories": [c["title"].removeprefix("Catégorie:") for c in page.get("categories", [])],
        "image_principale": (page.get("pageprops") or {}).get("page_image_free"),
    }


def controler_qualite(client: ClientWiki, titre: str) -> dict:
    """Label, nombre de références et bandeaux d'avertissement, lus dans le wikitexte."""
    donnees = client.appeler(
        {
            "action": "query",
            "titles": titre,
            "redirects": "1",
            "prop": "revisions|categories",
            "rvprop": "content",
            "rvslots": "main",
            "cllimit": "max",
        }
    )
    pages = donnees.get("query", {}).get("pages", [])
    page = pages[0] if pages else {}
    revisions = page.get("revisions") or [{}]
    wikitexte = revisions[0].get("slots", {}).get("main", {}).get("content", "")
    categories = [c["title"].removeprefix("Catégorie:") for c in page.get("categories", [])]
    label = "adq" if "Article de qualité" in categories else "ba" if "Bon article" in categories else None
    return {
        "label": label,
        "nb_references": len(_REFERENCE.findall(wikitexte)),
        "references_necessaires": len(_REFERENCE_NECESSAIRE.findall(wikitexte)),
        "bandeaux": sorted(c for c in categories if any(b in c.lower() for b in BANDEAUX_REFUSES)),
    }


def refus_qualite(qualite: dict, nb_mots: int) -> str | None:
    """Raison de refuser un article non labellisé, ou None s'il passe le contrôle."""
    if qualite["label"]:
        return None
    if nb_mots < MIN_MOTS_NON_LABELLISE:
        return f"non labellisé et {nb_mots} mots (minimum {MIN_MOTS_NON_LABELLISE})"
    if qualite["bandeaux"]:
        return "bandeau : " + ", ".join(qualite["bandeaux"])
    if qualite["references_necessaires"] > MAX_REFERENCES_NECESSAIRES:
        return f"{qualite['references_necessaires']} « référence nécessaire » (maximum {MAX_REFERENCES_NECESSAIRES})"
    if qualite["nb_references"] * MOTS_PAR_REFERENCE_MAX < nb_mots:
        return f"{qualite['nb_references']} références pour {nb_mots} mots (minimum 1 pour {MOTS_PAR_REFERENCE_MAX})"
    return None


def nettoyer_texte(extrait: str) -> str:
    """Coupe les sections de fin (notes, références…) et normalise les blancs."""
    lignes_gardees: list[str] = []
    for ligne in extrait.splitlines():
        m = _TITRE_SECTION.match(ligne.strip())
        if m and len(m.group(1)) == 2 and m.group(2).strip().lower() in SECTIONS_EXCLUES:
            break
        lignes_gardees.append(_ESPACES.sub(" ", ligne).strip())
    # Titres de section restés sans contenu en fin de texte (tableaux retirés par l'API).
    while lignes_gardees and (not lignes_gardees[-1] or _TITRE_SECTION.match(lignes_gardees[-1])):
        lignes_gardees.pop()
    texte = "\n".join(lignes_gardees)
    return _LIGNES_VIDES.sub("\n\n", texte).strip()


def recuperer_images(client: ClientWiki, titre: str) -> list[dict]:
    """Toutes les images de l'article avec leurs métadonnées.

    L'API ne renvoie les métadonnées (imageinfo) que par paquets : il faut suivre
    `continue` et fusionner les pages par titre, sinon la majorité des images arrive
    sans `imagerepository` ni `imageinfo`.
    """
    params = {
        "action": "query",
        "titles": titre,
        "redirects": "1",
        "generator": "images",
        "gimlimit": "max",
        "prop": "imageinfo",
        "iiprop": "url|extmetadata|mime|size",
        "iiurlwidth": str(LARGEUR_VIGNETTE),
        "iiextmetadatafilter": "LicenseShortName|Artist",
    }
    pages: dict[str, dict] = {}
    while True:
        donnees = client.appeler(params)
        for page in donnees.get("query", {}).get("pages", []):
            fusion = pages.setdefault(page["title"], {})
            for cle, valeur in page.items():
                if valeur not in (None, [], {}) or cle not in fusion:
                    fusion[cle] = valeur
        suite = donnees.get("continue")
        if not suite:
            return list(pages.values())
        params = {**params, **suite}


def sans_parametres(url: str) -> str:
    """Retire la query string (Wikimedia ajoute des paramètres de suivi utm_*)."""
    return urllib.parse.urlunsplit(urllib.parse.urlsplit(url)._replace(query="", fragment=""))


_AUTEUR_INCONNU = re.compile(r"^auteur inconnu\s*unknown author$", re.IGNORECASE)


def texte_sans_html(valeur: str) -> str:
    texte = _ESPACES.sub(" ", html.unescape(_BALISES.sub(" ", valeur))).strip()
    return "Auteur inconnu" if _AUTEUR_INCONNU.match(texte) else texte


def filtrer_images(pages: list[dict], image_principale: str | None) -> list[dict]:
    """Ne garde que les images Commons, assez grandes, sous licence autorisée, avec auteur."""
    retenues: list[dict] = []
    for page in pages:
        if page.get("imagerepository") != "shared":  # fichier local à fr.wikipedia, pas Commons
            continue
        infos = (page.get("imageinfo") or [{}])[0]
        if infos.get("mime") not in MIMES_IMAGES:
            continue
        if (infos.get("width") or 0) < MIN_LARGEUR_IMAGE:
            continue
        meta = infos.get("extmetadata") or {}
        licence = texte_sans_html((meta.get("LicenseShortName") or {}).get("value", ""))
        auteur = texte_sans_html((meta.get("Artist") or {}).get("value", ""))
        if not LICENCES_AUTORISEES.match(licence):
            continue
        if not auteur:
            # Domaine public : l'attribution n'est pas exigée, on l'indique honnêtement.
            if not LICENCES_DOMAINE_PUBLIC.match(licence):
                continue
            auteur = "Auteur inconnu"
        url = sans_parametres(infos.get("thumburl") or infos.get("url") or "")
        page_commons = infos.get("descriptionurl") or ""
        if not url.startswith(HOTES_IMAGES):
            continue
        if not page_commons.startswith("https://commons.wikimedia.org/wiki/File:"):
            continue
        fichier = page["title"].split(":", 1)[-1]
        retenues.append(
            {
                "fichier": fichier,
                "url": url,
                "largeur": infos.get("thumbwidth") or infos.get("width"),
                "hauteur": infos.get("thumbheight") or infos.get("height"),
                "auteur": auteur,
                "licence": licence,
                "page_commons": page_commons,
            }
        )

    principale = (image_principale or "").replace("_", " ")
    retenues.sort(key=lambda img: (img["fichier"].replace("_", " ") != principale, img["fichier"]))
    retenues = retenues[:MAX_IMAGES]
    for i, image in enumerate(retenues, start=1):
        image["id"] = f"img{i}"
    return retenues


# --- Assemblage -------------------------------------------------------------


def slugifier(titre: str) -> str:
    titre = re.sub(r"['\u2019\u2018]", " ", titre)  # « d’Austerlitz » → « d Austerlitz »
    ascii_ = unicodedata.normalize("NFKD", titre).encode("ascii", "ignore").decode("ascii")
    return re.sub(r"[^a-z0-9]+", "-", ascii_.lower()).strip("-")


def construire_source(
    article: dict, texte: str, images: list[dict], label: str | None, qualite: dict | None = None
) -> dict:
    titre = article["titre"]
    source = {
        "id": slugifier(titre),
        "titre": titre,
        "url": "https://fr.wikipedia.org/wiki/" + urllib.parse.quote(titre.replace(" ", "_")),
        "revision": article["revision"],
        "label": label,
        "categories": article["categories"],
        "nb_mots": compter_mots(texte),
        "texte": texte,
        "images": images,
    }
    if qualite is not None:
        source["qualite"] = {k: v for k, v in qualite.items() if k != "label"}
    return source


def collecter(
    client: ClientWiki,
    titre: str,
    label: str | None,
    min_mots: int,
    max_mots: int,
    non_labellises: bool = False,
) -> tuple[dict | None, str]:
    """Retourne (source, raison). source vaut None si l'article est écarté."""
    article = recuperer_article(client, titre)
    if article is None:
        return None, "introuvable ou vide"
    texte = nettoyer_texte(article["texte_brut"])
    nb_mots = compter_mots(texte)
    if not min_mots <= nb_mots <= max_mots:
        return None, f"{nb_mots} mots (bornes {min_mots}-{max_mots})"
    qualite = None
    if label is None:  # titre demandé : label inconnu, on le lit sur l'article
        qualite = controler_qualite(client, article["titre"])
        label = qualite["label"]
        if label is None:
            if not non_labellises:
                return None, "non labellisé (accepter avec --non-labellises)"
            refus = refus_qualite(qualite, nb_mots)
            if refus:
                return None, refus
    images = filtrer_images(recuperer_images(client, article["titre"]), article["image_principale"])
    etiquette = label or f"non labellisé, {qualite['nb_references']} réf."
    return (
        construire_source(article, texte, images, label, qualite),
        f"{nb_mots} mots, {len(images)} image(s), {etiquette}",
    )


def ecrire_source(source: dict, dossier: Path) -> Path:
    dossier.mkdir(parents=True, exist_ok=True)
    chemin = dossier / f"{source['id']}.json"
    chemin.write_text(json.dumps(source, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    return chemin


def main(argv: list[str] | None = None, client: ClientWiki | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    parser.add_argument("--nombre", type=int, default=25, help="articles à collecter (défaut 25)")
    parser.add_argument("--labels", default="adq,ba", help="adq, ba ou adq,ba (défaut)")
    parser.add_argument("--titres", nargs="+", help="collecter ces titres précis au lieu d'un tirage")
    parser.add_argument("--graine", type=int, default=None, help="graine du tirage aléatoire (reproductible)")
    parser.add_argument("--min-mots", type=int, default=MIN_MOTS_DEFAUT)
    parser.add_argument("--max-mots", type=int, default=MAX_MOTS_DEFAUT)
    parser.add_argument("--sortie", type=Path, default=DOSSIER_SOURCES)
    parser.add_argument("--forcer", action="store_true", help="réécrire les sources déjà présentes")
    parser.add_argument("--pause", type=float, default=1.0, help="secondes entre deux requêtes")
    parser.add_argument(
        "--non-labellises",
        action="store_true",
        help="avec --titres : accepter un article non labellisé s'il passe le contrôle de qualité",
    )
    args = parser.parse_args(argv)

    client = client or ClientWiki(pause=args.pause)

    if args.titres:
        candidats = [(t, None) for t in args.titres]
        objectif = len(candidats)
    else:
        labels = [l.strip() for l in args.labels.split(",") if l.strip()]
        inconnus = set(labels) - set(CATEGORIES_LABELS)
        if inconnus:
            parser.error(f"label(s) inconnu(s) : {', '.join(sorted(inconnus))}")
        candidats = []
        for label in labels:
            membres = [t for t in lister_membres(client, CATEGORIES_LABELS[label]) if est_candidat(t)]
            print(f"{CATEGORIES_LABELS[label]} : {len(membres)} candidats")
            candidats += [(t, label) for t in membres]
        random.Random(args.graine).shuffle(candidats)
        objectif = args.nombre

    deja = {p.stem for p in args.sortie.glob("*.json")} if args.sortie.exists() else set()
    ecrits = 0
    for titre, label in candidats:
        if ecrits >= objectif:
            break
        if slugifier(titre) in deja and not args.forcer:
            print(f"= {titre} : déjà collecté")
            if args.titres:
                objectif -= 1  # titre demandé explicitement et déjà présent : rien à faire
            continue
        try:
            source, raison = collecter(client, titre, label, args.min_mots, args.max_mots, args.non_labellises)
        except ErreurWiki as exc:
            print(f"✗ {titre} : {exc}", file=sys.stderr)
            continue
        if source is None:
            print(f"- {titre} : écarté ({raison})")
            continue
        chemin = ecrire_source(source, args.sortie)
        ecrits += 1
        print(f"✓ {titre} → {chemin.name} ({raison})")

    print(f"\n{ecrits}/{objectif} source(s) écrite(s) dans {args.sortie}")
    return 0 if ecrits >= objectif else 1


if __name__ == "__main__":
    sys.exit(main())
