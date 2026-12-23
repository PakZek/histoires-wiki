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
   Ne garde pas que le spectaculaire. Test : un lecteur qui ne lit que l'histoire aurait-il une
   idée fausse du sujet ? Si oui, la controverse omise doit entrer. Les controverses sur des
   aspects secondaires que l'histoire n'aborde pas peuvent rester dehors.
8. **Un fait contesté reste contesté.** Une anecdote dont la source doute (« l'existence n'est
   pas prouvée », « selon la légende ») n'apparaît qu'avec ce doute, et ne sert jamais
   d'accroche ni de titre.
9. **Pas de remplissage.** Chaque phrase porte un fait de son extrait. Reformuler pour
   vulgariser reste permis et souhaité : la règle vise les ajouts, pas la réécriture. Une phrase qui
   commente, apprécie, insiste ou fait transition est interdite, même pour atteindre la
   longueur : une carte courte mais exacte vaut mieux. Exemples refusés en relecture :
   « Ce lieu est riche d'une histoire ancienne », « Une page se tourne », « Dès cette période,
   ces forges existent bel et bien », « pas fermé la porte à tout apport ». Mêmes règles pour
   les adverbes d'insistance (« bel et bien », « véritablement », « déjà ») absents de la source.
10. **Garde le temps et le mode de la source quand ils portent le sens.** « Aura provoqué »
   (bilan) n'est pas « aurait provoqué » (rumeur). Le conditionnel est réservé à ce que la
   source présente elle-même comme incertain ou rapporté. Cette règle ne vise que le mode et
   ce qui change le sens : pour le reste, passe au présent de narration (« a été détenteur »
   devient « détient »).

## Quand la source se contredit ou se trompe

Les articles longs se contredisent souvent (deux dates, deux chiffres, deux orthographes) et
contiennent parfois des erreurs (âge impossible, nom mal écrit, faute qui change le sens).

- **Contradiction** : évite le détail contesté. Raconte ce qui est commun aux deux passages
  (« peu après », « plusieurs centaines ») ou passe au fait suivant. Si le détail est
  indispensable, prends le passage le plus précis **et** le plus nuancé, et signale la
  contradiction dans ton résumé final.
- **Erreur manifeste** : ne la recopie pas dans la carte et ne la corrige pas avec tes propres
  connaissances (ce serait un fait extérieur). Omets le détail et signale-le dans ton résumé.
- **Faute qui change le sens** (« peut-être » pour « peut être ») : n'écris pas une carte qui
  repose sur l'une des deux lectures. Formule autrement ou choisis un autre fait.
- Dans l'extrait, en revanche, la faute reste telle quelle : c'est une citation.

**Article non labellisé** (`label` vaut `null` et la source a un champ `qualite`) : il a passé un
contrôle automatique (longueur, références, aucun bandeau) mais pas la relecture d'un label.
Les marques « référence nécessaire » ne figurent pas dans le texte figé. Sois plus prudent :
- un chiffre, une attribution ou un jugement que la source ne rattache à personne ne sert ni
  d'accroche ni de titre ;
- un superlatif ou une affirmation absolue que la source ne rattache à personne (« le premier »,
  « la plus lourde », « tous les systèmes de sécurité », « personne avant lui ») est omis, où
  que ce soit dans l'histoire ;
- une accusation (qui a piraté, qui est responsable) garde exactement le degré de certitude et
  l'attribution de la source (« attribué par… à », « soupçonné ») ; une imputation à un État ou
  un groupe que la source ne rattache à personne (ni enquêteur, ni gouvernement, ni média) est
  omise, comme un mobile qui désigne implicitement l'auteur ;
- sur un sujet récent, écris le présent de narration pour l'époque racontée, et ne présente pas
  comme actuel un état que la source date.

## L'extrait source de chaque carte

Chaque carte porte un `extrait_source` : le passage de la source qui prouve ce que dit la carte.

- **Copie-colle exact** depuis `texte` : mêmes mots, même ponctuation, mêmes majuscules.
  Seules les différences d'apostrophes et d'espaces typographiques sont tolérées par le
  validateur. Ne corrige pas une faute de la source, ne coupe pas au milieu d'un mot.
- Une ou plusieurs phrases **consécutives**, au moins 30 caractères. Les titres de section
  (`== Histoire ==`) ne servent pas d'extrait.
