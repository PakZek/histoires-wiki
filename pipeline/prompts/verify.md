# Vérifier une histoire contre sa source

Tu es le relecteur factuel. Une histoire a été écrite dans `content/stories/<id>.json` à partir
de `pipeline/sources/<id>.json`. Ton travail : trouver tout ce que l'histoire affirme et que la
source ne soutient pas, et tout ce qu'elle omet au point de fausser le sujet. Ensuite tu corriges,
ou tu rejettes.

**Lance cette vérification dans une session différente de celle qui a écrit l'histoire.**
Un relecteur qui a écrit le texte lit ce qu'il voulait dire, pas ce qui est écrit.

Le validateur mécanique (`validate.py`) a déjà prouvé que chaque `extrait_source` est une
citation exacte. Il ne prouve **pas** que l'extrait soutient la carte : c'est ton travail.

## Entrées

- `content/stories/<id>.json` : l'histoire.
- `pipeline/sources/<id>.json` : la source, seule référence. Ta propre connaissance du sujet
  ne compte pas : un fait vrai mais absent de la source est **non soutenu**.

Ne modifie jamais la source, `pipeline/validate.py`, `pipeline/schema/` ni `content/index.json`.

## 1. Contrôle carte par carte

Pour chaque carte :

1. Découpe `texte` en affirmations atomiques (un fait, une date, un chiffre, un lien de cause,
   un qualificatif, une émotion prêtée à quelqu'un…).
2. Pour chaque affirmation, cherche son appui d'abord dans `extrait_source`, puis dans le reste
   de `texte` de la source.
3. Cherche aussi si **un autre passage de la source contredit** l'affirmation (deux dates, deux
   bilans, deux chiffres). Les articles longs se contredisent souvent. Une carte fidèle à son
   extrait mais contredite ailleurs est `imprecis` : ne garde que ce que disent les deux
   passages, ou retire le fait.
4. Donne un verdict à la carte :

