"""Tests de fetch_articles.py avec des réponses d'API simulées (aucun accès réseau).

Les réponses imitent le format JSON `formatversion=2` de l'API Action de MediaWiki.
Elles sont construites à la main : le premier vrai appel se fait sur une machine
non limitée par Wikimedia.
"""

import io
import json
import sys
import urllib.error
import urllib.parse
from pathlib import Path

import pytest

sys.path.insert(0, str(Path(__file__).resolve().parent.parent))

import fetch_articles as fa  # noqa: E402

PARAGRAPHE = "La tour fut construite pour l'Exposition universelle de 1889 à Paris. " * 30  # 360 mots

EXTRAIT = f"""{PARAGRAPHE}

== Histoire ==
{PARAGRAPHE}

=== Construction ===
{PARAGRAPHE}

== Notes et références ==
Référence 1 qui ne doit pas apparaître.

== Liens externes ==
Site officiel.
"""


def image(titre, *, repo="shared", mime="image/jpeg", largeur=2000, licence="CC BY-SA 4.0", auteur="<a href='x'>Jean&nbsp;Dupont</a>"):
    nom = titre.split(":", 1)[1].replace(" ", "_")
    return {
        "title": titre,
        "imagerepository": repo,
        "imageinfo": [
            {
                "mime": mime,
                "width": largeur,
                "height": 1500,
                "url": f"https://upload.wikimedia.org/wikipedia/commons/a/ab/{nom}",
                "thumburl": f"https://upload.wikimedia.org/wikipedia/commons/thumb/a/ab/{nom}/1080px-{nom}",
                "thumbwidth": 1080,
                "thumbheight": 810,
                "descriptionurl": f"https://commons.wikimedia.org/wiki/File:{nom}",
                "extmetadata": {
                    "LicenseShortName": {"value": licence},
                    "Artist": {"value": auteur},
                },
            }
        ],
    }


class FausseAPI:
    """Remplace urllib.request.urlopen : route selon les paramètres de la requête."""

    def __init__(self, membres=None, articles=None, images=None, erreurs_http=0, qualite=None):
        self.membres = membres or {}
        self.qualite = qualite or {}
        self.articles = articles or {}
        self.images = images or {}
        self.erreurs_http = erreurs_http
        self.appels = []

    def __call__(self, requete, timeout=None):
        assert "histoires-wiki" in requete.get_header("User-agent")
        params = dict(urllib.parse.parse_qsl(urllib.parse.urlsplit(requete.full_url).query))
        self.appels.append(params)
        if self.erreurs_http:
            self.erreurs_http -= 1
            raise urllib.error.HTTPError(requete.full_url, 429, "Too Many Requests", {"Retry-After": "2"}, None)
        return io.BytesIO(json.dumps(self.repondre(params)).encode("utf-8"))

    def repondre(self, p):
        if p.get("list") == "categorymembers":
            titres = self.membres.get(p["cmtitle"], [])
            # Pagination : deux titres par page.
            debut = int(p.get("cmcontinue", 0))
            page = titres[debut : debut + 2]
            reponse = {"query": {"categorymembers": [{"title": t} for t in page]}}
            if debut + 2 < len(titres):
                reponse["continue"] = {"cmcontinue": str(debut + 2), "continue": "-||"}
            return reponse
        if p.get("generator") == "images":
            lots = self.images.get(p["titles"], [])
            if lots and isinstance(lots[0], list):
                # Réponse paginée : comme l'API réelle, les métadonnées arrivent par lots.
                i = int(p.get("iicontinue", 0))
                reponse = {"query": {"pages": lots[i]}}
                if i + 1 < len(lots):
                    reponse["continue"] = {"iicontinue": str(i + 1), "continue": "gimcontinue||"}
                return reponse
            return {"query": {"pages": lots}}
        titre = p.get("titles")
        if p.get("rvprop") == "content":
            # Contrôle de qualité : par défaut, un bon article bien référencé.
            categories, wikitexte = self.qualite.get(titre, (["Bon article"], "<ref>a</ref>" * 50))
            return {"query": {"pages": [{
                "title": titre,
                "revisions": [{"slots": {"main": {"content": wikitexte}}}],
                "categories": [{"title": "Catégorie:" + c} for c in categories],
            }]}}
        if titre is None:
            return {"batchcomplete": True}
        if titre not in self.articles:
            return {"query": {"pages": [{"title": titre, "missing": True}]}}
        return {"query": {"pages": [self.articles[titre]]}}


