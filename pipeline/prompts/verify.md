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
3. Donne un verdict à la carte :

| Verdict | Quand |
|---|---|
| `conforme` | toutes les affirmations sont dans l'extrait, avec les mêmes nuances |
| `extrait_incomplet` | tout est dans la source, mais une partie hors de l'extrait |
| `imprecis` | appui réel mais déformé : chiffre arrondi, nuance perdue (« probablement » disparu), superlatif ajouté, causalité ajoutée, chronologie inversée |
| `non_soutenu` | au moins une affirmation absente de la source : fait extérieur, détail inventé, dialogue, pensée, émotion |

Sois littéral. « Construite en deux ans » n'est pas soutenu par « les travaux débutent en 1887
et s'achèvent en 1889 » si les mois montrent autre chose. Une émotion n'est soutenue que si la
source la nomme.

## 2. Contrôle d'ensemble

- **Omissions qui faussent** : la source contient-elle une controverse, une critique, un échec,
  un bilan humain, une incertitude ou un débat qui touche le fil raconté et qu'aucune carte ne
  reflète ? Liste chaque omission avec le passage source concerné.
- **Titre** : promet-il ce que l'histoire tient, sans exagérer ?
- **Accroche et fin** : la carte 1 et la dernière carte respectent-elles les mêmes règles que
  les autres (elles sont les plus tentées d'en rajouter) ?
- **Images** : pour chaque carte illustrée, retrouve l'image dans `images[]` de la source
  (même `id`) et vérifie que son `fichier` correspond au sujet de la carte. Une image
  hors sujet ou trompeuse (un autre lieu, une autre époque) est à retirer de la carte.

## 3. Corrections

| Problème | Action |
|---|---|
| `extrait_incomplet` | remplace l'`extrait_source` par un passage exact qui couvre tout, ou scinde la carte |
| `imprecis` | réécris le `texte` pour coller à la source, nuance comprise |
| `non_soutenu` | retire l'affirmation, la remplace par un fait soutenu, ou supprime la carte |
| omission qui fausse | ajoute ou remplace une carte qui en rend compte, avec son extrait exact |
| image hors sujet | retire `image` de la carte ; retire l'image de `images` si plus personne ne l'utilise |

Garde les règles de forme de `generate.md` (50-70 mots par carte, 16-20 cartes, mêmes temps et
voix). Après les corrections, lance `python pipeline/validate.py content/stories/<id>.json` et
corrige jusqu'au ✓.

## 4. Verdict global

| Verdict | Condition |
|---|---|
| `publiable` | aucune correction nécessaire |
| `corrigee` | corrections faites, toutes les cartes sont maintenant `conforme`, validateur ✓ |
| `rejetee` | plus de 3 cartes `non_soutenu`, ou une omission qui fausse le sujet et ne tient pas en une carte, ou validateur toujours en échec après 3 essais |

Une histoire `rejetee` n'est pas corrigée plus avant : elle sera régénérée.

## 5. Rapport

Écris `pipeline/rapports/<id>.json` :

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
  "images_retirees": ["img4"],
  "remarques": "…"
}
```

`cartes` ne liste que les cartes qui n'étaient pas `conforme` au départ (avec leur numéro
d'avant correction). Listes vides si rien à signaler.

À la fin, résume en une ligne par histoire : verdict, nombre de cartes corrigées, omissions.
