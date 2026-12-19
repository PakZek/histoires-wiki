# Marian Rejewski, le mathématicien polonais qui a reconstruit Enigma

![Poland_Bydgoszcz_Rejewski_monument.jpg](https://thumb.wikimedia.org/wikipedia/commons/thumb/8/8b/Poland_Bydgoszcz_Rejewski_monument.jpg/1280px-Poland_Bydgoszcz_Rejewski_monument.jpg)
<sub>Wojsyl · CC BY-SA 3.0 · [Commons](https://commons.wikimedia.org/wiki/File:Poland_Bydgoszcz_Rejewski_monument.jpg)</sub>

*Informatique · 5 min · 20 cartes* — [article source](https://fr.wikipedia.org/wiki/Marian_Rejewski) (révision 242057456)

## Carte 1

Le bureau du chiffre du renseignement militaire polonais, le Biuro Szyfrów, ne parvient pas à lire les messages chiffrés par la machine Enigma. À la fin de l'année 1932, il affecte à ce problème Marian Rejewski. Rejewski déduit le câblage interne secret de la machine après seulement quelques semaines.

<details><summary>Extrait source</summary>

> En 1929, alors que Rejewski étudie les mathématiques à l'université Adam-Mickiewicz de Poznań, il suit un cours de cryptologie dispensé par le bureau du chiffre du renseignement militaire polonais, le Biuro Szyfrów, auquel il s'associe en septembre 1932. Le bureau ne parvient pas à lire les messages chiffrés par Enigma et l'affecte sur ce problème à la fin de l'année 1932. Il déduit le câblage interne secret de la machine après seulement quelques semaines.

</details>

## Carte 2

En 1929, Rejewski suit un cours secret de cryptologie, organisé hors du campus par le bureau du chiffre. Ses camarades Henryk Zygalski et Jerzy Różycki sont, comme lui, parmi les rares à pouvoir le suivre tout en répondant aux exigences de leurs études. En France, en 1939, Rejewski découvre que le cours est « entièrement et littéralement » basé sur le livre du colonel français Marcel Givierge.

<details><summary>Extrait source</summary>

> en 1929, Rejewski commence à suivre un cours secret de cryptologie, ouvert le 15 janvier, organisé à l'intention de certains étudiants en mathématiques de langue allemande par le bureau du chiffre du renseignement militaire de l'État-major polonais, le Biuro Szyfrów, avec l'aide du professeur de l'institut Zdzisław Krygowski. Le cours se déroule hors du campus dans une installation militaire et, comme le découvre Rejewski en France en 1939, est « entièrement et littéralement » basé sur le livre Cours de cryptographie (1925) du colonel français Marcel Givierge. Rejewski et ses camarades Henryk Zygalski et Jerzy Różycki sont parmi les rares à pouvoir suivre le cours tout en répondant aux exigences de leurs études normales.

</details>

## Carte 3

Chaque message Enigma est chiffré avec des positions de départ des rotors, choisies par l'opérateur. Ce réglage est composé de trois lettres. Pour le transmettre, l'opérateur commence son message en l'envoyant sous une forme déguisée : un indicateur de six lettres, créé avec l'Enigma réglée sur un réglage de base commun à tous pour la journée. La construction de l'indicateur introduit une faille dans le chiffrement.

<details><summary>Extrait source</summary>

> Pour des raisons de sécurité, chaque message est chiffré en utilisant différentes positions de départ des rotors, sélectionnées par l'opérateur. Ce message est composé de trois lettres. Pour le transmettre à l'opérateur destinataire, l'opérateur d'envoi commence le message en envoyant le paramètre du message sous une forme déguisée : un indicateur à six lettres. L'indicateur est créé à l'aide de l'Enigma avec ses rotors réglés sur un réglage de base, global et commun pour la journée, partagé par tous les opérateurs. La manière particulière dont l'indicateur est construit introduit une faille dans le chiffrement.
Par exemple, si l'opérateur choisit le paramètre KYG pour un message, il commence par régler les rotors de l'Enigma sur le réglage de base, ce qui peut être GBL ce jour-là, puis chiffre le réglage du message sur l'Enigma à deux reprises, c'est-à-dire en entrant KYGKYG (ce qui peut donner quelque chose comme QZKBLX à la sortie).

</details>

## Carte 4

Le réglage du message est répété dans l'indicateur. Cette répétition est apparemment conçue comme un contrôle d'erreur, mais elle a pour effet imprévu d'affaiblir considérablement le chiffrement. Rejewski sait donc que, dans l'indicateur en clair, les première et quatrième lettres, les deuxième et cinquième et les troisième et sixième sont identiques. Ces relations peuvent être exploitées pour percer le chiffrement.

<details><summary>Extrait source</summary>

> La répétition de la configuration du message est apparemment conçue comme un contrôle d'erreur permettant de détecter les déformations, mais elle a pour effet imprévu d'affaiblir considérablement le chiffrement. En raison de la répétition du réglage du message par l'indicateur, Rejewski sait que, dans le texte en clair de l'indicateur, les première et quatrième lettres, les deuxième et cinquième et les troisième et sixième sont identiques. Ces relations peuvent donc être exploitées pour percer le chiffrement.

</details>

## Carte 5

Par exemple, si quatre messages du même jour portent les indicateurs BJGTDN, LIFBAB, ETULZR et TFREII, leurs première et quatrième lettres lient B à T, L à B, E à L et T à E. Avec assez de messages, Rejewski peut construire des séquences entières de relations : B est liée à T, puis à E, puis à L, et à B. C'est un cycle de 4.

<details><summary>Extrait source</summary>

> Rejewski étudie ces paires de lettres. Par exemple, s'il y a quatre messages le même jour portant les indicateurs suivants : BJGTDN, LIFBAB, ETULZR, TFREII, puis en regardant les première et quatrième lettres de chaque série, il sait que certaines paires de lettres sont liées. B est liée à T, L à B, E à L et T à E : (B, T), (L, B), (E, L) et (T, E). S'il a assez de messages différents pour travailler, il peut construire des séquences entières de relations : la lettre B est liée à T, elle-même à E, puis à L, et à B. C'est une permutation circulaire ou un cycle de 4, car il faut quatre sauts pour revenir à la lettre de départ.

</details>

## Carte 6

Rejewski est aidé par des documents cryptographiques que le Deuxième Bureau français, dirigé par le futur général Gustave Bertrand, a obtenus et transmis au Biuro Szyfrów. Ils proviennent d'un espion du service cryptographique allemand, Hans-Thilo Schmidt. Vers les 9-10 décembre 1932, ils sont donnés à Rejewski. Ils lui permettent de réduire le nombre d'inconnues et de résoudre le câblage des rotors et du réflecteur.

<details><summary>Extrait source</summary>

> Néanmoins, il est aidé par des documents cryptographiques que le Deuxième Bureau (la Section D du renseignement militaire français), dirigé par le futur général Gustave Bertrand, a obtenu et transmis au Biuro Szyfrów polonais. Les documents proviennent d'un espion du service cryptographique allemand, Hans-Thilo Schmidt, et incluent les paramètres Enigma pour les mois de septembre et octobre 1932. Vers les 9-10 décembre 1932, les documents sont donnés à Rejewski. Ils lui permettent de réduire le nombre d'inconnues et de résoudre le câblage des rotors et du réflecteur.

</details>

## Carte 7

Un catalogue de permutations est construit à l'aide du cyclomètre de Rejewski, un appareil à usage spécifique. Le cyclomètre comprend deux ensembles de rotors Enigma et sert à déterminer la longueur et le nombre de cycles des permutations que la machine peut générer. Une fois le catalogue terminé, la permutation peut y être consultée, ce qui donne les réglages du rotor Enigma du jour.

![Cyclometer4.png](https://upload.wikimedia.org/wikipedia/commons/2/2b/Cyclometer4.png)
<sub>Matt Crypto · Public domain · [Commons](https://commons.wikimedia.org/wiki/File:Cyclometer4.png)</sub>

<details><summary>Extrait source</summary>

> Le catalogue est construit à l'aide du cyclomètre de Rejewski, un appareil à usage spécifique permettant de créer un catalogue de permutations. Une fois le catalogue terminé, la permutation peut être consultée dans le catalogue, ce qui donne les réglages du rotor Enigma pour cette journée.
Le cyclomètre comprend deux ensembles de rotors Enigma et est utilisé pour déterminer la longueur et le nombre de cycles des permutations pouvant être générés par la machine Enigma.

</details>

## Carte 8

Le 15 septembre 1938, les Allemands introduisent de nouvelles règles de chiffrement des clés de message, qui rendent obsolètes les techniques antérieures des Polonais. Les cryptanalystes polonais réagissent rapidement. L'une de leurs nouvelles techniques est la bomba de Rejewski : un ensemble de six simulations de machines Enigma à alimentation électrique, qui résout les clés quotidiennes en environ deux heures.

<details><summary>Extrait source</summary>

> Le 15 septembre 1938, les Allemands introduisent de nouvelles règles de chiffrement des clés de message, rendant obsolètes les techniques antérieures des Polonais. Les cryptanalystes polonais réagissent rapidement avec de nouvelles techniques. L'une d'entre elles est la bomba de Rejewski, une bombe cryptologique formée par un ensemble de six simulations de machines Enigma à alimentation électrique, qui résout les clés quotidiennes en environ deux heures.

</details>

## Carte 9

La guerre est imminente et les ressources financières polonaises sont insuffisantes pour suivre l'évolution du cryptage Enigma. L'état-major polonais et le gouvernement polonais décident d'initier leurs alliés occidentaux aux secrets du décryptage de la machine. Les méthodes polonaises sont révélées aux représentants des services de renseignement français et britanniques lors d'une réunion à Pyry, le 25 juillet 1939.

<details><summary>Extrait source</summary>

> Il devient évident que la guerre est imminente et que les ressources financières polonaises sont insuffisantes pour suivre l'évolution du cryptage Enigma. L'état-major polonais et le gouvernement polonais décident d'initier leurs alliés occidentaux aux secrets du décryptage de la machine Enigma. Les méthodes polonaises sont révélées aux représentants des services de renseignement français et britanniques lors d'une réunion à Pyry le 25 juillet 1939.

</details>

## Carte 10

Les renseignements tirés de la résolution de chiffrements allemands de haut niveau, nommée Ultra, proviennent principalement des décryptages d'Enigma. La contribution exacte d'Ultra à la victoire des Alliés est contestée. Selon Harry Hinsley, Ultra a raccourci la guerre d'au moins deux ans et probablement de quatre. Les données d'Ultra sont dues à l'avancée faite sur Enigma en Pologne.

<details><summary>Extrait source</summary>

> Les renseignements tirés de la résolution de chiffrements allemands de haut niveau — nommée Ultra par les Britanniques et les Américains — proviennent principalement des décryptages d'Enigma. Alors que la contribution exacte d'Ultra à la victoire des Alliés est contestée, les auteurs Władysław Kozaczuk et Jerzy Straszak notent « [qu'il] est largement admis qu'Ultra a évité au monde au moins deux années de guerre et a éventuellement empêché Hitler de l'emporter ». L'historien britannique Harry Hinsley, qui travaille à Bletchley Park pendant la guerre, estime également que cela « a raccourci la guerre d'au moins deux ans et probablement de quatre ans ». Les données recueillies par Ultra sont dues à l'avancée faite sur Enigma en Pologne.

</details>

## Carte 11

Peu de temps après le déclenchement de la guerre, les cryptologues polonais sont évacués en France, où ils continuent de déchiffrer les messages Enigma. Après la chute de la France en juin 1940, ils sont de nouveau obligés d'évacuer. Ils reprennent le travail clandestin quelques mois plus tard, dans la France de Vichy.

<details><summary>Extrait source</summary>

> Peu de temps après le déclenchement de la guerre, les cryptologues polonais sont évacués en France où ils continuent de déchiffrer les messages Enigma. Après la chute de la France en juin 1940, ils sont de nouveau obligés d'évacuer. Ils reprennent le travail clandestin quelques mois plus tard dans la France de Vichy.

</details>

## Carte 12

D'abord exfiltrés en Algérie, ils travaillent clandestinement en septembre 1940 dans le sud de la France de Vichy, inoccupée par les Allemands. Rejewski a pour identité de couverture « Pierre Ranaud », un professeur de lycée à Nantes. Une station de radio-renseignement, le PC Cadix, est installée au château des Fouzes, près d'Uzès, et commence ses opérations le 1er octobre.

<details><summary>Extrait source</summary>

> D'abord exfiltrés en Algérie, quelque trois mois plus tard, en septembre 1940, ils reprennent le travail clandestin dans le sud de la France de Vichy, inoccupée par les Allemands. L'identité de couverture de Rejewski est « Pierre Ranaud », un professeur de lycée à Nantes. Une station de radio-renseignement est installée au château des Fouzes, baptisée « PC Cadix », près d'Uzès. Ce centre en zone libre, avatar du PC Bruno, commence ses opérations le 1er octobre.

</details>

## Carte 13

Jerzy Różycki, le plus jeune des trois mathématiciens polonais qui travaillent ensemble depuis 1929, meurt le 9 janvier 1942 dans le naufrage d'un navire de passagers français, alors qu'il rentre au PC Cadix après un séjour en Algérie. À l'été 1942, les travaux au PC Cadix deviennent dangereux et des plans d'évacuation sont élaborés.

<details><summary>Extrait source</summary>

> Le plus jeune des trois mathématiciens polonais qui travaillent ensemble depuis 1929 — Jerzy Różycki — meurt dans le naufrage d'un navire de passagers français le 9 janvier 1942 alors qu'il rentre au PC Cadix après un séjour en Algérie. À l'été 1942, les travaux au PC Cadix deviennent dangereux et des plans d'évacuation sont élaborés.

</details>

## Carte 14

Le 11 novembre 1942, Rejewski et Zygalski sont envoyés à Nice. Soupçonnés de collaboration avec la résistance française, ils fuient de nouveau, se déplaçant ou se cachant constamment, jusqu'à Ax-les-Thermes, près de la frontière espagnole. Le 29 janvier 1943, avec un guide local, ils entament une ascension au-dessus des Pyrénées, en évitant les patrouilles allemandes et celles de Vichy.

<details><summary>Extrait source</summary>

> Le 11 novembre 1942, Rejewski et Zygalski sont envoyés à Nice, dans la zone d'occupation italienne en France. Soupçonnés de collaboration avec la résistance française, ils fuient de nouveau, se déplaçant ou se cachant constamment. Leur périple les conduit à Cannes, Antibes, de nouveau à Nice, puis à Marseille, Toulouse, Narbonne, Perpignan et Ax-les-Thermes, près de la frontière entre l'Espagne et la France. Le 29 janvier 1943, accompagnés d'un guide local, Rejewski et Zygalski partent à destination de l'Espagne et entament une ascension au-dessus des Pyrénées, évitant les patrouilles allemandes et celles de Vichy.

</details>

## Carte 15

Rejewski et Zygalski atteignent le côté espagnol de la frontière, mais la police de sécurité les arrête en quelques heures. Après plus de trois mois dans des prisons espagnoles, ils sont libérés le 4 mai 1943 après l'intervention de la Croix-Rouge polonaise. Le 3 août 1943, ils parviennent par avion à la base aérienne RAF Hendon, au nord de Londres.

<details><summary>Extrait source</summary>

> Après ce vol, Rejewski et Zygalski réussissent à atteindre le côté espagnol de la frontière, mais sont arrêtés en quelques heures par la police de sécurité. Ils sont d'abord envoyés dans une prison à La Seu d'Urgell, puis transférés le 24 mars dans une prison de Lérida. Le 4 mai 1943, après avoir passé plus de trois mois dans des prisons espagnoles, ils sont libérés et envoyés à Madrid après l'intervention de la Croix-Rouge polonaise. Partant de là, le 21 juillet, ils se rendent au Portugal, puis à bord du navire HMS Scottish, à destination de Gibraltar. Par avion, ils parviennent le 3 août 1943 à la base aérienne RAF Hendon au nord de Londres.

</details>

## Carte 16

Rejewski et Zygalski sont de fait écartés de Bletchley Park, le principal centre de décryptage près de Londres. Le décryptage d'Enigma devient un domaine exclusivement britannique et américain : les mathématiciens polonais, qui en avaient jeté les bases, n'y sont plus autorisés à contribuer. À ce moment-là, à Bletchley Park, peu de personnes connaissent même la contribution de la Pologne, en raison du secret absolu.

<details><summary>Extrait source</summary>

> Rejewski et Zygalski sont de fait écartés de Bletchley Park, le principal centre de décryptage près de Londres.
Le décryptage d'Enigma devient un domaine exclusivement britannique et américain ; les mathématiciens polonais, qui en avaient jeté les bases, ne sont plus autorisés à apporter de contributions dans ce domaine. À ce moment-là, à Bletchley Park, peu de personnes connaissent même la contribution de la Pologne à cette cause en raison du secret absolu et au nom du principe de restriction du « besoin d'en connaître ».

</details>

## Carte 17

Après la guerre, Rejewski retrouve sa famille en Pologne et travaille comme comptable. Pendant deux décennies, il garde le silence sur ses travaux cryptologiques, pour éviter d'attirer l'attention du gouvernement du pays, dominé par l'URSS, sur des actions réalisées pour des puissances occidentales. En 1967, il rompt le silence en fournissant ses mémoires à l'Institut d'histoire militaire de Pologne.

<details><summary>Extrait source</summary>

> Après la guerre, Rejewski retrouve sa famille en Pologne et travaille comme comptable. Pendant deux décennies, il garde le silence sur ses travaux cryptologiques pour éviter d'attirer l'attention du gouvernement du pays dominé par l'Union des républiques socialistes soviétiques (URSS) sur des actions réalisées pour des puissances occidentales. Il rompt le silence en 1967 en fournissant à l'Institut d'histoire militaire de Pologne ses mémoires sur ses travaux au Biuro Szyfrów.

</details>

## Carte 18

Le 12 août 1978, Rejewski reçoit la Croix d'officier de l'Ordre Polonia Restituta. Il souffre d'une maladie cardiaque. Il meurt chez lui d'une crise cardiaque le 13 février 1980, à l'âge de 74 ans. Il est enterré avec les honneurs militaires au cimetière militaire de Powązki, à Varsovie.

<details><summary>Extrait source</summary>

> Le 12 août 1978, il reçoit la Croix d'officier de l'Ordre Polonia Restituta.
Rejewski, qui souffre d'une maladie cardiaque, meurt chez lui d'une crise cardiaque le 13 février 1980, à l'âge de 74 ans. Il est enterré avec les honneurs militaires au cimetière militaire de Powązki à Varsovie.

</details>

## Carte 19

Le 21 juillet 2000, le président polonais décerne à titre posthume à Marian Rejewski et à ses deux compatriotes la Grand-croix de l'Ordre Polonia Restituta, la deuxième plus haute décoration civile du pays. Le 1er août 2012, Rejewski reçoit à titre posthume le prix Knowlton de la Military Intelligence Corps Association.

<details><summary>Extrait source</summary>

> Le 21 juillet 2000, le président de la République de Pologne Aleksander Kwaśniewski décerne à titre posthume la deuxième plus haute décoration civile du pays, la Grand-croix de l'Ordre Polonia Restituta, à Marian Rejewski et ses deux compatriotes. En juillet 2005, la fille de Rejewski, Janina Sylwestrzak, reçoit en son nom la War Medal 1939-1945 du chef d'état-major des armées britanniques. Le 1er août 2012, Marian Rejewski reçoit à titre posthume le prix Knowlton de la Military Intelligence Corps Association (MICA).

</details>

## Carte 20

Un monument en bronze à trois faces est inauguré en novembre 2007 devant le château Impérial de Poznan, pour le 75e anniversaire du déchiffrement du premier message Enigma. Chaque face porte le nom de l'un des trois cryptologues polonais : Rejewski, Różycki et Zygalski. Un autre mémorial est inauguré en 2005 à Bydgoszcz, ville de naissance de Rejewski, pour le centenaire de sa naissance.

![Poland_Bydgoszcz_Rejewski_monument.jpg](https://thumb.wikimedia.org/wikipedia/commons/thumb/8/8b/Poland_Bydgoszcz_Rejewski_monument.jpg/1280px-Poland_Bydgoszcz_Rejewski_monument.jpg)
<sub>Wojsyl · CC BY-SA 3.0 · [Commons](https://commons.wikimedia.org/wiki/File:Poland_Bydgoszcz_Rejewski_monument.jpg)</sub>

<details><summary>Extrait source</summary>

> Un monument en bronze à trois faces est inauguré en novembre 2007 devant le château Impérial de Poznan pour souligner le 75e anniversaire du déchiffrement du premier message Enigma. Chaque face porte le nom de l'un des trois cryptologues polonais : Rejewski, Różycki et Zygalski. Un autre mémorial est inauguré en 2005 pour le centenaire de la naissance du mathématicien dans sa ville de naissance, à Bydgoszcz.

</details>