def article(titre, extrait=EXTRAIT, revid=42, image_principale="Tour_Eiffel.jpg"):
    return {
        "title": titre,
        "extract": extrait,
        "revisions": [{"revid": revid, "parentid": revid - 1}],
        "categories": [{"title": "Catégorie:Tour en France"}, {"title": "Catégorie:Monument à Paris"}],
        "pageprops": {"page_image_free": image_principale},
    }


def client(api):
    return fa.ClientWiki(pause=0, ouvrir=api, dormir=lambda s: None)


# --- fonctions pures --------------------------------------------------------


def test_nettoyer_texte_coupe_sections_de_fin():
    texte = fa.nettoyer_texte(EXTRAIT)
    assert "Référence 1" not in texte
    assert "Site officiel" not in texte
    assert "== Histoire ==" in texte
    assert "=== Construction ===" in texte
    assert " " not in texte
    assert "\n\n\n" not in texte


def test_nettoyer_texte_garde_sous_section_homonyme():
    # Une sous-section (niveau 3) nommée « Sources » ne coupe pas l'article.
    extrait = "Intro.\n\n== Histoire ==\nA.\n\n=== Sources ===\nB.\n\n== Bibliographie ==\nC."
    texte = fa.nettoyer_texte(extrait)
    assert "B." in texte and "C." not in texte


@pytest.mark.parametrize(
    "titre,attendu",
    [("Tour Eiffel", "tour-eiffel"), ("Grotte de Lascaux", "grotte-de-lascaux"), ("Œuvre d'art — Été", "uvre-d-art-ete"), ("Bataille d’Austerlitz", "bataille-d-austerlitz")],
)
def test_slugifier(titre, attendu):
    assert fa.slugifier(titre) == attendu


def test_slugifier_compatible_schema():
    import re

    assert re.fullmatch(r"[a-z0-9]+(-[a-z0-9]+)*", fa.slugifier("L'Île-de-France (région) !"))


@pytest.mark.parametrize("titre,ok", [("Tour Eiffel", True), ("Liste des rois de France", False), ("Chronologie de Paris", False)])
def test_est_candidat(titre, ok):
    assert fa.est_candidat(titre) is ok


def test_filtrer_images():
    pages = [
        image("Fichier:B_vue.jpg"),
        image("Fichier:Tour_Eiffel.jpg"),  # image principale → en premier
        image("Fichier:Local.jpg", repo="local"),  # hors Commons
        image("Fichier:Icone.png", largeur=120),  # trop petite
        image("Fichier:Carte.svg", mime="image/svg+xml"),
        image("Fichier:NC.jpg", licence="CC BY-NC 4.0"),
        image("Fichier:Anonyme.jpg", auteur="  "),
        image("Fichier:Domaine.jpg", licence="Public domain", auteur="Inconnu"),
    ]
    retenues = fa.filtrer_images(pages, "Tour_Eiffel.jpg")
    assert [i["fichier"] for i in retenues] == ["Tour_Eiffel.jpg", "B_vue.jpg", "Domaine.jpg"]
    assert [i["id"] for i in retenues] == ["img1", "img2", "img3"]
    assert retenues[0]["auteur"] == "Jean Dupont"
    assert retenues[0]["url"].startswith("https://upload.wikimedia.org/wikipedia/commons/thumb/")
    assert retenues[0]["largeur"] == 1080


def test_filtrer_images_plafond():
    pages = [image(f"Fichier:Img{i:02d}.jpg") for i in range(30)]
    assert len(fa.filtrer_images(pages, None)) == fa.MAX_IMAGES


