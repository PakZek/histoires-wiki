# Générer une histoire à partir d'une source figée

Tu transformes un article de Wikipédia FR, figé dans `pipeline/sources/<id>.json`, en une
mini-histoire de ~5 minutes lue en cartes verticales sur téléphone. Tu écris le résultat dans
`content/stories/<id>.json`.

Le produit repose sur une promesse : **tout ce que lit l'utilisateur figure dans l'article**.
Une histoire captivante mais inexacte est un échec. Une histoire exacte mais plate est
corrigeable. En cas de doute, choisis l'exactitude.

## Entrée

`pipeline/sources/<id>.json`, produit par `fetch_articles.py` :

| Champ | Usage |
|---|---|
| `id`, `titre`, `url`, `revision` | recopiés dans l'histoire (voir plus bas) |
| `categories` | aide pour choisir le thème |
| `texte` | **seule** source de faits autorisée |
| `images[]` | seules images autorisées (`id`, `fichier`, `url`, `auteur`, `licence`, `page_commons`) |

Ne modifie jamais ce fichier, ni `pipeline/validate.py`, ni `pipeline/schema/`, ni
`content/index.json`.

## Règles de fidélité (non négociables)

1. **Aucun fait extérieur.** N'ajoute rien que le texte source ne dit pas, même si tu sais que
   c'est vrai. Une connaissance juste mais absente de la source n'est pas vérifiable : interdite.
2. **Rien d'inventé pour faire récit.** Pas de dialogue, de pensée, d'émotion, de météo, de
   geste ou de détail sensoriel qui ne soit pas dans la source. « Il contemple son œuvre avec
   fierté » est interdit si la source ne le dit pas.
3. **Chiffres, dates, noms : exacts.** Recopie-les tels quels. N'arrondis pas un chiffre s'il
   en change le sens.
4. **Garde les nuances.** Si la source dit « probablement », « selon certains historiens »,
   « la date est discutée », ta carte le dit aussi. Ne transforme jamais une hypothèse en fait.
5. **Pas de causalité inventée.** Deux faits successifs dans la source ne sont pas
   cause et conséquence sauf si la source le dit (« donc », « en raison de », « ce qui
   entraîne »…).
6. **Pas de superlatif ajouté.** « Le plus grand », « unique », « révolutionnaire » seulement
   si la source l'affirme.
7. **Les coupes ne doivent pas fausser.** Tu condenses ~1 500 à 15 000 mots en ~1 100 : choisis
   un fil principal, mais si l'article contient une controverse, une critique, un échec, un
   bilan humain ou un débat d'historiens qui touche ce fil, au moins une carte en rend compte.
   Ne garde pas que le spectaculaire.

## L'extrait source de chaque carte

Chaque carte porte un `extrait_source` : le passage de la source qui prouve ce que dit la carte.

- **Copie-colle exact** depuis `texte` : mêmes mots, même ponctuation, mêmes majuscules.
  Seules les différences d'apostrophes et d'espaces typographiques sont tolérées par le
  validateur. Ne corrige pas une faute de la source, ne coupe pas au milieu d'un mot.
- Une ou plusieurs phrases **consécutives**, au moins 30 caractères. Les titres de section
  (`== Histoire ==`) ne servent pas d'extrait.
- L'extrait doit couvrir **toutes** les affirmations de la carte. Si une carte combine deux
  faits éloignés dans l'article, scinde-la en deux cartes ou retire un des faits.

## Forme

| Élément | Règle |
|---|---|
| Cartes | 16 à 20 (le validateur accepte 15-22) |
| Mots par carte | 50 à 70 (le validateur accepte 45-75) |
| Total | ~1 000 à 1 150 mots |
| `duree_min` | arrondi de (total de mots ÷ 220), en pratique `5` |
| Temps | présent de narration ou passé composé, constant dans toute l'histoire |
| Voix | troisième personne, ton neutre et vivant. Pas de « vous », pas de « nous » |
| Style | phrases courtes, une idée par carte, pas de liste à puces, pas de markdown |

Structure :
1. **Carte 1, l'accroche** : le fait le plus surprenant ou le plus concret de la source,
   pas un résumé. Il doit donner envie de passer à la carte 2.
2. **Cartes du milieu** : un fil clair, chronologique de préférence. Chaque carte fait avancer
   l'histoire. Pas de transitions creuses (« Mais ce n'est pas tout… »).
3. **Dernière carte** : ce qui reste aujourd'hui (héritage, état actuel, bilan) selon la source.

Le `titre` de l'histoire est évocateur mais exact : pas de promesse que le contenu ne tient pas,
pas de point d'interrogation racoleur. 120 caractères maximum.

## Thème

Un seul, choisi dans cette liste (le schéma refuse toute autre valeur) :
`Histoire`, `Sciences`, `Nature`, `Arts et culture`, `Architecture`, `Géographie`,
`Techniques`, `Société`, `Sport`.

## Images

- Utilise **uniquement** les images de `images[]` de la source, avec le **même `id`**.
- Dans l'histoire, chaque image ne garde que ces champs : `id`, `url`, `auteur`, `licence`,
  `page_commons`. Supprime `fichier`, `largeur`, `hauteur` (le schéma les refuse).
- N'inclus dans `images` que les images effectivement utilisées (par une carte ou la couverture).
- Une image illustre une carte seulement si son nom de fichier montre ce dont parle la carte.
  Dans le doute, pas d'image. 4 à 8 cartes illustrées suffisent.
- `couverture` : l'image la plus représentative du sujet, en général `img1`. Si la source n'a
  aucune image, omets `couverture` et mets `"images": []`.

## Format de sortie

```json
{
  "id": "<id de la source>",
  "titre": "…",
  "theme": "…",
  "url_source": "<url de la source>",
  "revision_wiki": <revision de la source>,
  "licence_texte": "CC BY-SA 4.0",
  "duree_min": 5,
  "couverture": "img1",
  "cartes": [
    { "texte": "…", "extrait_source": "…", "image": "img1" },
    { "texte": "…", "extrait_source": "…" }
  ],
  "images": [
    { "id": "img1", "url": "…", "auteur": "…", "licence": "…", "page_commons": "…" }
  ]
}
```

JSON UTF-8, indentation de 2 espaces, caractères accentués non échappés.

## Procédure

Pour chaque `<id>` demandé, un à la fois :

1. Lis `pipeline/sources/<id>.json` en entier.
2. Repère le fil principal, puis les controverses, nuances et bilans qui le touchent.
3. Fais le plan des cartes (pour toi, pas dans un fichier) : pour chacune, le fait et le passage
   source qui le prouve.
4. Écris `content/stories/<id>.json`.
5. Lance `python pipeline/validate.py content/stories/<id>.json` et corrige chaque erreur.
   Une erreur « citation non exacte » se corrige en recopiant le passage depuis la source,
   **jamais** en changeant la carte pour qu'elle colle à un extrait inventé.
6. Au bout de 3 essais sans ✓, arrête-toi sur cette histoire et signale-la, avec les erreurs
   restantes.
7. Ne publie rien (pas de modification de `content/index.json`, pas de commit) : la vérification
   (`verify.md`) passe d'abord.

À la fin, résume : histoires écrites, nombre de cartes et de mots de chacune, histoires
abandonnées et pourquoi.
