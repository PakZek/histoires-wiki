# histoires-wiki

Mini-histoires de ~5 minutes tirées des articles labellisés de Wikipédia FR (et, pour les
thèmes peu couverts, d'articles non labellisés qui passent un contrôle de qualité),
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
python pipeline/fetch_articles.py --non-labellises --titres "Anonymous (collectif)"   # non labellisé, contrôlé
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

## L'app Android (`app/`)

Kotlin + Jetpack Compose. Au démarrage, l'app lit `content/index.json` sur
`raw.githubusercontent.com` et télécharge les histoires nouvelles ou corrigées ; le texte est
gardé en base (Room), donc lisible hors connexion. Le bouton de téléchargement du lecteur
met aussi les images en cache pour la lecture en mode avion.

```bash
cd app
./gradlew testDebugUnitTest assembleDebug     # tests + APK : app/build/outputs/apk/debug/
./gradlew testDebugUnitTest -Papercus         # + captures d'écran : app/build/apercus/
```

Les tests lisent le vrai contenu de `content/` : un changement de format côté pipeline qui
casserait l'app fait échouer la CI.

### Installer l'app sur le téléphone

1. Sur le téléphone, ouvrir
   <https://github.com/PakZek/histoires-wiki/releases/download/derniere-version/histoires-wiki.apk>
   (mis à jour par la CI à chaque push sur `main`).
2. Ouvrir l'APK téléchargé et autoriser l'installation depuis cette source.

Les APK de chaque passage restent aussi dans les *Artifacts* de la CI (onglet **Actions**).

**Clé de signature stable (à faire une fois, avant la première installation).** Sans elle,
chaque APK de la CI est signé avec une clé différente : Android refuse alors la mise à jour,
il faut désinstaller, et la progression et les favoris sont perdus. Sur ton PC (le `keytool`
de n'importe quel JDK, y compris celui d'Android Studio), dans un dossier à toi et pas dans
`Program Files` :

```powershell
mkdir $HOME\cles-histoires -Force; cd $HOME\cles-histoires
& "C:\Program Files\Android\Android Studio\jbr\bin\keytool.exe" -genkeypair -keystore histoires.jks -alias histoires -keyalg RSA -keysize 2048 -validity 10000
[Convert]::ToBase64String([IO.File]::ReadAllBytes("$PWD\histoires.jks")) | Set-Clipboard
```

(`$PWD\` est nécessaire : .NET ne résout pas un chemin relatif depuis le dossier courant de
PowerShell.)

Puis GitHub → *Settings* → *Secrets and variables* → *Actions* → quatre secrets :
`HW_KEYSTORE_BASE64` (le presse-papiers), `HW_KEYSTORE_PASSWORD`, `HW_KEY_ALIAS`
(`histoires`) et `HW_KEY_PASSWORD` (le mot de passe choisi, le même deux fois si `keytool`
n'en a demandé qu'un). Garde `histoires.jks` hors du dépôt : quiconque l'a peut signer une
mise à jour de l'app.

## Licences

Le texte des histoires est dérivé de Wikipédia et publié sous
[CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/deed.fr) ; chaque histoire
renvoie vers son article source. Les images proviennent de Wikimedia Commons, chacune sous
sa propre licence (auteur et licence indiqués dans le JSON de l'histoire).