# --- client HTTP ------------------------------------------------------------


def test_client_reessaie_sur_429():
    api = FausseAPI(articles={"Tour Eiffel": article("Tour Eiffel")}, erreurs_http=2)
    attentes = []
    c = fa.ClientWiki(pause=0, ouvrir=api, dormir=attentes.append)
    assert fa.recuperer_article(c, "Tour Eiffel")["revision"] == 42
    assert 2.0 in attentes  # Retry-After respecté


def test_client_abandonne_apres_tentatives():
    api = FausseAPI(erreurs_http=99)
    with pytest.raises(fa.ErreurWiki):
        fa.ClientWiki(pause=0, tentatives=3, ouvrir=api, dormir=lambda s: None).appeler({"action": "query"})


def test_client_erreur_api():
    def ouvrir(requete, timeout=None):
        return io.BytesIO(json.dumps({"error": {"code": "badvalue", "info": "x"}}).encode())

    with pytest.raises(fa.ErreurWiki, match="badvalue"):
        fa.ClientWiki(pause=0, ouvrir=ouvrir, dormir=lambda s: None).appeler({"action": "query"})


def test_client_envoie_maxlag_et_formatversion():
    api = FausseAPI()
    client(api).appeler({"action": "query"})
    assert api.appels[0]["maxlag"] == "5" and api.appels[0]["formatversion"] == "2"


def test_lister_membres_pagine():
    api = FausseAPI(membres={"Catégorie:Bon article": ["A", "B", "C", "D", "E"]})
    assert fa.lister_membres(client(api), "Catégorie:Bon article") == ["A", "B", "C", "D", "E"]
    assert len(api.appels) == 3


# --- bout en bout -----------------------------------------------------------


def test_collecte_par_titres(tmp_path):
    api = FausseAPI(
        articles={"Tour Eiffel": article("Tour Eiffel")},
        images={"Tour Eiffel": [image("Fichier:Tour_Eiffel.jpg"), image("Fichier:Nuit.jpg")]},
    )
    code = fa.main(["--titres", "Tour Eiffel", "--sortie", str(tmp_path), "--min-mots", "100"], client=client(api))
    assert code == 0
    source = json.loads((tmp_path / "tour-eiffel.json").read_text(encoding="utf-8"))
    assert source["revision"] == 42
    assert source["url"] == "https://fr.wikipedia.org/wiki/Tour_Eiffel"
    assert "Référence 1" not in source["texte"]
    assert source["nb_mots"] == fa.compter_mots(source["texte"])
    assert [i["id"] for i in source["images"]] == ["img1", "img2"]
    assert source["categories"] == ["Tour en France", "Monument à Paris"]

    # Deuxième passage : déjà collecté, aucune requête, succès.
    api.appels.clear()
    assert fa.main(["--titres", "Tour Eiffel", "--sortie", str(tmp_path)], client=client(api)) == 0
    assert api.appels == []


def test_source_compatible_avec_validate(tmp_path):
    """Les extraits copiés du texte source collecté passent la vérification de citation."""
    import validate

    api = FausseAPI(articles={"Tour Eiffel": article("Tour Eiffel")}, images={"Tour Eiffel": [image("Fichier:Tour_Eiffel.jpg")]})
    fa.main(["--titres", "Tour Eiffel", "--sortie", str(tmp_path), "--min-mots", "100"], client=client(api))
    source = json.loads((tmp_path / "tour-eiffel.json").read_text(encoding="utf-8"))
    extrait = "La tour fut construite pour l'Exposition universelle de 1889 à Paris."
    assert validate.normaliser(extrait) in validate.normaliser(source["texte"])


