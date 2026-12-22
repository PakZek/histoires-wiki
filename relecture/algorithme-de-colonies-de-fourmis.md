# Colonies de fourmis : des pistes de phéromones aux algorithmes d'optimisation

![Safari_ants.jpg](https://thumb.wikimedia.org/wikipedia/commons/thumb/3/34/Safari_ants.jpg/1280px-Safari_ants.jpg)
<sub>Mehmet Karatay · CC BY-SA 3.0 · [Commons](https://commons.wikimedia.org/wiki/File:Safari_ants.jpg)</sub>

*Informatique · 5 min · 18 cartes* — [article source](https://fr.wikipedia.org/wiki/Algorithme_de_colonies_de_fourmis) (révision 239034804)

## Carte 1

Individuellement, les fourmis ont des capacités cognitives limitées. Collectivement, elles sont pourtant capables de trouver le chemin le plus court entre une source de nourriture et leur nid. Dans une série d'expériences menées à partir de 1989, des biologistes observent qu'une colonie qui a le choix entre deux chemins d'inégale longueur menant à de la nourriture a tendance à emprunter le plus court.

<details><summary>Extrait source</summary>

> En effet, celles-ci, bien qu’ayant individuellement des capacités cognitives limitées, sont capables collectivement de trouver le chemin le plus court entre une source de nourriture et leur nid.

Des biologistes ont ainsi observé, dans une série d’expériences menées à partir de 1989, qu’une colonie de fourmis ayant le choix entre deux chemins d’inégale longueur menant à une source de nourriture avait tendance à utiliser le chemin le plus court.

</details>

## Carte 2

Les algorithmes de colonies de fourmis s'inspirent du comportement des fourmis, ou d'autres espèces formant un superorganisme. Ils constituent une famille de métaheuristiques d'optimisation. Le premier, initialement proposé par Marco Dorigo et ses collègues dans les années 1990, vise à rechercher des chemins optimaux dans un graphe. Il s'inspire des fourmis cherchant un chemin entre leur colonie et de la nourriture.

<details><summary>Extrait source</summary>

> Les algorithmes de colonies de fourmis (en anglais : ant colony optimization, ou ACO) sont des algorithmes inspirés du comportement des fourmis, ou d'autres espèces formant un superorganisme, et qui constituent une famille de métaheuristiques d’optimisation.
Initialement proposé par Marco Dorigo et al. dans les années 1990, pour la recherche de chemins optimaux dans un graphe, le premier algorithme s’inspire du comportement des fourmis recherchant un chemin entre leur colonie et une source de nourriture.

</details>

## Carte 3

Un modèle explique le choix du chemin le plus court par les fourmis. Une « éclaireuse » parcourt plus ou moins au hasard les environs de la colonie. Si elle découvre une source de nourriture, elle rentre plus ou moins directement au nid, en laissant sur son chemin une piste de phéromones. Ces phéromones sont attractives : les fourmis passant à proximité tendent à suivre la piste et, en revenant au nid, la renforcent.

![Safari_ants.jpg](https://thumb.wikimedia.org/wikipedia/commons/thumb/3/34/Safari_ants.jpg/1280px-Safari_ants.jpg)
<sub>Mehmet Karatay · CC BY-SA 3.0 · [Commons](https://commons.wikimedia.org/wiki/File:Safari_ants.jpg)</sub>

<details><summary>Extrait source</summary>

> Un modèle expliquant ce comportement est le suivant :

une fourmi (appelée « éclaireuse ») parcourt plus ou moins au hasard l’environnement autour de la colonie ;
si celle-ci découvre une source de nourriture, elle rentre plus ou moins directement au nid, en laissant sur son chemin une piste de phéromones ;
ces phéromones étant attractives, les fourmis passant à proximité vont avoir tendance à suivre, de façon plus ou moins directe, cette piste ;
en revenant au nid, ces mêmes fourmis vont renforcer la piste ;

</details>

## Carte 4

Si deux pistes permettent d'atteindre la même source de nourriture, la plus courte est, dans le même temps, parcourue par plus de fourmis que la longue. Elle est donc de plus en plus renforcée, et de plus en plus attractive. La longue piste finit par disparaître, les phéromones étant volatiles. À terme, l'ensemble des fourmis a déterminé et « choisi » la piste la plus courte.

<details><summary>Extrait source</summary>

> si deux pistes sont possibles pour atteindre la même source de nourriture, celle étant la plus courte sera, dans le même temps, parcourue par plus de fourmis que la longue piste ;
la piste courte sera donc de plus en plus renforcée, et donc de plus en plus attractive ;
la longue piste, elle, finira par disparaître, les phéromones étant volatiles ;
à terme, l’ensemble des fourmis a donc déterminé et « choisi » la piste la plus courte.

</details>

## Carte 5

Les fourmis utilisent leur environnement comme support de communication. En déposant des phéromones, elles échangent indirectement de l'information, le tout décrivant l'état de leur « travail ». L'information échangée a une portée locale : seule une fourmi située à l'endroit du dépôt y a accès. Ce système, appelé « stigmergie », se retrouve chez plusieurs animaux sociaux. Il a notamment été étudié dans la construction de piliers dans les nids de termites.

<details><summary>Extrait source</summary>

> Les fourmis utilisent leur environnement comme support de communication : elles échangent indirectement de l’information en déposant des phéromones, le tout décrivant l’état de leur « travail ». L’information échangée a une portée locale, seule une fourmi située à l’endroit où les phéromones ont été déposées y a accès. Ce système porte le nom de « stigmergie », et se retrouve chez plusieurs animaux sociaux (il a notamment été étudié dans le cas de la construction de piliers dans les nids de termites).

</details>

## Carte 6

Le mécanisme qui résout un problème trop complexe pour des fourmis seules est auto-organisé. Ses rétroactions sont positives, le dépôt de phéromone attirant d'autres fourmis qui renforcent la piste, et négatives, l'évaporation empêchant le système de s'emballer. En théorie, si la quantité de phéromone restait identique au cours du temps sur toutes les branches, aucune ne serait choisie. Or, du fait des rétroactions, une faible variation est amplifiée et permet de choisir une branche.

<details><summary>Extrait source</summary>

> Le mécanisme permettant de résoudre un problème trop complexe pour être abordé par des fourmis seules est un bon exemple de système auto-organisé. Ce système repose sur des rétroactions positives (le dépôt de phéromone attire d’autres fourmis qui vont la renforcer à leur tour) et négatives (la dissipation de la piste par évaporation empêche le système de s'emballer). Théoriquement, si la quantité de phéromone restait identique au cours du temps sur toutes les branches, aucune piste ne serait choisie. Or, du fait des rétroactions, une faible variation sur une branche va être amplifiée et permettre alors le choix d’une branche.

</details>

## Carte 7

Le premier algorithme proposé, l'Ant System ou « système fourmi », vise notamment à résoudre le problème du voyageur de commerce : trouver le plus court chemin reliant un ensemble de villes. Chaque fourmi parcourt un trajet et passe à chaque étape d'une ville à une autre selon des règles. Elle ne visite chaque ville qu'une fois. Plus une ville est loin, moins elle a de chances d'être choisie : c'est la « visibilité ».

<details><summary>Extrait source</summary>

> Le premier algorithme de colonies de fourmis proposé est appelé le Ant system (système fourmi). Il vise notamment à résoudre le problème du voyageur de commerce, où le but est de trouver le plus court chemin permettant de relier un ensemble de villes.
L’algorithme général est relativement simple, et repose sur un ensemble de fourmis, chacune parcourant un trajet parmi ceux possibles. À chaque étape, la fourmi choisit de passer d’une ville à une autre en fonction de quelques règles :

elle ne peut visiter qu’une fois chaque ville ;
plus une ville est loin, moins elle a de chance d’être choisie (c’est la « visibilité ») ;

</details>

## Carte 8

Dans l'algorithme, plus la piste de phéromone disposée sur l'arête entre deux villes est intense, plus ce trajet a de chances d'être choisi. Une fois son trajet terminé, la fourmi dépose des phéromones sur l'ensemble des arêtes parcourues, et en dépose davantage si le trajet est court. Les pistes de phéromones s'évaporent à chaque itération.

<details><summary>Extrait source</summary>

> plus l'intensité de la piste de phéromone disposée sur l’arête entre deux villes est grande, plus le trajet aura de chance d’être choisi ;
une fois son trajet terminé, la fourmi dépose, sur l’ensemble des arêtes parcourues, plus de phéromones si le trajet est court ;
les pistes de phéromones s’évaporent à chaque itération.

</details>

## Carte 9

La « règle aléatoire de transition proportionnelle » régit les déplacements. Jik liste les déplacements possibles d'une fourmi k sur une ville i, τij(t) est l'intensité de la piste à l'itération t, ηij la visibilité, inverse de la distance entre i et j. α et β contrôlent l'importance relative de τij et ηij. En pratique, pour que les fourmis explorent des pistes inédites, γ contrôle une probabilité non nulle d'explorer les villes « inconnues ».

<details><summary>Extrait source</summary>

> La règle de déplacement, appelée « règle aléatoire de transition proportionnelle », est écrite mathématiquement sous la forme suivante :

pijk(t)={τij(t)α⋅ηijβ∑l∈Jikτil(t)α⋅ηilβsij∈Jik0sij∉Jik,
où Jik est la liste des déplacements possibles pour une fourmi k lorsqu’elle se trouve sur une ville i, ηij la visibilité, qui est égale à 1dij (l’inverse de la distance de deux villes i et j) et τij(t) l’intensité de la piste à une itération donnée t. Les deux principaux paramètres contrôlant l’algorithme sont α et β, qui contrôlent l’importance relative de l’intensité et de la visibilité d’une arête.
En pratique, pour que les fourmis explorent des pistes non découvertes, on attribue une probabilité non nulle d'exploration de ces villes « inconnues », contrôlée par le paramètre γ.

</details>

## Carte 10

Sa tournée des villes effectuée, une fourmi k dépose une quantité Δτijk de phéromone sur chaque arête de son parcours. La formule fait intervenir Tk(t), la tournée faite par la fourmi à l'itération t, Lk(t), la longueur du trajet, et Q, un paramètre de réglage. Une arête qui n'appartient pas à la tournée reçoit une quantité nulle.

<details><summary>Extrait source</summary>

> Une fois la tournée des villes effectuée, une fourmi k dépose une quantité Δτijk de phéromone sur chaque arête de son parcours :

Δτijk(t)={QLk(t)si(i,j)∈Tk(t)0si(i,j)∉Tk(t),
où Tk(t) est la tournée faite par la fourmi k à l’itération t, Lk(t) la longueur du trajet et Q un paramètre de réglage.

</details>

## Carte 11

À la fin de chaque itération, les phéromones déposées aux itérations précédentes s'évaporent de ρτij(t). La nouvelle intensité réunit les phéromones qui ne se sont pas évaporées et celles qui viennent d'être déposées : τij(t+1) est égal à (1−ρ)τij(t), plus la somme des Δτijk(t) des m fourmis. Dans cette formule, m est le nombre de fourmis utilisées pour l'itération t, et ρ un paramètre de réglage.

<details><summary>Extrait source</summary>

> À la fin de chaque itération de l’algorithme, les phéromones déposées aux itérations précédentes par les fourmis s’évaporent de ρτij(t).
Et à la fin de l'itération, on a la somme des phéromones qui ne se sont pas évaporées et de celles qui viennent d'être déposées :

τij(t+1)=(1−ρ)τij(t)+∑k=1mΔτijk(t),
où m est le nombre de fourmis utilisées pour l’itération t et ρ un paramètre de réglage.

</details>

## Carte 12

À l'origine, l'algorithme de colonies de fourmis est surtout utilisé pour produire des solutions quasi optimales au problème du voyageur de commerce, puis, plus généralement, aux problèmes d'optimisation combinatoire. Depuis ses débuts, son emploi s'est étendu à plusieurs domaines, depuis l'optimisation continue jusqu'à la classification ou au traitement d'images.

<details><summary>Extrait source</summary>

> L’algorithme de colonies de fourmis a été à l’origine surtout utilisé pour produire des solutions quasi optimales au problème du voyageur de commerce, puis, plus généralement, aux problèmes d’optimisation combinatoire. On observe que depuis ses débuts son emploi s'est étendu à plusieurs domaines, depuis l’optimisation continue jusqu’à la classification ou encore le traitement d’images.

</details>

## Carte 13

Une partie des algorithmes, notamment ceux conçus par M. Dorigo et ses collègues, sont maintenant regroupés sous le terme « Ant Colony Optimisation » (ACO). Ce cadre se limite cependant aux algorithmes qui construisent des solutions sous la forme de paramètres associés aux composants d'un graphe, à l'aide d'un modèle statistique biaisé.

<details><summary>Extrait source</summary>

> Une partie des algorithmes (notamment ceux conçus par M. Dorigo et ses collègues) sont maintenant regroupés sous le terme de « Ant Colony Optimisation » (ACO). Ce cadre se limite cependant aux algorithmes construisant des solutions sous la forme de paramètres associés aux composants d'un graphe, à l'aide d'un modèle statistique biaisé.

</details>

## Carte 14

Le Max-Min Ant System (MMAS) est une variante efficace du système fourmi. Seules les meilleures fourmis y tracent des pistes, et le dépôt de phéromones est limité par deux bornes. La borne supérieure empêche une piste d'être trop renforcée. La borne inférieure laisse à n'importe quelle solution la possibilité d'être explorée. Cet algorithme atteint de meilleurs résultats que l'original et évite notamment une convergence prématurée.

<details><summary>Extrait source</summary>

> Une variante efficace du système formique est le Max-Min Ant System (MMAS), où seules les meilleures fourmis tracent des pistes et où le dépôt de phéromones est limité par une borne supérieure (empêchant une piste d’être trop renforcée) et une borne inférieure (laissant la possibilité d’être explorée à n’importe quelle solution). Cet algorithme atteint de meilleurs résultats que l’original, et évite notamment une convergence prématurée.

</details>

## Carte 15

L'autre variante la plus connue, l'Ant Colony System (ACS), ajoute à une nouvelle règle de déplacement, « pseudo-aléatoire proportionnelle », une mise à jour « locale » des pistes, pour diversifier la recherche. Pour certaines versions, on peut prouver la convergence : la capacité à trouver l'optimum global en un temps fini. La première preuve date de 2000, puis viennent celles pour ACS et MMAS. La vitesse de convergence est très difficile à estimer théoriquement.

<details><summary>Extrait source</summary>

> L’autre variante la plus connue est le Ant Colony System (ACS), où à une nouvelle règle de déplacement (appelée « règle pseudo-aléatoire proportionnelle ») s’ajoute un processus de mise à jour « locale » des éléments des pistes de phéromones, l’objectif de ce mécanisme étant d’augmenter la diversification de la recherche.
Il est possible, pour certaines versions, de prouver que l’algorithme est convergent (c’est-à-dire qu’il est capable de trouver l’optimum global en un temps fini). La première preuve de convergence d'un algorithme de colonies de fourmis fut apportée en 2000, pour l’algorithme graph-base ant system, puis pour les algorithmes ACS et MMAS. Comme pour la plupart des métaheuristiques, il est très difficile d’estimer théoriquement la vitesse de convergence.

</details>

## Carte 16

D'après certains auteurs, leur aspect constructif différencierait les algorithmes de colonies de fourmis de métaheuristiques proches, comme l'optimisation par essaim particulaire. Dans un problème combinatoire, la meilleure solution peut finir par être trouvée alors même qu'aucune fourmi ne l'a effectivement éprouvée. Pour le voyageur de commerce, le chemin le plus court peut ainsi être construit à partir des segments les plus renforcés des meilleures solutions.

<details><summary>Extrait source</summary>

> D’après certains auteurs, ce qui différencierait les algorithmes de colonies de fourmis d’autres métaheuristiques proches (telles que les algorithmes à estimation de distribution ou l’optimisation par essaim particulaire) serait justement son aspect constructif. En effet, dans les problèmes combinatoires, il est possible que la meilleure solution finisse par être trouvée, alors même qu’aucune fourmi ne l’aura éprouvée effectivement. Ainsi, dans l’exemple du problème du voyageur de commerce, il n’est pas nécessaire qu’une fourmi parcoure effectivement le chemin le plus court : celui-ci peut être construit à partir des segments les plus renforcés des meilleures solutions.

</details>

## Carte 17

Définir ces algorithmes par leur aspect constructif peut cependant poser problème avec des variables réelles, où aucune structure de voisinage n'existe. Le comportement collectif des insectes sociaux reste une source d'inspiration pour les chercheurs. La grande diversité des algorithmes se réclamant de l'auto-organisation dans les systèmes biologiques a donné lieu au concept d'« intelligence en essaim », un cadre très général dans lequel s'inscrivent les algorithmes de colonies de fourmis.

<details><summary>Extrait source</summary>

> Cependant, cette définition peut poser problème dans le cas des problèmes à variables réelles, où aucune structure du voisinage n’existe.
Le comportement collectif des insectes sociaux reste une source d’inspiration pour les chercheurs. La grande diversité d’algorithmes (pour l’optimisation ou non) se réclamant de l’auto-organisation dans les systèmes biologiques a donné lieu au concept d’« intelligence en essaim », qui est un cadre très général, dans lequel s’inscrivent les algorithmes de colonies de fourmis.

</details>

## Carte 18

Quand le graphe étudié peut changer en cours d'exécution, les variantes combinatoires peuvent avoir un avantage sur les autres métaheuristiques : la colonie s'adapte de façon relativement flexible, ce qui semble intéressant pour le routage réseau. Ces algorithmes ont été appliqués à de nombreux problèmes, de l'affectation quadratique au repli de protéine ou au routage de véhicules. L'algorithme de base a aussi été adapté aux problèmes dynamiques ou stochastiques, ainsi qu'aux implémentations parallèles.

<details><summary>Extrait source</summary>

> Les variantes combinatoires peuvent avoir un avantage, par rapport aux autres métaheuristiques, dans le cas où le graphe étudié peut changer dynamiquement au cours de l’exécution : la colonie de fourmis s’adaptera de façon relativement flexible aux changements. Ceci semble être intéressant pour le routage réseau.
Les algorithmes de colonies de fourmis ont été appliqués à un grand nombre de problèmes d’optimisation combinatoire, allant de l'affectation quadratique au repli de protéine ou au routage de véhicules. Comme beaucoup de métaheuristiques, l’algorithme de base a été adapté aux problèmes dynamiques, en variables réelles, aux problèmes stochastiques, multi-objectifs ou aux implémentations parallèles, etc.

</details>
