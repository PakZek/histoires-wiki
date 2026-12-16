# histoires-wiki

Mini-histoires de ~5 minutes tirées des articles labellisés de Wikipédia FR,
lues en cartes verticales dans une app Android.

- `content/` : histoires publiées (JSON) lues par l'app.
- `pipeline/` : collecte des articles, prompts de génération, validation.
- `app/` : application Android (Kotlin + Jetpack Compose) — à venir.
- `PLAN.md` : plan d'implémentation.

## Collecter les articles (sur ton PC)

Wikimedia limite les IP de cloud partagées : lance la collecte depuis ta machine.

```bash
pip install -r pipeline/requirements.txt
python pipeline/fetch_articles.py --nombre 25 --graine 1   # tirage parmi AdQ + BA
python pipeline/fetch_articles.py --titres "Tour Eiffel"   # articles précis
```

Chaque article retenu est figé dans `pipeline/sources/<id>.json` (texte nettoyé,
révision, images Commons sous licence autorisée). Le script est idempotent : il saute
les sources déjà présentes (sauf `--forcer`) et respecte une pause d'1 s entre requêtes.

## Générer, vérifier, publier

Dans Claude Code, à la racine du dépôt :

1. **Générer** : « Suis `pipeline/prompts/generate.md` pour les sources `<id1>`, `<id2>`… »
   → `content/stories/<id>.json`, validé mécaniquement.
2. **Vérifier**, dans une **nouvelle session** : « Suis `pipeline/prompts/verify.md` pour
   `<id1>`, `<id2>`… » → corrections + `pipeline/rapports/<id>.json` (verdict).
3. **Relire** toi-même au moins une histoire sur cinq.
4. **Publier** : `python pipeline/build_index.py` puis `python pipeline/export_relecture.py`
   (fiches lisibles dans `relecture/`), puis `python pipeline/validate.py`, puis commit
   **ensemble** de `content/`, `pipeline/rapports/` et `relecture/` (un index commité sans le
   rapport d'une histoire qu'il contient fait échouer la CI), et push. Seules les histoires
   au verdict `publiable` ou `corrigee` entrent dans `content/index.json`, donc dans l'app.

## Valider le contenu

```bash
pip install -r pipeline/requirements.txt
pytest -q pipeline/tests
python pipeline/validate.py
```

Une histoire n'est publiable que si `validate.py` sort sans erreur : chaque carte
doit citer mot pour mot un passage de l'article source figé (`pipeline/sources/<id>.json`).

## Licences

Le texte des histoires est dérivé de Wikipédia et publié sous
[CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/deed.fr) ; chaque histoire
renvoie vers son article source. Les images proviennent de Wikimedia Commons, chacune sous
sa propre licence (auteur et licence indiqués dans le JSON de l'histoire).