def test_collecte_tirage_filtre_et_objectif(tmp_path):
    court = article("Court", extrait="Trop court.")
    api = FausseAPI(
        membres={
            "Catégorie:Article de qualité": ["Liste des tours", "Court", "Tour Eiffel"],
            "Catégorie:Bon article": ["Lascaux"],
        },
        articles={"Court": court, "Tour Eiffel": article("Tour Eiffel"), "Lascaux": article("Lascaux", revid=7)},
    )
    code = fa.main(["--nombre", "2", "--graine", "1", "--sortie", str(tmp_path), "--min-mots", "100"], client=client(api))
    assert code == 0
    assert sorted(p.stem for p in tmp_path.glob("*.json")) == ["lascaux", "tour-eiffel"]
    assert json.loads((tmp_path / "lascaux.json").read_text(encoding="utf-8"))["label"] == "ba"
    # Les listes ne sont jamais demandées à l'API.
    assert all(p.get("titles") != "Liste des tours" for p in api.appels)


def test_collecte_objectif_non_atteint(tmp_path):
    api = FausseAPI(membres={"Catégorie:Bon article": ["Introuvable"]})
    assert fa.main(["--labels", "ba", "--nombre", "1", "--sortie", str(tmp_path)], client=client(api)) == 1


def test_label_inconnu_refuse(tmp_path):
    with pytest.raises(SystemExit):
        fa.main(["--labels", "xyz", "--sortie", str(tmp_path)], client=client(FausseAPI()))


# --- régressions constatées sur la vraie API (Tour Eiffel, 16/12/2026) -------


def sans_infos(page):
    """Page telle que renvoyée hors du lot courant : ni dépôt ni métadonnées."""
    return {"title": page["title"]}


def test_images_paginees_fusionnees():
    a, b = image("Fichier:A.jpg"), image("Fichier:B.jpg")
    api = FausseAPI(images={"Tour Eiffel": [[a, sans_infos(b)], [sans_infos(a), b]]})
    pages = fa.recuperer_images(client(api), "Tour Eiffel")
    assert len(api.appels) == 2
    assert [p["imagerepository"] for p in sorted(pages, key=lambda p: p["title"])] == ["shared", "shared"]
    assert len(fa.filtrer_images(pages, None)) == 2


def test_vignette_thumb_wikimedia_acceptee():
    img = image("Fichier:Arche.jpg")
    img["imageinfo"][0]["thumburl"] = "https://thumb.wikimedia.org/wikipedia/commons/thumb/a/ab/Arche.jpg/1080px-Arche.jpg"
    assert fa.filtrer_images([img], None)[0]["url"].startswith("https://thumb.wikimedia.org/")


def test_vignette_hors_wikimedia_refusee():
    img = image("Fichier:X.jpg")
    img["imageinfo"][0]["thumburl"] = "https://exemple.com/x.jpg"
    assert fa.filtrer_images([img], None) == []


@pytest.mark.parametrize("licence", ["Public domain", "CC0"])
def test_domaine_public_sans_auteur_accepte(licence):
    retenues = fa.filtrer_images([image("Fichier:Chantier.jpg", licence=licence, auteur="")], None)
    assert retenues[0]["auteur"] == "Auteur inconnu"


def test_cc_sans_auteur_refusee():
    assert fa.filtrer_images([image("Fichier:Photo.jpg", licence="CC BY-SA 4.0", auteur="")], None) == []


@pytest.mark.parametrize("licence,ok", [("CC BY-SA 2.5", True), ("CC BY-SA 2.0 fr", True), ("CC BY 3.0 de", True), ("Copyrighted free use", False), ("CC BY-NC-SA 2.0 fr", False)])
def test_licences_versions_et_portages(licence, ok):
    assert bool(fa.filtrer_images([image("Fichier:L.jpg", licence=licence)], None)) is ok


def test_auteur_inconnu_multilingue_normalise():
    html_commons = '<span lang="fr">Auteur inconnu</span><span lang="en">Unknown author</span>'
    assert fa.texte_sans_html(html_commons) == "Auteur inconnu"


def test_balises_separees_par_espace():
    assert fa.texte_sans_html("<b>Jean</b><i>Dupont</i>") == "Jean Dupont"


