import json
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent.parent))
sys.path.insert(0, str(Path(__file__).resolve().parent))

import pytest  # noqa: E402

import build_index  # noqa: E402
import validate  # noqa: E402
from test_validate import REVISION, histoire, source  # noqa: E402,F401  (fixtures partagées)


@pytest.fixture
def dossiers(tmp_path, histoire, source):
    d = {nom: tmp_path / nom for nom in ("stories", "sources", "rapports")}
    for chemin in d.values():
        chemin.mkdir()

    def ecrire(dossier, id_, contenu):
        (d[dossier] / f"{id_}.json").write_text(json.dumps(contenu, ensure_ascii=False), encoding="utf-8")

    ecrire("stories", "tour-eiffel", histoire)
    ecrire("sources", "tour-eiffel", source)
    d["ecrire"] = ecrire
    return d


def construire(d, index_actuel=None):
    return build_index.construire_index(d["stories"], d["sources"], d["rapports"], index_actuel)


def test_histoire_non_verifiee_exclue(dossiers):
    index, ecartees = construire(dossiers)
    assert index == {"version": 0, "histoires": []}
    assert ecartees == ["tour-eiffel : pas de rapport de vérification publiable"]


def test_histoire_verifiee_incluse_et_version_incrementee(dossiers, histoire):
    dossiers["ecrire"]("rapports", "tour-eiffel", {"verdict": "publiable", "revision_wiki": REVISION})
    index, ecartees = construire(dossiers, {"version": 3, "histoires": []})
    assert ecartees == []
    assert index["version"] == 4
    assert index["histoires"] == [
        {
            "id": "tour-eiffel",
            "titre": histoire["titre"],
            "theme": "Architecture",
            "duree_min": 5,
            "nb_cartes": 18,
            "couverture_url": histoire["images"][0]["url"],
        }
    ]
    # Rien n'a changé : même version.
    index2, _ = construire(dossiers, index)
    assert index2["version"] == 4


def test_histoire_rejetee_exclue(dossiers):
    dossiers["ecrire"]("rapports", "tour-eiffel", {"verdict": "rejetee", "revision_wiki": REVISION})
    index, _ = construire(dossiers)
    assert index["histoires"] == []


def test_histoire_invalide_exclue_meme_si_verifiee(dossiers, histoire):
    histoire["cartes"][0]["extrait_source"] = "Cette phrase n'existe pas dans la source de l'article."
    dossiers["ecrire"]("stories", "tour-eiffel", histoire)
    dossiers["ecrire"]("rapports", "tour-eiffel", {"verdict": "corrigee", "revision_wiki": REVISION})
    index, ecartees = construire(dossiers)
    assert index["histoires"] == []
    assert "erreur(s) de validation" in ecartees[0]


def test_index_produit_passe_validate(dossiers, histoire):
    dossiers["ecrire"]("rapports", "tour-eiffel", {"verdict": "publiable", "revision_wiki": REVISION})
    index, _ = construire(dossiers)
    rapports = validate.charger_rapports(dossiers["rapports"])
    assert validate.valider_index(index, {"tour-eiffel": histoire}, rapports) == []


def test_export_relecture_affiche_images_et_extraits(histoire):
    import export_relecture

    md = export_relecture.en_markdown(histoire)
    url = histoire["images"][0]["url"]
    assert md.count(f"]({url})") == 2  # couverture + carte 1
    assert md.count("<details><summary>Extrait source</summary>") == len(histoire["cartes"])
    assert histoire["cartes"][0]["extrait_source"] in md