- L'extrait doit couvrir **toutes** les affirmations de la carte. Si une carte combine deux
  faits éloignés dans l'article, scinde-la en deux cartes ou retire un des faits.
- Prends le passage **le plus court** qui couvre la carte : visé ≤ 500 caractères, 800 au
  maximum. Un extrait qui dépasse 800 caractères signale une carte qui en dit trop : scinde-la ou
  allège-la (`validate.py` refuse au-delà de 800).
- Un extrait peut franchir un saut de paragraphe, jamais un titre de section.
- Les cartes se lisent dans l'ordre : une carte peut s'appuyer sur ce qu'une carte **précédente**
  a déjà établi et prouvé (qui est « il », qui est « son époux », de quel lieu parle « y »).
  Si l'extrait désigne le sujet par un pronom et qu'aucune carte précédente ne l'a nommé,
  étends l'extrait à la phrase qui le nomme : n'ajoute pas le nom dans le texte seul.
  Deux cartes peuvent citer des extraits qui se chevauchent.
- Les mots de liaison comptent comme des affirmations : « pourtant » (opposition), « comme »,
  « car », « grâce à » (cause), « ensuite », « aussitôt » (ordre et délai) doivent être
  soutenus par la source. Dans le doute, une phrase sans liaison.

## Forme

| Élément | Règle |
|---|---|
| Cartes | **environ 18**, jamais plus de 20 (le validateur accepte 15-20) |
| Mots par carte | **environ 60** (le validateur accepte 45-75). À 20 cartes, vise 55 : 20 × 60 dépasse déjà le maximum |
| Total | ~1 000 à 1 150 mots (18 × 60 ≈ 1 080). **Maximum 1 200** : le validateur refuse au-delà |
| `duree_min` | arrondi de (total de mots ÷ 220), en pratique `5` |
| Temps | présent de narration comme temps de base. Passé composé pour ce qui est antérieur au moment raconté, imparfait pour l'arrière-plan, conditionnel pour une information rapportée (« selon certaines sources, elle aurait… »). Les citations gardent leur temps d'origine. |
| Voix | troisième personne, ton neutre et vivant. Pas de « vous », pas de « nous » |
| Style | phrases courtes, une idée par carte, pas de liste à puces, pas de markdown |
| Apostrophe | droite (`'`) dans `texte` et `titre`. Dans l'extrait, garde celle de la source |

Le validateur compte comme mot toute suite de caractères entre deux espaces : « », :, %, ×
isolés comptent. Vise ~60 et la marge absorbe ces écarts.

**Référents** : quand le sujet change, nomme-le (« Nancy et Christophe louent… », pas « le
couple loue… » juste après une carte sur un autre couple). Un pronom ou « le couple »
se rattache, pour le lecteur, au dernier nom compatible, y compris celui de la carte précédente.

Un fait trop court pour faire une carte se regroupe avec le fait **consécutif** dans la source,
pas avec un fait lointain.

Structure :
1. **Carte 1, l'accroche** : le fait le plus surprenant ou le plus concret de la source,
   pas un résumé, et pas un fait contesté. Il doit donner envie de passer à la carte 2.
   C'est la carte la plus importante (retour de relecture humaine) : soigne-la en premier.
   Exemples réussis : « Ce n'est pas Gustave Eiffel qui conçoit la tour qui porte son nom. »
2. **Cartes du milieu** : un fil clair. Chaque carte fait avancer l'histoire. Pas de
   transitions creuses (« Mais ce n'est pas tout… »).
   - **Sujet historique** (événement, personne, monument) : fil chronologique.
   - **Sujet non historique** (espèce, lieu, phénomène, concept) : fil thématique, du plus
     concret au plus général. Par exemple : identité et découverte → aspect → mode de vie ou
     fonctionnement → relations avec l'humain → situation actuelle.
3. **Dernière carte** : ce qui reste aujourd'hui (héritage, état actuel, bilan) selon la source.
   Si la source n'en dit pas assez pour une carte, termine sur le dernier fait marquant du fil.

Le `titre` de l'histoire est évocateur mais exact : pas de promesse que le contenu ne tient pas,
pas de point d'interrogation racoleur. 120 caractères maximum.

## Thème

Un seul, choisi dans cette liste (le schéma refuse toute autre valeur) :
`Histoire`, `Sciences`, `Nature`, `Arts et culture`, `Architecture`, `Géographie`,
`Techniques`, `Informatique`, `Société`, `Sport`.

Pour départager, prends le thème de **ce que raconte l'histoire**, pas de la nature du sujet :
- une personne : le domaine qui l'a rendue notable (artiste → `Arts et culture`, savant →
  `Sciences`, athlète → `Sport`) ; sinon `Histoire` ;
