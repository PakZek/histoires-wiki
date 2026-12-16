#!/usr/bin/env python3
"""Exporte les histoires publiées en Markdown lisible dans relecture/<id>.md.

Chaque carte est suivie de son image (si elle en a une) et de l'extrait source
repliable, pour une relecture humaine sur téléphone via GitHub.

Usage :
    python pipeline/export_relecture.py
"""

from __future__ import annotations

import json
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import validate  # noqa: E402

DOSSIER_RELECTURE = validate.RACINE / "relecture"


def en_markdown(histoire: dict) -> str:
    images = {img["id"]: img for img in histoire["images"]}

    def bloc_image(id_: str) -> list[str]:
        img = images[id_]
        nom = img["page_commons"].split("File:", 1)[-1]
        return [
            f"![{nom}]({img['url']})",
            f"<sub>{img['auteur']} · {img['licence']} · [Commons]({img['page_commons']})</sub>",
            "",
        ]

    lignes = [f"# {histoire['titre']}", ""]
    if histoire.get("couverture") in images:
        lignes += bloc_image(histoire["couverture"])
    lignes += [
        f"*{histoire['theme']} · {histoire['duree_min']} min · {len(histoire['cartes'])} cartes* — "
        f"[article source]({histoire['url_source']}) (révision {histoire['revision_wiki']})",
        "",
    ]
    for n, carte in enumerate(histoire["cartes"], start=1):
        lignes += [f"## Carte {n}", "", carte["texte"], ""]
        if "image" in carte:
            lignes += bloc_image(carte["image"])
        lignes += [
            "<details><summary>Extrait source</summary>",
            "",
            f"> {carte['extrait_source']}",
            "",
            "</details>",
            "",
        ]
    return "\n".join(lignes)


def main() -> int:
    index = json.loads(validate.INDEX_PATH.read_text(encoding="utf-8"))
    DOSSIER_RELECTURE.mkdir(exist_ok=True)
    attendus = set()
    for entree in index["histoires"]:
        chemin_histoire = validate.DOSSIER_HISTOIRES / f"{entree['id']}.json"
        histoire = json.loads(chemin_histoire.read_text(encoding="utf-8"))
        sortie = DOSSIER_RELECTURE / f"{entree['id']}.md"
        sortie.write_text(en_markdown(histoire), encoding="utf-8")
        attendus.add(sortie.name)
        print(f"✓ {sortie.relative_to(validate.RACINE)}")
    for perime in DOSSIER_RELECTURE.glob("*.md"):
        if perime.name not in attendus:
            perime.unlink()
            print(f"- {perime.relative_to(validate.RACINE)} supprimé (plus dans l'index)")
    return 0


if __name__ == "__main__":
    sys.exit(main())
