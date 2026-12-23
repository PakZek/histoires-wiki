import copy
import json
import sys
from pathlib import Path

import pytest

sys.path.insert(0, str(Path(__file__).resolve().parent.parent))

import validate  # noqa: E402

PHRASE = (
    "La tour fut construite en deux ans par l'entreprise de Gustave Eiffel "
    "pour l'Exposition universelle de 1889 à Paris"
)
NB_CARTES = 18
MOTS_CARTE = 60
REVISION = 123456789


def texte_carte(i: int) -> str:
    # 60 mots exactement.
    return " ".join([f"mot{i}"] * MOTS_CARTE)


def extrait(i: int) -> str:
    return f"Fait numéro {i} : {PHRASE}."


@pytest.fixture
def source() -> dict:
    texte = " ".join(extrait(i) for i in range(1, NB_CARTES + 1))
    return {"id": "tour-eiffel", "revision": REVISION, "texte": texte}


@pytest.fixture
def histoire() -> dict:
    return {
        "id": "tour-eiffel",
        "titre": "La tour de trois cents mètres",
        "theme": "Architecture",
        "url_source": "https://fr.wikipedia.org/wiki/Tour_Eiffel",
        "revision_wiki": REVISION,
        "licence_texte": "CC BY-SA 4.0",
        "duree_min": 5,
        "couverture": "img1",
        "cartes": [
            {"texte": texte_carte(i), "extrait_source": extrait(i), **({"image": "img1"} if i == 1 else {})}
            for i in range(1, NB_CARTES + 1)
        ],
        "images": [
            {
                "id": "img1",
                "url": "https://upload.wikimedia.org/wikipedia/commons/a/a8/Tour_Eiffel.jpg",
                "auteur": "Benh Lieu Song",
                "licence": "CC BY-SA 3.0",
                "page_commons": "https://commons.wikimedia.org/wiki/File:Tour_Eiffel.jpg",
            }
        ],
    }


@pytest.fixture(scope="module")
def validateur():
    return validate.charger_schema()


def erreurs(histoire, source, validateur, nom="tour-eiffel"):
    return validate.valider_histoire(histoire, source, validateur, nom_fichier=nom)


def test_histoire_valide(histoire, source, validateur):
    assert erreurs(histoire, source, validateur) == []


def test_extrait_inexact_rejete(histoire, source, validateur):
    histoire["cartes"][3]["extrait_source"] = extrait(4).replace("deux ans", "trois ans")
    assert any("carte 4" in e and "citation non exacte" in e for e in erreurs(histoire, source, validateur))


def test_apostrophe_et_espaces_typographiques_toleres(histoire, source, validateur):
    histoire["cartes"][0]["extrait_source"] = extrait(1).replace("'", "’").replace(" :", " :")
    assert erreurs(histoire, source, validateur) == []


def test_extrait_trop_court_rejete(histoire, source, validateur):
    histoire["cartes"][0]["extrait_source"] = "Fait numéro 1"
    assert any("trop court" in e for e in erreurs(histoire, source, validateur))


def test_extrait_trop_long_rejete(histoire, source, validateur):
    histoire["cartes"][0]["extrait_source"] = "x" * 801
    assert any("carte 1" in e and "trop long" in e for e in erreurs(histoire, source, validateur))


def test_revision_differente_rejetee(histoire, source, validateur):
    source["revision"] = REVISION + 1
    assert any("revision_wiki" in e for e in erreurs(histoire, source, validateur))


def test_source_absente_rejetee(histoire, validateur):
    assert any("source introuvable" in e for e in erreurs(histoire, None, validateur))


@pytest.mark.parametrize("licence", ["CC BY-NC 4.0", "CC BY-ND 4.0", "Fair use", "GFDL", ""])
def test_licence_interdite_rejetee(histoire, source, validateur, licence):
    histoire["images"][0]["licence"] = licence
    assert erreurs(histoire, source, validateur) != []


@pytest.mark.parametrize("licence", ["Public domain", "CC0", "CC0 1.0", "CC BY 2.0", "CC BY-SA 4.0"])
def test_licence_autorisee_acceptee(histoire, source, validateur, licence):
    histoire["images"][0]["licence"] = licence
    assert erreurs(histoire, source, validateur) == []


def test_image_inconnue_rejetee(histoire, source, validateur):
    histoire["cartes"][2]["image"] = "img9"
    assert any("img9" in e for e in erreurs(histoire, source, validateur))


def test_couverture_inconnue_rejetee(histoire, source, validateur):
    histoire["couverture"] = "absente"
    assert any("couverture" in e for e in erreurs(histoire, source, validateur))


def test_image_en_double_rejetee(histoire, source, validateur):
    histoire["images"].append(copy.deepcopy(histoire["images"][0]))
    assert any("en double" in e for e in erreurs(histoire, source, validateur))


def test_trop_peu_de_cartes_rejete(histoire, source, validateur):
    histoire["cartes"] = histoire["cartes"][:10]
    histoire["duree_min"] = 3
    assert any("10 cartes" in e for e in erreurs(histoire, source, validateur))


