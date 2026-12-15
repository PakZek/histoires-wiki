#!/usr/bin/env python3
"""Reconstruit content/index.json à partir des histoires vérifiées.

Une histoire entre dans l'index seulement si :
- elle passe validate.py ;
- son rapport pipeline/rapports/<id>.json a le verdict « publiable » ou « corrigee »
  pour la même révision Wikipédia.

La version de l'index augmente de 1 à chaque changement de contenu, pour que l'app
sache qu'elle doit se resynchroniser.

Usage :
    python pipeline/build_index.py
"""

from __future__ import annotations

import json
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import validate  # noqa: E402


def entree_index(histoire: dict) -> dict:
    images = {img["id"]: img["url"] for img in histoire["images"]}
    return {
        "id": histoire["id"],
        "titre": histoire["titre"],
        "theme": histoire["theme"],
        "duree_min": histoire["duree_min"],
        "nb_cartes": len(histoire["cartes"]),
        "couverture_url": images.get(histoire.get("couverture")),
    }


def construire_index(
    dossier_histoires: Path = validate.DOSSIER_HISTOIRES,
    dossier_sources: Path = validate.DOSSIER_SOURCES,
    dossier_rapports: Path = validate.DOSSIER_RAPPORTS,
    index_actuel: dict | None = None,
) -> tuple[dict, list[str]]:
    """Retourne (nouvel index, messages sur les histoires écartées)."""
    validateur = validate.charger_schema()
    rapports = validate.charger_rapports(dossier_rapports)
    entrees: list[dict] = []
    ecartees: list[str] = []

    for chemin in sorted(dossier_histoires.glob("*.json")):
        histoire = json.loads(chemin.read_text(encoding="utf-8"))
        id_ = histoire.get("id", chemin.stem)
        if not validate.est_verifiee(histoire, rapports.get(id_)):
            ecartees.append(f"{id_} : pas de rapport de vérification publiable")
            continue
        source = validate.charger_source(id_, dossier_sources)
        erreurs = validate.valider_histoire(histoire, source, validateur, nom_fichier=chemin.stem)
        if erreurs:
            ecartees.append(f"{id_} : {len(erreurs)} erreur(s) de validation")
            continue
        entrees.append(entree_index(histoire))

    entrees.sort(key=lambda e: (e["theme"], e["titre"]))
    precedent = index_actuel or {"version": 0, "histoires": []}
    version = precedent.get("version", 0)
    if entrees != precedent.get("histoires"):
        version += 1
    return {"version": version, "histoires": entrees}, ecartees


def main() -> int:
    actuel = (
        json.loads(validate.INDEX_PATH.read_text(encoding="utf-8"))
        if validate.INDEX_PATH.exists()
        else None
    )
    index, ecartees = construire_index(index_actuel=actuel)
    validate.INDEX_PATH.write_text(json.dumps(index, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    for message in ecartees:
        print(f"- {message}")
    print(f"index v{index['version']} : {len(index['histoires'])} histoire(s) publiée(s)")
    return 0


if __name__ == "__main__":
    sys.exit(main())