def test_section_galerie_coupee():
    assert "Galerie" not in fa.nettoyer_texte("Texte.\n\n== Galerie ==\n")


def test_titres_vides_en_fin_retires():
    texte = fa.nettoyer_texte("Intro.\n\n== Émetteurs ==\nTNT.\n\n===== Répartition =====\n\n")
    assert texte.endswith("TNT.")


def test_parametres_de_suivi_retires():
    img = image("Fichier:A.jpg")
    img["imageinfo"][0]["thumburl"] += "?utm_source=fr.wikipedia.org&utm_campaign=imageinfo"
    assert "?" not in fa.filtrer_images([img], None)[0]["url"]


# --- articles non labellisés --------------------------------------------------

LONG = "== Histoire ==\n" + "Le ver se propage sur le réseau en quelques heures seulement. " * 300


def test_qualite_lit_label_references_et_bandeaux():
    wikitexte = '<ref name="a">x</ref> <ref name="a"/> {{sfn|Dupont|2001}} {{Référence nécessaire|date=2020}} {{refnec}}'
    api = FausseAPI(qualite={"Ver": (["Bon article", "Article à sourcer", "Portail:Informatique"], wikitexte)})
    q = fa.controler_qualite(client(api), "Ver")
    assert q == {"label": "ba", "nb_references": 3, "references_necessaires": 2, "bandeaux": ["Article à sourcer"]}


@pytest.mark.parametrize(
    "qualite, nb_mots, motif",
    [
        ({"label": "ba", "nb_references": 0, "references_necessaires": 9, "bandeaux": ["Article à sourcer"]}, 100, None),
        ({"label": None, "nb_references": 100, "references_necessaires": 0, "bandeaux": []}, 1700, "minimum 1800"),
        ({"label": None, "nb_references": 100, "references_necessaires": 0, "bandeaux": ["Article non neutre"]}, 3000, "bandeau"),
        ({"label": None, "nb_references": 100, "references_necessaires": 4, "bandeaux": []}, 3000, "référence nécessaire"),
        ({"label": None, "nb_references": 19, "references_necessaires": 0, "bandeaux": []}, 3000, "19 références"),
        ({"label": None, "nb_references": 20, "references_necessaires": 3, "bandeaux": []}, 3000, None),
    ],
)
def test_refus_qualite(qualite, nb_mots, motif):
    refus = fa.refus_qualite(qualite, nb_mots)
    assert (refus is None) if motif is None else (motif in refus)


def test_non_labellise_refuse_sans_option(tmp_path):
    api = FausseAPI(articles={"Ver": article("Ver", extrait=LONG)}, qualite={"Ver": ([], "<ref>a</ref>" * 50)})
    assert fa.main(["--titres", "Ver", "--sortie", str(tmp_path)], client=client(api)) == 1
    assert not (tmp_path / "ver.json").exists()


def test_non_labellise_accepte_avec_option_et_qualite_enregistree(tmp_path):
    api = FausseAPI(
        articles={"Ver": article("Ver", extrait=LONG)},
        qualite={"Ver": (["Portail:Sécurité informatique"], "<ref>a</ref>" * 50)},
        images={"Ver": [image("Fichier:Tour_Eiffel.jpg")]},
    )
    assert fa.main(["--non-labellises", "--titres", "Ver", "--sortie", str(tmp_path)], client=client(api)) == 0
    source = json.loads((tmp_path / "ver.json").read_text(encoding="utf-8"))
    assert source["label"] is None
    assert source["qualite"] == {"nb_references": 50, "references_necessaires": 0, "bandeaux": []}


def test_label_lu_sur_article_demande(tmp_path):
    api = FausseAPI(articles={"Ver": article("Ver", extrait=LONG)}, qualite={"Ver": (["Article de qualité"], "")})
    assert fa.main(["--titres", "Ver", "--sortie", str(tmp_path)], client=client(api)) == 0
    assert json.loads((tmp_path / "ver.json").read_text(encoding="utf-8"))["label"] == "adq"
