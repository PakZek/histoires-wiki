# Plan d'implémentation — App « Histoires Wikipédia »

> Statut : design validé. Étapes 2, 3a et 4a faites (schéma, `validate.py`, `fetch_articles.py`, prompts, `build_index.py`, 65 tests, CI).
> Niveaux de confiance : [Certain] vérifié · [Likely] inférence forte · [Guessing] à vérifier.

## 0. Décisions figées (rappel)

| Axe | Choix |
|---|---|
| Usage | Perso / MVP, publication éventuelle plus tard |
| Source | Wikipédia FR, articles labellisés (AdQ + Bons articles) ; non labellisés acceptés sur demande s'ils passent le contrôle de `fetch_articles.py --non-labellises` (≥ 1 800 mots, ≥ 1 réf./150 mots, ≤ 3 « réf. nécessaire », aucun bandeau) |
| Ton | Vulgarisation fidèle, zéro invention |
| Génération | À l'avance, sessions Claude Code (abonnement), pas d'API payante |
| Contrôle | Citation source par carte + vérif mécanique + 2e passe Claude + relecture 1/5 |
| Images | Wikimedia Commons, licences PD / CC0 / CC BY / CC BY-SA, attribution stockée |
| Diffusion | JSON dans dépôt GitHub public, lu par l'app, cache local |
| UX | Accueil par thème → histoire en cartes verticales (~18 cartes × 50-70 mots) |
| Features | Reprise, lu/non lu, favoris, hors ligne, lien source + licences |
| Lot initial | 20 histoires |
| Stack | Kotlin + Jetpack Compose · Python (validation) |

## 1. Contraintes constatées

- [Certain] Depuis le conteneur cloud, l'API REST Wikipédia répond, mais l'API Action (`w/api.php`)
  et `media-list` renvoient « too many requests » (IP de sortie partagée, rate-limitée par Wikimedia).
  → **La collecte des articles doit tourner sur ton PC** (Remote Control ou terminal local),
  ou en cloud avec cache + faible débit. Recommandé : PC.
- [Certain] `dl.google.com` désormais autorisé dans l'environnement cloud → SDK Android téléchargeable,
  compilation possible ici ou via GitHub Actions.
