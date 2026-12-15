# histoires-wiki

Mini-histoires de ~5 minutes tirées des articles labellisés de Wikipédia FR,
lues en cartes verticales dans une app Android.

- `content/` : histoires publiées (JSON) lues par l'app.
- `pipeline/` : collecte des articles, prompts de génération, validation.
- `app/` : application Android (Kotlin + Jetpack Compose) — à venir.
- `PLAN.md` : plan d'implémentation.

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