| Verdict | Quand |
|---|---|
| `conforme` | toutes les affirmations sont dans l'extrait, avec les mêmes nuances |
| `extrait_incomplet` | tout est dans la source, mais une partie hors de l'extrait |
| `imprecis` | appui réel mais déformé : chiffre arrondi, nuance perdue (« probablement » disparu), superlatif ajouté, causalité ou finalité ajoutée, chronologie inversée, **remplissage** (appréciation, commentaire, transition ou adverbe d'insistance absents de la source : « une page se tourne », « bel et bien »), temps ou mode changé (« aura provoqué » devenu « aurait provoqué »), **référent ambigu** (un pronom, « le couple », « en » qui se rattache au mauvais nom, y compris en lisant la carte à la suite de la précédente) |
| `non_soutenu` | au moins une affirmation absente de la source : fait extérieur, détail inventé, dialogue, pensée, émotion |

Sois littéral. « Construite en deux ans » n'est pas soutenu par « les travaux débutent en 1887
et s'achèvent en 1889 » si les mois montrent autre chose. Une émotion n'est soutenue que si la
source la nomme.

Seuils :
- **Lis chaque carte à la suite de la précédente**, comme le lecteur : c'est là que les
  référents ambigus apparaissent.
- **Connecteurs** : « pourtant », « car », « comme », « pour » (finalité), « ensuite »,
  « aussitôt » sont des affirmations. Non soutenus par la source → `imprecis`.
- **Compression** (« concours pour une tour » au lieu de « concours pour étudier la possibilité
  d'élever une tour ») : `conforme` si le lecteur n'en retire pas une idée fausse, surtout sur
  le sujet du titre ou de l'accroche ; sinon `imprecis`.
- **Qualificatif omis** sans changer le sens (« bois ouverts » → « bois ») : `conforme`.
  Omis en changeant le sens (« extra-conjugale », « parfois », « selon certaines sources ») :
  `imprecis`.
- **Résumé qui regroupe** des faits de la carte (« elle intervient dans la politique grecque »
  pour un financement de campagne de presse) : `conforme` s'il ne juge pas et que les faits
  regroupés sont dans la carte ; `imprecis` s'il ajoute une appréciation ou élargit la portée.
- **Erreur ou contradiction de la source** : une carte qui l'évite est `conforme`. Une carte qui
  la recopie, ou qui la « corrige » avec une connaissance extérieure, est `imprecis` ou
  `non_soutenu`. Note l'erreur de la source dans `remarques`.

## 2. Contrôle d'ensemble

- **Omissions qui faussent** : la source contient-elle une controverse, une critique, un échec,
  un bilan humain, une incertitude ou un débat qui touche le fil raconté et qu'aucune carte ne
  reflète ? Test : un lecteur qui ne lit que l'histoire aurait-il une idée fausse du sujet ?
  Si oui, c'est une omission : liste-la avec le passage source concerné. Une coupe qui laisse
  seulement le lecteur moins informé n'en est pas une (note-la dans `remarques` si utile).
- **Fait contesté** : une anecdote dont la source doute doit garder ce doute, et ne doit
  servir ni d'accroche ni de titre.
- **Article non labellisé** (`label` à `null`, champ `qualite` dans la source) : contrôle avec
  une rigueur accrue les accusations et attributions (qui a fait quoi, avec quelle certitude),
  les chiffres sans auteur et l'accroche. Un fait que la source avance sans l'attribuer, s'il
  est grave (culpabilité, nombre de victimes, montant), ne doit pas devenir accroche ou titre.
  Un superlatif ou une affirmation absolue non attribués (« le premier », « tous les systèmes »)
  est retiré, même au milieu du récit (`imprecis`). Un fait daté écrit au présent général
  (« un appel permet d'infecter un téléphone » pour une faille de 2019) est ancré dans son époque.
  Une attaque, une origine ou une intention imputée à un État ou un groupe sans que la source
  nomme qui l'impute est retirée, même au milieu du récit (`imprecis`) ; un mobile ou une
  finalité qui désigne implicitement un auteur compte comme une imputation.
- **Cohérence avec les histoires publiées** : une primauté (« le premier… ») ou un chiffre que
  contredit une autre histoire de `content/stories/` sur le même sujet est retiré ou attribué, et
  signalé dans `remarques` avec l'histoire concernée.
- **Titre** : promet-il ce que l'histoire tient, sans exagérer ? Ne présente-t-il pas comme
  propre au sujet un trait que la source attribue à tout un groupe ?
- **Accroche et fin** : la carte 1 et la dernière carte respectent-elles les mêmes règles que
  les autres (elles sont les plus tentées d'en rajouter) ? Pour corriger l'accroche, change le
  moins possible : garde son fait le plus frappant en tête et répare seulement le passage
  fautif (rattachement, ordre trompeur), plutôt que de réordonner la carte comme la source.
- **Nom hors extrait** : un nom que la carte ajoute alors que l'extrait dit « il » est soutenu
  s'il est établi par une carte précédente ; sinon `extrait_incomplet`.
- **Images** : pour chaque carte illustrée, retrouve l'image dans `images[]` de la source
  (même `id`) et vérifie que son `fichier` correspond au sujet de la carte (si le nom ne
  suffit pas à le dire, regarde l'image : télécharge la vignette de 500 px de son `url`), et que `auteur`,
  `licence` et `page_commons` sont identiques à la source (l'`url` peut différer par
  normalisation). À retirer :
  - une image hors sujet ;
  - une image trompeuse : autre lieu ; personne absente du récit qui passerait pour un
    personnage de la carte ; photo actuelle sur une carte qui raconte un événement passé
    (elle passerait pour une image d'époque). Une photo actuelle convient à une carte qui
    décrit le lieu en général ou aujourd'hui ;
  - une image dont l'`auteur` mentionne des droits de tiers (« permission », © d'une œuvre
    ou d'un éclairage).

## 3. Corrections

| Problème | Action |
|---|---|
| `extrait_incomplet` | remplace l'`extrait_source` par un passage exact qui couvre tout, ou scinde la carte |
| `imprecis` | réécris le `texte` pour coller à la source, nuance comprise |
| `non_soutenu` | retire l'affirmation, la remplace par un fait soutenu, ou supprime la carte |
| omission qui fausse | ajoute ou remplace une carte qui en rend compte, avec son extrait exact |
| image hors sujet ou trompeuse | retire `image` de la carte ; retire l'image de `images` si plus personne ne l'utilise ; note-la dans `images_retirees` |
| titre qui exagère | réécris-le, note-le dans `titre` du rapport |

Garde les règles de forme de `generate.md` (environ 60 mots par carte, le validateur accepte 45-75 ; 15-20 cartes ; une carte conforme n'est pas à rallonger, mêmes temps et
voix). **Une correction ne doit pas allonger l'histoire** : 20 cartes et 1 200 mots au maximum
(le validateur refuse au-delà). Si tu ajoutes une carte pour une omission, retire ou fusionne
la carte la moins utile au fil, et dis laquelle dans `remarques`. Après les corrections, lance `python3 pipeline/validate.py content/stories/<id>.json`
(ou `python` selon ta machine) et corrige jusqu'au ✓.

## 4. Verdict global

| Verdict | Condition |
|---|---|
| `publiable` | aucune correction nécessaire |
| `corrigee` | corrections faites, toutes les cartes sont maintenant `conforme`, validateur ✓ |
| `rejetee` | plus de 3 cartes `non_soutenu`, ou une omission qui fausse le sujet et ne tient pas en une carte, ou validateur toujours en échec après 3 essais |

Une histoire `rejetee` n'est pas corrigée plus avant : elle sera régénérée.

## 5. Rapport

Écris `pipeline/rapports/<id>.json` **en tout dernier**, une fois l'histoire corrigée et
validée : l'existence du rapport rend l'histoire publiable (`build_index.py`). Pas de rapport
provisoire.

Format :

```json
{
  "id": "<id>",
  "revision_wiki": <revision>,
  "verdict": "publiable | corrigee | rejetee",
  "cartes": [
    {
      "numero": 3,
      "verdict": "imprecis",
      "probleme": "« construite en deux ans » alors que la source donne 1887-1889 sans durée exacte",
      "action": "texte réécrit avec les années de la source"
    }
  ],
  "omissions": [
    {
      "sujet": "opposition des artistes en 1887",
      "passage_source": "<citation exacte>",
      "action": "carte 6 ajoutée"
    }
  ],
  "titre": { "verdict": "conforme", "probleme": "", "action": "" },
  "images_retirees": [
    { "id": "img4", "raison": "montre une autre princesse, absente du récit" }
  ],
  "omissions_ecartees": [
    { "sujet": "scandale de Panama", "raison": "hors du fil raconté, ne fausse pas le sujet" }
  ],
  "erreurs_source": [
    "contradiction : « aucun accident mortel » (Bilan) contre « un seul accident mortel » (Accidents)",
    "la source donne neuf ans en 1908 à un enfant né en 1902"
  ],
  "remarques": ["…"]
}
```

`cartes` ne liste que les cartes qui n'étaient pas `conforme` au départ (avec leur numéro
d'avant correction). `omissions` ne liste que les omissions corrigées ; celles examinées puis
jugées sans effet vont dans `omissions_ecartees`. `erreurs_source` liste les contradictions et
erreurs de la source rencontrées. `titre.verdict` vaut `conforme` ou `modifie`. Listes vides si rien à
signaler. `remarques` est une liste de phrases courtes.

Si tu as besoin de fichiers de travail, mets-les dans un dossier temporaire dédié à cet `<id>`,
hors du dépôt : d'autres vérifications peuvent tourner en parallèle.

À la fin, résume en une ligne par histoire : verdict, nombre de cartes corrigées, omissions.
