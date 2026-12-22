# Le programme d'échecs de Dietrich Prinz, des mats en deux coups sur ordinateur en 1951

*Informatique · 5 min · 16 cartes* — [article source](https://fr.wikipedia.org/wiki/Programme_d%27%C3%A9checs_de_Dietrich_Prinz) (révision 242172190)

## Carte 1

Avec ce programme d'échecs, impossible de jouer une partie classique contre l'ordinateur : les capacités de l'appareil sont trop limitées. Dietrich Prinz est obligé de s'en tenir à une étude de la finale, en particulier les mats en deux coups. Développé à partir de 1949, son programme est fonctionnel en novembre 1951, sur le Ferranti Mark I.

<details><summary>Extrait source</summary>

> Dans le cadre d'une collaboration entre Ferranti et l'université de Manchester, le pionnier de l'informatique britannique Dietrich Prinz participe à la création du Ferranti Mark I et de ses prototypes, le SSEM et le Manchester Mark I. Prinz développe son programme sur le Ferranti Mark I à partir de 1949, programme qui est fonctionnel en novembre 1951. Les capacités limitées de l'appareil ne permettent pas de jouer une partie d'échecs classique contre l'ordinateur et obligent Prinz à mettre en œuvre seulement une étude de la finale, en particulier les mats en deux coups.

</details>

## Carte 2

Parfois appelé Robot Chess ou Mate-in-two, il fonctionne pour la première fois en novembre 1951 à l'université de Manchester, sur le premier ordinateur à usage commercial. C'est le premier programme informatique de jeu d'échecs à fonctionner sur un ordinateur. Seul le précède le Turochamp d'Alan Turing, un programme d'échecs théorique. Ce programme est un précurseur de l'intelligence artificielle.

<details><summary>Extrait source</summary>

> Le programme d'échecs de Dietrich Prinz (parfois appelé Robot Chess ou Mate-in-two) fonctionne pour la première fois en novembre 1951 sur le Ferranti Mark I de l'université de Manchester, premier ordinateur à usage commercial. Précurseur de l'intelligence artificielle, c'est le premier programme informatique de jeu d'échecs à fonctionner sur un ordinateur, seulement précédé par le programme d'échecs théorique d'Alan Turing, intitulé Turochamp.

</details>

## Carte 3

Dietrich Prinz est un pionnier de l'informatique d'origine allemande. À l'université Humboldt de Berlin, il a suivi les cours de Max Planck et d'Albert Einstein. Sa condition juive le pousse à fuir le Troisième Reich en 1938, puis il s'installe en Angleterre et devient britannique en 1947. À l'université de Manchester, ce « disciple » de Turing est communément appelé DP, ses initiales.

<details><summary>Extrait source</summary>

> Dietrich Prinz est un pionnier de l'informatique d'origine allemande, formé à l'université Humboldt de Berlin où il a suivi les cours de Max Planck et d'Albert Einstein. Sa condition juive le pousse à fuir le Troisième Reich en 1938, puis il s'installe en Angleterre. Il adopte la nationalité britannique en 1947. Communément appelé par ses initiales DP à l'université de Manchester, Prinz est une sorte de geek avant même l'invention du terme, et un « disciple » de Turing.

</details>

## Carte 4

Après la guerre, l'activité de l'entreprise Ferranti commence à diminuer, faute de commandes du ministère de la Défense britannique. Eric Grundy, un responsable, met alors en place une équipe chargée d'étudier les utilisations potentielles des ordinateurs. En 1947, il nomme Prinz responsable de l'équipe de développement informatique. Prinz travaille avec l'université de Manchester au développement d'ordinateurs.

<details><summary>Extrait source</summary>

> Après la guerre, l'activité de l'entreprise Ferranti commence à diminuer, faute de commandes du Ministère de la défense du Royaume-Uni. Eric Grundy, un responsable, met alors en place une équipe qui a pour but d'étudier les utilisations potentielles des ordinateurs. En 1947, il nomme Dietrich Prinz responsable de l'équipe de développement informatique. Prinz travaille en collaboration avec l'université de Manchester au développement d’ordinateurs.

</details>

## Carte 5

Prinz apprend à programmer le Mark I dans des séminaires dirigés par Turing et Popplewell. Il voit dans la programmation d'échecs « un indice sur les méthodes qui pourraient être utilisées pour traiter les problèmes structurels ou logistiques se produisant dans d'autres domaines, par le biais d'ordinateurs électroniques ». Son intérêt pour les programmes d'échecs est probablement influencé par Turing.

<details><summary>Extrait source</summary>

> Prinz apprend la programmation sur le Mark I par l'intermédiaire de séminaires dirigés par Turing et Popplewell. Il voit dans la programmation d'échecs « un indice sur les méthodes qui pourraient être utilisées pour traiter les problèmes structurels ou logistiques se produisant dans d'autres domaines, par le biais d'ordinateurs électroniques ». Son intérêt pour les programmes informatiques d'échecs est probablement influencé par Alan Turing.

</details>

## Carte 6

Les capacités techniques limitées du Ferranti Mark I n'imposent pas seulement à Prinz de réduire le jeu aux mats en deux coups. Pour que les tâches s'exécutent dans le délai le plus court possible, les règles expliquées à la machine sont restreintes : aucune distinction entre mat et pat, pas de roque, pas de mouvement de deux pas du pion, pas de prise en passant, pas de promotion.

<details><summary>Extrait source</summary>

> Les capacités techniques limitées du Ferranti Mark I n'imposent pas seulement à Prinz de réduire le jeu aux mats en deux coups. Afin de permettre l'exécution des tâches dans le délai le plus court possible, quelques restrictions sont imposées à la manière dont les règles sont expliquées à la machine. Notamment, aucune distinction n'est faite entre mat et pat, le roque n'est pas autorisé, ni les mouvements de deux pas du pion, ni la prise en passant, ni la promotion.

</details>

## Carte 7

Chaque partie jouée par le programme exige l'évaluation de plusieurs milliers de coups : c'est une recherche par force brute. Turochamp, lui, effectue moins de recherches, car il est fondé sur une recherche de type heuristique. Prinz a choisi la force brute parce qu'un jeu aussi simplifié n'a nul besoin d'une recherche heuristique.

<details><summary>Extrait source</summary>

> Chaque partie jouée par le programme exige l'évaluation de plusieurs milliers de coups, soit une recherche par force brute, contrairement à Turochamp qui effectue moins de recherches, car il est fondé sur une recherche de type heuristique. Prinz a pris cette option parce qu'un jeu aussi simplifié n'a nul besoin d'une recherche heuristique.

</details>

## Carte 8

Le programme et la position initiale des pièces sont fournis à la machine sur une bande perforée et transférés dans sa mémoire magnétique. Une routine initiale les passe dans la mémoire électronique, puis les calculs démarrent. Le programme examine d'abord toutes les cases reliées à celle du roi par un mouvement de cavalier : lesquelles sont occupées, quelle pièce est à côté, et si c'est bien un cavalier. Ces vérifications sont répétées pour chaque pièce.

<details><summary>Extrait source</summary>

> Le programme et la position initiale des pièces sont fournis à la machine par l'intermédiaire d'une bande perforée et transférés dans sa mémoire magnétique. Une routine initiale transfère les données dans la mémoire électronique, puis l'ordinateur démarre les calculs. Le programme examine d'abord toutes les cases reliées à celle du roi par un mouvement de cavalier afin de savoir si ce dernier figure sur le plateau, quelles cases sont alors occupées, quelle pièce est à côté et finalement si c'est bien un cavalier. Cette série de vérifications est répétée pour chaque pièce.

</details>

## Carte 9

Le programme met plus de temps à choisir son coup qu'un joueur humain. Une grande partie du temps va à des tests d'autocontrôle. L'autre tâche consommatrice de temps est le transfert des données entre stockage magnétique et électronique, comme celui des sous-programmes et des positions : neuf de ces transferts sont effectués à chaque coup.

<details><summary>Extrait source</summary>

> Le programme met plus de temps à choisir son coup qu'un joueur humain. Par exemple, un simple coup demande quinze minutes à l'ordinateur pour imprimer la solution.
Une grande partie du temps utilisé par le programme est allouée à des tests d'autocontrôle. L'autre tâche consommatrice de temps est le transfert magnétique des données entre le stockage magnétique et électronique, comme celui des sous-programmes et des données concernant les positions et les déplacements. Neuf de ces transferts de données sont effectués à chaque coup.

</details>

## Carte 10

Dans un problème d'échecs, le programme doit trouver un coup pour les blancs permettant le mat au coup suivant, quel que soit le choix des noirs. Les cases sont anormalement numérotées : 68 correspond à h6. La solution est « Rook in 68 » (« Tour en 68 »), c'est-à-dire Th6 : quand il la trouve, il annonce « mate ». Il a d'abord essayé, dans l'ordre, gxh7, Tg1, Tf1 et d'autres coups, jusqu'à Th5.

<details><summary>Extrait source</summary>

> Le programme doit trouver un coup pour les blancs permettant de faire échec et mat au coup suivant quel que soit le choix des noirs. Les cases sont anormalement numérotées, de gauche à droite et de 11 à 18 pour la ligne du bas, puis de 21 à 28 pour la deuxième, et ainsi de suite, jusqu'à la ligne la plus haute (de 81 à 88). La case 68 est donc en ligne 6 et en colonne 8 (h6). Le programme imprime toutes les positions testées, puis annonce « mate » lorsqu'il trouve la solution. Dans le schéma à la droite, c'est Rook in 68 (« Tour en 68 »), c'est-à-dire Th6. Le programme a préalablement essayé dans l'ordre les coups P78 (gxh7), T17 (Tg1), T16 (Tf1), T15 (Te1), T14 (Td1), T13 (Tc1), T12 (Tb1), T11 (Ta1), T28 (Th2), T38 (Th3), T48 (Th4), T58 (Th5).

</details>

## Carte 11

En 1952, Prinz publie tous les détails de son programme dans l'article « Robot Chess » du magazine Research. En 1953, B. V. Bowden le décrit dans son ouvrage Faster Than Thought. Pour lui, il ne peut servir que d'exemple grossier de la vitesse qu'un programme peut atteindre, et il démontre la nécessité d'améliorer matériel et programmation pour réaliser une machine capable de jouer aux échecs contre un humain.

<details><summary>Extrait source</summary>

> Prinz publie en 1952 tous les détails de son programme dans l'article « Robot Chess » du magazine Research (no 5, p. 261-266). L'article est réédité en 1988 dans le livre Computer Chess Compendium (p. 213-219).
B. V. Bowden décrit le programme dans son ouvrage de 1953 intitulé Faster Than Thought: Symposium on Digital Computing Machines. Pour lui, il ne peut que servir d'exemple grossier de la vitesse qu'un programme peut atteindre et fait la démonstration de la nécessité d'améliorer matériel et programmation, pour réaliser une machine capable de joueur aux échecs contre un humain.

</details>

## Carte 12

Selon Bowden, le programme peut être amélioré sur plusieurs aspects, en particulier l'utilisation de la mémoire électronique. De meilleures techniques de programmation peuvent réduire le temps de calcul en diminuant les échanges de données entre les espaces de stockage. Sa critique est sévère : si cette méthode rudimentaire est la seule disponible, une compétition dans des conditions raisonnables entre la machine et l'être humain est peu réaliste.

<details><summary>Extrait source</summary>

> Il considère que le programme peut être amélioré sur plusieurs aspects, en particulier au niveau de l'utilisation de la mémoire électronique. De meilleures techniques de programmation peuvent réduire le temps de calcul en diminuant les échanges de données entre les espaces de stockage. Il critique sévèrement le programme en ajoutant que si cette méthode rudimentaire de programmation est la seule à disposition, la compétition dans des conditions raisonnables entre la machine et l'être humain est peu réaliste.

</details>

## Carte 13

Bowden nuance cependant sa position : le programme a réussi à résoudre un problème en seulement quelques semaines d'apprentissage, un progrès plutôt raisonnable pour un joueur débutant. En 1972, Alex Bell évoque aussi le programme dans Games Playing with Computers, un ouvrage sur l'histoire des programmes d'échecs. Comme Bowden, il le juge trop rudimentaire pour rivaliser avec l'humain dans des conditions raisonnables.

<details><summary>Extrait source</summary>

> Il nuance cependant sa position en rappelant que le programme a réussi à résoudre un problème en seulement quelques semaines d'apprentissage, ce qui est un progrès plutôt raisonnable pour un joueur débutant. En 1972, Alex Bell évoque également le programme dans son ouvrage traitant de l'histoire des programmes informatiques d'échecs intitulé Games Playing with Computers. Comme Bowden, il juge le programme trop rudimentaire pour rivaliser avec l'humain dans des conditions raisonnables.

</details>

## Carte 14

Prinz rapporte que son programme, une fois fonctionnel, n'est plus jamais utilisé. La multiplication des ordinateurs ayant augmenté sa quantité de travail, il n'a pu s'occuper de tâches mineures comme la programmation de jeux d'échecs. Par la suite, il écrit un manuel pour le Ferranti Mark I, un modèle de clarté, à l'opposé de ceux de Turing, et continue à travailler à la musique sur ordinateur.

<details><summary>Extrait source</summary>

> Prinz rapporte que le programme, une fois devenu fonctionnel, n'est plus jamais utilisé. Il ajoute que la quantité de travail ayant augmenté à cause du plus grand nombre d'ordinateurs, il n'a pu s'affairer à des tâches mineures comme la programmation de jeux d'échecs. De plus, un problème d'échecs très légèrement plus compliqué aurait, selon lui, probablement nécessité des heures de calculs à un ordinateur. Par la suite, Prinz écrit un manuel pour le Ferranti Mark I, un modèle de clarté, à l'opposé de ceux écrits par Turing, tout en continuant à travailler à la musique sur ordinateur.

</details>

## Carte 15

Le programme de Prinz figure notablement dans l'histoire du jeu d'échecs sur ordinateur. Il figure également dans la genèse du jeu vidéo : les ouvrages traitant de l'histoire de ce média le citent comme le premier jeu fonctionnel sur un ordinateur. Il figure aussi parmi les précurseurs du développement de l'intelligence artificielle.

<details><summary>Extrait source</summary>

> Le programme d'échecs de Dietrich Prinz est unanimement désigné comme le premier programme de jeu à fonctionner sur un ordinateur multi-usage, en particulier sur le premier ordinateur commercial, le Ferranti Mark I, et figure notablement dans l'histoire du jeu d'échecs sur ordinateur. À ce titre, il figure également dans la genèse du jeu vidéo où il est cité dans les ouvrages traitant de l'histoire de ce média, comme le premier jeu fonctionnel sur un ordinateur. Il figure également parmi les précurseurs du développement de l'intelligence artificielle.

</details>

## Carte 16

Jack Copeland, auteur de nombreux ouvrages sur Turing, qualifie le programme de « moment important, de Big Bang des échecs sur ordinateur ». Il faut attendre 1958, avec le programme d'Alex Bernstein sur IBM 704, pour jouer une partie complète contre un ordinateur. Selon Copeland, malgré la simplicité du programme et le choix de la force brute, « l'importance de ce que Prinz a accompli est comparable au premier vol court des frères Wright ».

<details><summary>Extrait source</summary>

> Jack Copeland, qui a écrit de nombreux ouvrages sur la vie et l'œuvre d'Alan Turing, qualifie le programme de « moment important, de Big Bang des échecs sur ordinateur ». Si le programme de Prinz résout les mats en deux coups à partir de novembre 1951, il faut cependant attendre 1958 et le programme proposé par l'Américain Alex Bernstein sur IBM 704, pour pouvoir jouer à une partie d'échecs complète contre un ordinateur. Selon Copeland, malgré la simplicité du programme et le choix de la recherche par force brute, « l'importance de ce que Prinz a accompli est comparable au premier vol court des frères Wright ».

</details>