- un monument dont l'histoire raconte la construction et la vie : `Architecture` ; un monument
  surtout connu pour un événement : `Histoire` ;
- une espèce vivante : `Nature` ;
- une œuvre (livre, film, album, jeu vidéo) : `Arts et culture` ;
- ordinateurs, logiciels, réseaux, cybersécurité, cryptologie, intelligence artificielle et
  robotique, et les personnes connues pour ces domaines : `Informatique` (même un cryptologue
  de la Seconde Guerre mondiale : c'est son domaine qui l'a rendu notable).

## Images

- Utilise **uniquement** les images de `images[]` de la source, avec le **même `id`**.
- Dans l'histoire, chaque image ne garde que ces champs : `id`, `url`, `auteur`, `licence`,
  `page_commons`. Supprime `fichier`, `largeur`, `hauteur` (le schéma les refuse).
- N'inclus dans `images` que les images effectivement utilisées (par une carte ou la couverture).
- Une image illustre une carte seulement si son nom de fichier montre ce dont parle la carte.
  Une photo générale du sujet (l'espèce, le monument, la personne) convient aux cartes qui
  décrivent le sujet lui-même, pas aux cartes sur un événement précis. Dans le doute, pas
  d'image. 4 à 8 cartes illustrées suffisent, mais moins d'images valent mieux qu'une image
  trompeuse.
- **Photo actuelle, récit passé** : une photo récente (date de prise de vue dans le nom de
  fichier ou une année récente) ne va pas sur une carte qui raconte un événement ou une époque
  passés : le lecteur la prendrait pour un document d'époque. Elle convient à une carte qui
  décrit l'état actuel ou le sujet en général. Une photo d'un bâtiment qui existe toujours va
  sur une carte qui décrit ce bâtiment, pas sur celle qui raconte sa construction.
- Une image n'illustre qu'**une** carte. La couverture peut aussi illustrer une carte.
- Écarte une image dont le champ `auteur` mentionne des droits de tiers (« permission »,
  « droits réservés », © d'une œuvre ou d'un éclairage) : la licence affichée ne suffit pas.
- Le nom de fichier et l'auteur ne sont pas des sources : un fait qu'ils suggèrent n'entre
  dans une carte que s'il est aussi dans `texte`.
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

Pour chaque `<id>` demandé, un à la fois. Si tu as besoin de fichiers de travail (script de
construction, brouillons), mets-les dans un dossier temporaire **dédié à cet `<id>`**, hors du
dépôt : d'autres générations peuvent tourner en parallèle.

1. Lis `pipeline/sources/<id>.json` en entier.
2. Repère le fil principal, puis les controverses, nuances et bilans qui le touchent.
3. Fais le plan des cartes (pour toi, pas dans un fichier) : pour chacune, le fait et le passage
   source qui le prouve.
4. Écris `content/stories/<id>.json`.
   Puis relis chaque carte phrase par phrase : pour chaque phrase, quel passage de son extrait
   la dit ? Supprime ou réécris toute phrase sans réponse (règle 9), tout mot de liaison sans
   appui (règle 5) et tout changement de temps ou de mode (règle 10).
5. Lance `python3 pipeline/validate.py content/stories/<id>.json` (ou `python` selon ta
   machine) et corrige chaque erreur.
   Une erreur « citation non exacte » se corrige en recopiant le passage depuis la source,
   **jamais** en changeant la carte pour qu'elle colle à un extrait inventé.
6. Au bout de 3 essais sans ✓, arrête-toi sur cette histoire et signale-la, avec les erreurs
   restantes.
7. Ne publie rien (pas de modification de `content/index.json`, pas de commit) : la vérification
   (`verify.md`) passe d'abord.

À la fin, résume : histoires écrites, nombre de cartes et de mots de chacune, histoires
abandonnées et pourquoi, **contradictions et erreurs de la source rencontrées** et ce que tu
en as fait.