- [Certain] Politique Wikimedia : User-Agent descriptif obligatoire (nom d'app + moyen de contact).
  → Choisir un contact non personnel (ex. URL du dépôt) avant toute collecte.
- [Likely] Catégories cibles : `Catégorie:Article de qualité`, `Catégorie:Bon article`. À confirmer
  au premier appel non rate-limité.

## 2. Structure du dépôt (public)

```
histoires-wiki/
├── content/
│   ├── index.json            # version, thèmes, liste des histoires (id, titre, thème, couverture)
│   └── stories/<id>.json     # une histoire
├── pipeline/
│   ├── fetch_articles.py     # sélection + extraction texte + révision + images (à lancer sur PC)
│   ├── sources/<id>.json     # texte figé de l'article {id, revision, texte} — versionné (CI), non lu par l'app
│   ├── prompts/
│   │   ├── generate.md       # prompt de génération (Claude Code)
│   │   └── verify.md         # prompt de vérification carte par carte
│   ├── schema/story.schema.json
│   └── validate.py           # validation mécanique, bloque la publication si échec
├── app/                      # projet Android
└── .github/workflows/        # build APK + validation du contenu
```

## 3. Format d'une histoire (`content/stories/<id>.json`)

```json
{
  "id": "tour-eiffel",
  "titre": "…",
  "theme": "Architecture",
  "url_source": "https://fr.wikipedia.org/wiki/Tour_Eiffel",
  "revision_wiki": 123456789,
  "licence_texte": "CC BY-SA 4.0",
  "duree_min": 5,
  "cartes": [
    { "texte": "…", "extrait_source": "phrase copiée mot pour mot de l'article", "image": "img1" }
  ],
  "images": [
    { "id": "img1", "url": "https://upload.wikimedia.org/…", "auteur": "…", "licence": "CC BY-SA 4.0", "page_commons": "…" }
  ]
}
```

## 4. Phases

### Phase 1 — Pipeline de contenu (priorité : c'est là qu'est le risque)

1. **Sélection** (`fetch_articles.py`, sur PC)
   - Lister les articles des catégories labellisées.
   - Filtrer : longueur suffisante, thème déductible (catégories / portails), sujets variés.
   - Retenir 25 candidats pour 20 histoires (marge de rejet).
2. **Extraction**
   - Texte brut nettoyé (sans infobox, refs, navigation) + `revision_wiki` figée.
   - Images de l'article → métadonnées Commons (`LicenseShortName`, `Artist`).
   - Rejet automatique des images hors liste blanche de licences.
3. **Génération** (session Claude Code, prompt `generate.md`)
   - Entrée : `sources/<id>.json`. Sortie : `stories/<id>.json` conforme au schéma.
   - Règles du prompt : chaque carte = un fait présent dans l'article, `extrait_source` copié
     mot pour mot, aucune citation inventée, aucune émotion/pensée prêtée aux personnes.
4. **Vérification**
   - Mécanique (`validate.py`) : schéma JSON, 15-22 cartes, 45-75 mots/carte
     (bornes dures ; cible donnée au générateur : 50-70),
     `extrait_source` = sous-chaîne exacte du texte source, licences images en liste blanche,
     attribution présente. **Échec = histoire rejetée.**
   - Sémantique (prompt `verify.md`, 2e session Claude) : pour chaque carte, « l'extrait
     soutient-il l'affirmation ? » → OK / reformuler / supprimer.
   - Humaine : tu lis 4 histoires sur 20.
5. **Publication** : `build_index.py` (n'indexe que les histoires au rapport `publiable`/`corrigee`), commit, push.

*Fini quand* : 20 histoires passent `validate.py`, 4 relues sans erreur factuelle.

### Phase 2 — App Android

| Brique | Choix |
|---|---|
| UI | Jetpack Compose, Material 3, Navigation Compose |
| Lecteur | `VerticalPager` (1 carte = 1 page) |
| Réseau | Ktor ou Retrofit + kotlinx.serialization, lecture `raw.githubusercontent.com` |
| Stockage | Room : histoires en cache, progression (dernière carte), lu, favoris |
| Images | Coil 3 avec cache disque, préchargement pour le hors ligne |
| Sync | Au démarrage : `index.json` → si version plus récente, télécharger les nouvelles histoires |

Écrans :
1. **Accueil** : sections par thème, couvertures, badge lu, accès favoris.
2. **Lecteur** : cartes verticales, sauvegarde de position à chaque carte, bouton favori,
   dernière carte = sources + lien article + crédits images.
3. **Favoris** : liste filtrée.

Hors ligne : bouton « télécharger pour lecture hors ligne » (histoire + images). Si dérive de
planning, c'est cette feature qui saute en premier.

*Fini quand* : les 20 histoires se lisent, la reprise marche après fermeture de l'app,
lecture OK en mode avion après téléchargement.

### Phase 3 — Build et installation

- GitHub Actions : `validate.py` sur chaque push de `content/`, build APK debug en artefact.
- Installation par sideload sur ton téléphone.

### Phase 4 — Boucle qualité (après usage réel)

- Noter les histoires lues (ennui, erreur repérée) → ajuster le prompt avant le lot suivant.
- Seulement ensuite : volume supérieur, éventuelle API payante, éventuel Play Store
  (politique de confidentialité, fiche, compte développeur).

## 5. Ordre d'exécution

1. Créer le dépôt GitHub + arborescence. *(arborescence faite ; création du dépôt GitHub à faire par toi)*
2. ~~Écrire `story.schema.json` + `validate.py` (+ tests).~~ Fait.
3. ~~Écrire `fetch_articles.py`~~ (fait, testé sur réponses simulées) → le lancer **sur ton PC** pour 25 articles.
4. ~~Rédiger `generate.md` / `verify.md`~~ (fait, + `build_index.py`) → générer 3 histoires, ajuster, puis les 17 autres.
5. Valider, relire 4, publier `content/`.
6. ~~Squelette app : sync + Room + accueil.~~ Fait.
7. ~~Lecteur + progression + lu + favoris.~~ Fait.
8. ~~Hors ligne.~~ Fait (non testé sur appareil).
9. ~~CI + APK~~ fait ; clé de signature stable (secrets GitHub, à créer par toi) + test sur téléphone.

## 6. Risques ouverts

| Risque | Mitigation |
|---|---|
| Rate-limit Wikimedia depuis le cloud [Certain] | Collecte sur PC, cache local des sources |
| Condensation 5 min = coupes qui faussent le récit [Likely] | `verify.md` vérifie aussi les omissions qui changent le sens ; relecture humaine |
| Quotas abonnement Claude [Likely] | Lots de 5, prompt stabilisé sur 3 histoires d'abord |
| Images sans licence exploitable [Likely] | Carte sans image autorisée ; couverture de repli par thème |
| Cache CDN de `raw.githubusercontent.com` (quelques minutes) [Likely] | Sans impact pour un usage perso |