@pytest.mark.parametrize("nb_mots", [44, 76])
def test_longueur_carte_hors_bornes_rejetee(histoire, source, validateur, nb_mots):
    histoire["cartes"][5]["texte"] = " ".join(["mot"] * nb_mots)
    assert any("carte 6" in e and "mots" in e for e in erreurs(histoire, source, validateur))


def test_duree_incoherente_rejetee(histoire, source, validateur):
    histoire["duree_min"] = 7
    assert any("duree_min" in e for e in erreurs(histoire, source, validateur))


def test_id_different_du_fichier_rejete(histoire, source, validateur):
    assert any("nom de fichier" in e for e in erreurs(histoire, source, validateur, nom="autre"))


def test_champ_inconnu_rejete_par_schema(histoire, source, validateur):
    histoire["note_auteur"] = "x"
    assert any(e.startswith("schéma") for e in erreurs(histoire, source, validateur))


def test_url_source_hors_wikipedia_fr_rejetee(histoire, source, validateur):
    histoire["url_source"] = "https://en.wikipedia.org/wiki/Eiffel_Tower"
    assert any("url_source" in e for e in erreurs(histoire, source, validateur))


def test_image_hors_upload_wikimedia_rejetee(histoire, source, validateur):
    histoire["images"][0]["url"] = "https://exemple.com/tour.jpg"
    assert any(e.startswith("schéma") for e in erreurs(histoire, source, validateur))


# --- index ---------------------------------------------------------------

RAPPORT_OK = {"verdict": "corrigee", "revision_wiki": REVISION}


def entree(histoire, **surcharges):
    return {"id": "tour-eiffel", "titre": histoire["titre"], "theme": histoire["theme"], **surcharges}


def test_index_coherent(histoire):
    index = {"version": 1, "histoires": [entree(histoire)]}
    assert validate.valider_index(index, {"tour-eiffel": histoire}, {"tour-eiffel": RAPPORT_OK}) == []


def test_index_histoire_verifiee_manquante(histoire):
    index = {"version": 1, "histoires": []}
    erreurs = validate.valider_index(index, {"tour-eiffel": histoire}, {"tour-eiffel": RAPPORT_OK})
    assert any("absente de l'index" in e for e in erreurs)


def test_index_histoire_non_verifiee_hors_index_toleree(histoire):
    index = {"version": 1, "histoires": []}
    assert validate.valider_index(index, {"tour-eiffel": histoire}, {}) == []


@pytest.mark.parametrize(
    "rapport",
    [None, {"verdict": "rejetee", "revision_wiki": REVISION}, {"verdict": "publiable", "revision_wiki": REVISION + 1}],
)
def test_index_refuse_histoire_sans_rapport_publiable(histoire, rapport):
    index = {"version": 1, "histoires": [entree(histoire)]}
    rapports = {"tour-eiffel": rapport} if rapport else {}
    erreurs = validate.valider_index(index, {"tour-eiffel": histoire}, rapports)
    assert any("sans rapport de vérification publiable" in e for e in erreurs)


def test_index_fichier_manquant():
    index = {"version": 1, "histoires": [{"id": "fantome", "titre": "x", "theme": "Histoire"}]}
    assert any("fichier absent" in e for e in validate.valider_index(index, {}, {}))


def test_index_titre_divergent(histoire):
    index = {"version": 1, "histoires": [entree(histoire, titre="Autre")]}
    erreurs = validate.valider_index(index, {"tour-eiffel": histoire}, {"tour-eiffel": RAPPORT_OK})
    assert any("titre" in e for e in erreurs)


def test_index_vide_valide():
    assert validate.valider_index({"version": 0, "histoires": []}, {}, {}) == []


def test_image_avec_parametres_rejetee(histoire, source, validateur):
    histoire["images"][0]["url"] += "?utm_source=fr.wikipedia.org"
    assert any(e.startswith("schéma") for e in erreurs(histoire, source, validateur))


def test_theme_hors_liste_rejete(histoire, source, validateur):
    histoire["theme"] = "Divers"
    assert any("theme" in e for e in erreurs(histoire, source, validateur))


# --- CLI -----------------------------------------------------------------


def test_cli_fichier_valide_et_invalide(tmp_path, histoire, source, capsys):
    sources = tmp_path / "sources"
    sources.mkdir()
    (sources / "tour-eiffel.json").write_text(json.dumps(source), encoding="utf-8")
    bon = tmp_path / "tour-eiffel.json"
    bon.write_text(json.dumps(histoire), encoding="utf-8")
    assert validate.main([str(bon), "--sources", str(sources)]) == 0

    histoire["cartes"][0]["extrait_source"] = "Phrase qui n'existe pas dans l'article source."
    bon.write_text(json.dumps(histoire), encoding="utf-8")
    assert validate.main([str(bon), "--sources", str(sources)]) == 1
    assert "citation non exacte" in capsys.readouterr().out


def test_total_mots_plafonne(histoire, source, validateur):
    # 18 cartes × 70 mots = 1 260 mots > 1 200
    for c in histoire["cartes"]:
        c["texte"] = " ".join(["mot"] * 70)
    erreurs_ = erreurs(histoire, source, validateur)
    assert any("mots au total" in e for e in erreurs_)
