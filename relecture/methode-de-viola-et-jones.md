# Viola et Jones : trouver des visages avec des rectangles de pixels et une cascade de classifieurs

![Face_detection_example_openCV.jpg](https://upload.wikimedia.org/wikipedia/commons/1/12/Face_detection_example_openCV.jpg)
<sub>FUSIA_Board_1998_L.jpg : F.U.S.I.A. assistant 
 derivative work: Sylenius ( talk ) · Public domain · [Commons](https://commons.wikimedia.org/wiki/File:Face_detection_example_openCV.jpg)</sub>

*Informatique · 5 min · 20 cartes* — [article source](https://fr.wikipedia.org/wiki/M%C3%A9thode_de_Viola_et_Jones) (révision 241170028)

## Carte 1

Un détecteur de visages se montre 600 fois plus rapide que celui de Schneiderman-Kanade et 15 fois plus rapide que celui de Rowley-Kanade, à taux de détection et de fausse alarme comparables, sur la base de visages MIT+CMU. Sur un PC Pentium III à 700 MHz, ses auteurs rapportent en moyenne 0,067 secondes par image de 384 × 288 pixels, soit 15 images par seconde, assez proche du temps réel vidéo (25 images par seconde).

<details><summary>Extrait source</summary>

> Sur un PC Pentium III cadencé à 700 MHz, les auteurs rapportent un temps de traitement moyen de 0,067 secondes pour une image de taille 384 × 288 pixels, correspondant à débit moyen de 15 images par seconde, assez proche des exigences du traitement vidéo en temps réel (soit 25 images par seconde). Finalement, sur la base de visages MIT+CMU, leur détecteur est 15 fois plus rapide que celui de Rowley-Kanade et 600 fois plus rapide que celui de Schneiderman-Kanade, pour des taux de détection et de fausse alarme comparables.

</details>

## Carte 2

Le 13 juillet 2001, Paul Viola et Michael Jones, alors employés au Cambridge Research Laboratory de la société américaine Compaq, publient pour la première fois la méthode qui porte leur nom. Suivent deux autres articles : une version moins détaillée, présentée en décembre 2001 à la conférence CVPR, et une version révisée en 2004.

<details><summary>Extrait source</summary>

> Paul Viola et Michael Jones, alors employés au Cambridge Research Laboratory de la société américaine Compaq, publient la méthode qui porte leur nom pour la première fois le 13 juillet 2001 dans le journal scientifique International Journal of Computer Vision (IJCV). Les deux auteurs publient ensuite deux autres articles sur la méthode : une version moins détaillée, présentée à la Conference on Computer Vision and Pattern Recognition (CVPR) en décembre 2001 et une version révisée en 2004, toujours dans IJCV.

</details>

## Carte 3

La méthode relève de l'apprentissage supervisé. Entraîner son classifieur demande de quelques centaines à plusieurs milliers d'exemples de l'objet à détecter. Ce classifieur cherche ensuite la présence éventuelle de l'objet dans une image en la parcourant de manière exhaustive, à toutes les positions et dans toutes les tailles possibles.

![Face_detection.jpg](https://upload.wikimedia.org/wikipedia/commons/e/ef/Face_detection.jpg)
<sub>Jimmy answering questions.jpg : Wikimania2009 Beatrice Murch 
 derivative work: Sylenius ( d ) · CC BY 3.0 · [Commons](https://commons.wikimedia.org/wiki/File:Face_detection.jpg)</sub>

<details><summary>Extrait source</summary>

> En tant que procédé d'apprentissage supervisé, la méthode de Viola et Jones nécessite de quelques centaines à plusieurs milliers d'exemples de l'objet que l'on souhaite détecter, pour entraîner un classifieur. Une fois son apprentissage réalisé, ce classifieur est utilisé pour détecter la présence éventuelle de l'objet dans une image en parcourant celle-ci de manière exhaustive, à toutes les positions et dans toutes les tailles possibles.

</details>

## Carte 4

Viola et Jones définissent des caractéristiques très simples, dites pseudo-Haar : des différences entre les sommes de pixels de zones rectangulaires adjacentes. Leurs exemples comptent 2, 3 ou 4 rectangles, et la somme des pixels sombres y est soustraite de celle des blancs. Le nom vient de leur similitude avec les ondelettes de Haar, caractéristiques proposées auparavant par Papageorgiou et dont les deux auteurs s'inspirent.

<details><summary>Extrait source</summary>

> Viola et Jones définissent des caractéristiques très simples, les caractéristiques pseudo-Haar, qui sont calculées par la différence des sommes de pixels de deux ou plusieurs zones rectangulaires adjacentes. La figure ci-contre donne des exemples des caractéristiques proposées par Viola et Jones à 2, 3 ou 4 rectangles, dans lesquelles la somme de pixels sombres est soustraite de la somme des pixels blancs. Leur nom vient de leur similitude avec les ondelettes de Haar, précédemment proposées comme caractéristiques par Papageorgiou et dont se sont inspirés Viola et Jones.

</details>

## Carte 5

Pour les calculer vite, ils proposent l'« image intégrale » : une image de même taille que l'originale, qui contient en chaque point la somme des pixels situés au-dessus de lui et à sa gauche. Quelle que soit sa taille, une caractéristique à deux rectangles se calcule alors en seulement 6 accès à cette image, donc en temps constant.

<details><summary>Extrait source</summary>

> Pour calculer rapidement et efficacement ces caractéristiques sur une image, les auteurs proposent également une nouvelle méthode, qu'ils appellent « image intégrale ». C'est une représentation sous la forme d'une image, de même taille que l'image d'origine, qui en chacun de ses points contient la somme des pixels situés au-dessus de lui et à sa gauche. Plus formellement, l'image intégrale ii au point (x,y) est définie à partir de l'image i par :

ii(x,y)=∑x′≤x, y′≤yi(x′,y′)
Grâce à cette représentation, une caractéristique formée de deux zones rectangulaires peut être calculée en seulement 6 accès à l'image intégrale, et donc en un temps constant quelle que soit la taille de la caractéristique.

</details>

## Carte 6

Le calcul porte sur toutes les positions et échelles dans une petite fenêtre, typiquement de 24 × 24 ou 20 × 15 pixels. En 24 × 24, l'exemple des auteurs donne environ 160 000 caractéristiques. En détection, la fenêtre parcourt l'image par pas de 1 pixel dans l'algorithme original, et grandit d'un facteur 1,25 jusqu'à la couvrir entièrement.

<details><summary>Extrait source</summary>

> Les caractéristiques sont calculées à toutes les positions et à toutes les échelles dans une fenêtre de détection de petite taille, typiquement de 24 × 24 pixels ou de 20 × 15 pixels. Un très grand nombre de caractéristiques par fenêtre est ainsi généré, Viola et Jones donnant l'exemple d'une fenêtre de taille 24 × 24 qui génère environ 160 000 caractéristiques.
En phase de détection, l'ensemble de l'image est parcourue en déplaçant la fenêtre de détection d'un certain pas dans le sens horizontal et vertical (ce pas valant 1 pixel dans l'algorithme original). Les changements d'échelles se font en modifiant successivement la taille de la fenêtre de détection. Viola et Jones utilisent un facteur multiplicatif de 1,25, jusqu'à ce que la fenêtre couvre la totalité de l'image.

</details>

## Carte 7

Pour choisir les meilleures caractéristiques, la méthode recourt au boosting : un classifieur « fort » est une combinaison pondérée de classifieurs « faibles », qui répondent en moyenne mieux que le hasard. Ici, chaque classifieur faible n'utilise qu'une caractéristique. L'apprendre, c'est trouver le seuil qui sépare le mieux exemples positifs et négatifs : il se réduit au couple (caractéristique, seuil).

<details><summary>Extrait source</summary>

> Le deuxième élément clé de la méthode de Viola et Jones est l'utilisation d'une méthode de boosting afin de sélectionner les meilleures caractéristiques. Le boosting est un principe qui consiste à construire un classifieur « fort » à partir d'une combinaison pondérée de classifieurs « faibles », c'est-à-dire donnant en moyenne une réponse meilleure qu'un tirage aléatoire. Viola et Jones adaptent ce principe en assimilant une caractéristique à un classifieur faible, en construisant un classifieur faible qui n'utilise qu'une seule caractéristique. L'apprentissage du classifieur faible consiste alors à trouver la valeur seuil de la caractéristique qui permet de mieux séparer les exemples positifs des exemples négatifs. Le classifieur se réduit alors à un couple (caractéristique, seuil).

</details>

## Carte 8

La sélection entraîne un classifieur faible pour chaque caractéristique et retient celui dont l'erreur est la plus faible sur l'ensemble d'apprentissage. Une distribution de probabilité sur cet ensemble est réévaluée à chaque itération : les exemples difficiles à classer reçoivent plus de poids. Le classifieur fort final construit par AdaBoost est composé de la somme pondérée des classifieurs sélectionnés.

<details><summary>Extrait source</summary>

> Cette sélection se fait en entraînant un classifieur faible pour toutes les caractéristiques et en sélectionnant celui avec l'erreur la plus faible sur l'ensemble d'apprentissage. L'algorithme tient également à jour une distribution de probabilité sur l'ensemble d'apprentissage, réévaluée à chaque itération en fonction des résultats de classification. En particulier, plus de poids est attribué aux exemples difficiles à classer, c'est-à-dire ceux dont l'erreur est élevée. Le classifieur « fort » final construit par AdaBoost est composé de la somme pondérée des classifieurs sélectionnés.

</details>

## Carte 9

Tester toutes les positions à plusieurs échelles coûte extrêmement cher en calcul. L'une des idées-clés pour réduire ce coût est une cascade de classifieurs appliqués l'un après l'autre. Chacun prend une décision. Acceptation : la fenêtre contient l'objet, et l'exemple passe au suivant. Rejet : elle ne le contient pas, et l'exemple est définitivement écarté.

<details><summary>Extrait source</summary>

> La méthode de Viola et Jones est basée sur une approche par recherche exhaustive sur l'ensemble de l'image, qui teste la présence de l'objet dans une fenêtre à toutes les positions et à plusieurs échelles. Cette approche est cependant extrêmement coûteuse en calcul. L'une des idées-clés de la méthode pour réduire ce coût réside dans l'organisation de l'algorithme de détection en une cascade de classifieurs. Appliqués séquentiellement, ces classifieurs prennent une décision d'acceptation — la fenêtre contient l'objet et l'exemple est alors passé au classifieur suivant —, ou de rejet — la fenêtre ne contient pas l'objet et dans ce cas l'exemple est définitivement écarté —.

</details>

## Carte 10

L'immense majorité des fenêtres testées ne contiennent pas l'objet : mieux vaut les rejeter avec le moins de calculs possible. Les classifieurs les plus simples, donc les plus rapides, ouvrent la cascade et écartent très vite la grande majorité des négatifs. La structure peut aussi se lire comme un arbre de décision dégénéré, à une seule branche par nœud.

<details><summary>Extrait source</summary>

> L'idée est que l'immense majorité des fenêtres testées étant négatives (c’est-à-dire ne contiennent pas l'objet), il est avantageux de pouvoir les rejeter avec le moins possible de calculs. Ici, les classifieurs les plus simples, donc les plus rapides, sont situés au début de la cascade, et rejettent très rapidement la grande majorité des exemples négatifs. Cette structure en cascade peut également s'interpréter comme un arbre de décision dégénéré, puisque chaque nœud ne comporte qu'une seule branche.

</details>

## Carte 11

En pratique, chaque étage de la cascade est un classifieur fort appris par AdaBoost. L'étage n apprend sur les exemples qui ont passé l'étage n−1 : son problème est plus difficile, et les classifieurs se complexifient à mesure qu'on monte. Le nombre d'étages est fixé par l'utilisateur ; la méthode originale en compte 38.

<details><summary>Extrait source</summary>

> En pratique, la cascade est constituée d'une succession d'étages, chacune étant formée d'un classifieur fort appris par AdaBoost. L'apprentissage du classifieur de l'étage n est réalisé avec les exemples qui ont passé l'étage n−1 ; ce classifieur doit donc faire face à un problème plus difficile : plus on monte dans les étages, plus les classifieurs sont complexes.
Le choix du nombre K d'étages est fixé par l'utilisateur ; dans leur méthode originale, Viola et Jones utilisent K=38 étages.

</details>

## Carte 12

Exemple avec 32 étages : pour finir à un taux de détection de 0,9 et de fausses alarmes de 10⁻⁶, chaque étage doit détecter à 0,997, mais peut tolérer 0,65 de fausses alarmes. Chaque étage ajouté réduit les fausses alarmes, mais aussi le taux de détection. Plusieurs chercheurs notent que filtrer vite les négatifs les plus simples n'est pas neuf : d'autres méthodes le font par heuristiques, comme la détection de la couleur chair.

<details><summary>Extrait source</summary>

> Si l'on prend l'exemple d'une cascade de 32 étages, pour obtenir une performance finale D=0.9 et F=10−6, chaque classifieur fort doit atteindre di=0,997, mais peut se permettre fi=0,65 (i.e. 0,6532=10−6 et 0,99732=0,9). Chaque étage ajouté diminue donc le nombre de fausses alarmes, mais aussi le taux de détection.
Plusieurs chercheurs font remarquer que cette idée de filtrer rapidement les exemples négatifs les plus simples n'est pas nouvelle. Elle existe dans d'autres méthodes sous forme d'heuristiques, comme la détection de la couleur chair ou une étape de pré-classification.

</details>

## Carte 13

Viola et Jones testent leur algorithme sur la base MIT+CMU : 130 images contenant 507 visages de face. Leur courbe ROC donne le taux de détection correct en fonction du nombre total de fausses alarmes sur ces images. Pour 50 fausses alarmes, par exemple, ils obtiennent 88,8 % de détection.

<details><summary>Extrait source</summary>

> Viola et Jones ont testé leur algorithme sur la base de visages MIT+CMU, constituée de 130 images contenant 507 visages de face. Ils présentent leur résultat sous la forme d'une courbe Receiver Operating Characteristic (ROC), qui donne le taux de détection correct en fonction du nombre de fausses alarmes total sur toutes les images du corpus. À titre d'exemple, pour 50 fausses alarmes, ils obtiennent un taux de détection de 88,8 %.

</details>

## Carte 14

Viola et Jones constatent des résultats globalement proches de ceux des autres détecteurs. Face à Rowley-Kanade, ils sont légèrement inférieurs quand les fausses alarmes sont peu nombreuses, et légèrement supérieurs quand elles sont nombreuses. La rapidité de détection, elle, dépend directement du nombre de caractéristiques évaluées, donc du contenu de l'image.

<details><summary>Extrait source</summary>

> Viola et Jones comparent également les performances de leur méthode aux détecteurs de visages existants, notamment celui de Rowley-Kanade. Ils constatent que les résultats sont globalement proches des autres détecteurs, quoique légèrement inférieures aux résultats de Rowley-Kanade pour un faible nombre de fausses alarmes, et légèrement supérieurs pour un nombre de fausses alarmes élevées.
La rapidité de détection, pour sa part, dépend directement du nombre de caractéristiques évaluées, donc du contenu de l'image.

</details>

## Carte 15

De très nombreuses améliorations suivent. En 2002, Lienhart et Maydt proposent de passer de 4 à 14 caractéristiques pseudo-Haar, introduisent des variantes tournées de 45° et étendent les images intégrales pour les calculer. D'autres travaux remplacent les caractéristiques de Haar, par exemple par des histogrammes de gradients orientés ou des motifs binaires locaux.

<details><summary>Extrait source</summary>

> De très nombreuses améliorations ont été proposées par la suite, visant à améliorer le paramétrage de la méthode, ou à en combler un certain nombre de limitations.
L'une des premières améliorations est apportée par Lienhart et Maydt en 2002. Ils proposent d'étendre l'ensemble de caractéristiques pseudo-Haar utilisé de 4 à 14 caractéristiques. De même, ils introduisent des caractéristiques « de biais » (tournées de 45°), ainsi qu'une méthode pour les calculer basée sur une extension des images intégrales.
D'autres types de caractéristiques ont également été utilisées en remplacement des caractéristiques de Haar : les histogrammes de gradients orientés, les motifs binaires locaux ou la covariance de région.

</details>

## Carte 16

En 2003, Viola et Jones étendent leur système aux piétons dans des vidéos, en ajoutant une information de mouvement. Une limite de la méthode est son manque de robustesse à la rotation et sa difficulté à apprendre plusieurs vues d'un objet, comme un visage de face et de profil. Les deux chercheurs proposent d'apprendre une cascade par orientation ou vue, qu'un arbre de décision sélectionne à la détection.

<details><summary>Extrait source</summary>

> Viola et Jones étendent en 2003 leur système à la détection de piétons dans des vidéos, en incluant une information de mouvement en plus de l'information d'apparence.
Une des limitations de la méthode est son manque de robustesse à la rotation, et sa difficulté à apprendre plusieurs vues d'un même objet. En particulier, il est difficile d'obtenir un classifieur capable de détecter à la fois des visages de face et de profil. Viola et Jones ont proposé une amélioration qui permet de corriger ce défaut, qui consiste à apprendre une cascade dédiée à chaque orientation ou vue, et à utiliser lors de la détection un arbre de décision pour sélectionner la bonne cascade à appliquer.

</details>

## Carte 17

Autre limite importante : apprendre la cascade demande généralement de plusieurs jours à plusieurs semaines de calcul, ce qui limite sévèrement les tests et le choix des paramètres. Aucune méthode optimale ne permet de fixer ceux-ci : nombre d'étages, ordre, taux de détection et de fausses alarmes par étage se choisissent par essais et erreurs. Plusieurs méthodes sont proposées pour déterminer automatiquement certains de ces seuils.

<details><summary>Extrait source</summary>

> Une autre limitation importante de la méthode de Viola et Jones concerne le temps d'apprentissage de la cascade, compris généralement entre plusieurs jours et plusieurs semaines de calcul, ce qui limite sévèrement les possibilités de tests et de choix des paramètres.
Un des problèmes majeurs de la méthode proposée par Viola et Jones est qu'il n'existe pas de méthode optimale pour choisir les différents paramètres régissant l'algorithme : le nombre d'étages, leur ordre ou les taux de détection et de fausses alarmes pour chaque étage doivent être choisis par essais et erreurs. Plusieurs méthodes sont proposées pour déterminer certains de ces seuils de manière automatique.

</details>

## Carte 18

Autre reproche : les décisions couperet prises à chaque étage font perdre de l'information. Certains chercheurs proposent de conserver l'information contenue dans la somme pondérée des classifieurs faibles, comme le « boosting chain » de Xiao. La « cascade souple » de Bourdev supprime les étages : un seul classifieur fort, et une décision possible à chaque évaluation d'un classifieur faible, sans taux cibles imposés.

<details><summary>Extrait source</summary>

> Un reproche également fait à la méthode concerne la perte d'information subie au passage d'un étage à l'autre de la cascade, perte due à l'effet couperet des décisions d'acceptation ou de rejet prises à chaque étage. Certains chercheurs proposent la solution de garder l'information contenue dans la somme pondérée des classifieurs faibles, par exemple le « boosting chain » de Xiao. Une modification plus radicale de structure est proposée par Bourdev et sa notion de cascade souple, qui consiste essentiellement à supprimer le concept d'étages, en formant un seul classifieur fort, donc une seule somme, et en permettant de prendre une décision à chaque évaluation de classifieur faible et de s'affranchir de la contrainte des taux de détection et de fausses alarmes cibles.

</details>

## Carte 19

La méthode a surtout été appliquée à la détection de visages et de personnes, principalement en raison des nombreuses applications de ces deux domaines, notamment en vidéosurveillance, en indexation d'images et de vidéo ou pour les interfaces homme-machine multimodales. Exemple grand public : les appareils photo numériques, où elle sert à la mise au point automatique sur les visages.

<details><summary>Extrait source</summary>

> La méthode de Viola et Jones a essentiellement été appliquée à la détection de visage et à la détection de personne, principalement en raison des nombreuses applications pratiques qu'offrent ces deux domaines, notamment en vidéosurveillance, en indexation d'images et de vidéo ou pour les interfaces homme-machine multimodales. Un exemple d'application grand public de la méthode est donné par les appareils photographiques numériques, où elle sert à effectuer la mise au point automatique sur les visages.

</details>

## Carte 20

La méthode est considérée comme l'une des plus importantes en détection d'objet. De nombreux chercheurs en vision par ordinateur reprennent des notions qu'elle introduit, comme l'image intégrale ou la cascade de classifieurs boostés. Elle dispose d'une implémentation sous licence BSD dans OpenCV, une bibliothèque très utilisée dans ce domaine.

![Face_detection_example_openCV.jpg](https://upload.wikimedia.org/wikipedia/commons/1/12/Face_detection_example_openCV.jpg)
<sub>FUSIA_Board_1998_L.jpg : F.U.S.I.A. assistant 
 derivative work: Sylenius ( talk ) · Public domain · [Commons](https://commons.wikimedia.org/wiki/File:Face_detection_example_openCV.jpg)</sub>

<details><summary>Extrait source</summary>

> Considérée comme étant l'une des plus importantes méthodes de détection d'objet, la méthode de Viola et Jones est notamment connue pour avoir introduit plusieurs notions reprises ensuite par de nombreux chercheurs en vision par ordinateur, à l'exemple de la notion d'image intégrale ou de la méthode de classification construite comme une cascade de classifieurs boostés.
Cette méthode bénéficie d'une implémentation sous licence BSD dans OpenCV, une bibliothèque très utilisée en vision par ordinateur.

</details>
