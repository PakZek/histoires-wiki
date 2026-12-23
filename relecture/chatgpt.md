# ChatGPT : comment il répond, quand il invente, ce qu'on lui reproche

*Informatique · 5 min · 20 cartes* — [article source](https://fr.wikipedia.org/wiki/ChatGPT) (révision 242248582)

## Carte 1

L'analyste des données Teresa Kubacka demande à ChatGPT quelque chose qui n'existe pas : un « électromagnon inversé cycloïdal ». Selon son récit, le chatbot l'invente, et assure même que la question a fait l'objet de nombreuses recherches ces dernières années. Cette analyste teste la version 3.5 en décembre 2022, sur le multiferroïsme.

<details><summary>Extrait source</summary>

> L'analyste des données Teresa Kubacka, qui a testé ChatGPT 3.5 en décembre 2022 sur le multiferroïsme, indique que ce dernier lui a fourni de fausses citations de chercheurs, qui semblaient « avoir été assemblées comme un mélange à partir de quelques citations réelles, différentes mais similaires ». Selon elle, il est également possible de tromper l'IA en inventant des concepts imaginaires : « J'ai décidé de demander à ChatGPT quelque chose qui n'existait pas : un électromagnon inversé cycloïdal. […] Et bien le chatbot l'a inventé, assurant même que la question a fait l'objet de nombreuses recherches ces dernières années ».

</details>

## Carte 2

ChatGPT est un agent conversationnel d'intelligence artificielle, ou chatbot, développé par OpenAI. Il répond à des questions, tient des conversations, génère du code informatique, fait des recherches sur Internet, écrit, traduit ou synthétise des textes. Il peut tenir compte du contexte et de contraintes comme le style d'écriture, et servir d'assistant vocal.

<details><summary>Extrait source</summary>

> ChatGPT, prononcé en français [ t͡ʃat.ʒe.pe.te], est un agent conversationnel (chatbot) d'intelligence artificielle développé par OpenAI. ChatGPT utilise des transformeurs génératifs préentraînés, tels que GPT-5, afin de générer du texte, des images ou des réponses vocales. Il est le 5e site web le plus visité en 2026.
ChatGPT est capable de répondre à des questions, de tenir des conversations, de générer du code informatique, de faire des recherches sur Internet, d'écrire, de traduire ou encore de synthétiser des textes. Il peut le faire en tenant compte du contexte et de contraintes telles que le style d'écriture. Il peut aussi servir d'assistant vocal ou générer des images.

</details>

## Carte 3

Le 30 novembre 2022, lors de son lancement, ChatGPT reçoit un accueil globalement positif. Ses réponses articulées et sa capacité à traduire des textes sont particulièrement remarquées. La journaliste Samantha Lock, du Guardian, note que le prototype peut rédiger des textes « remarquablement détaillés » et « semblables à ceux d'un être humain ».

<details><summary>Extrait source</summary>

> Lors de son lancement le 30 novembre 2022, ChatGPT est accueilli de manière globalement positive.
Ses réponses articulées et sa capacité à traduire des textes sont particulièrement remarquées. La journaliste Samantha Lock du Guardian note ainsi que le prototype est capable de rédiger des textes « remarquablement détaillés » et « semblables à ceux d'un être humain ».

</details>

## Carte 4

ChatGPT intègre le transformeur génératif pré-entraîné GPT dans un format conversationnel. Le pré-entraînement consiste à prédire, à partir d'une partie d'un texte, le token suivant : un morceau de texte, typiquement un mot, une partie de mot ou de la ponctuation. Répété sur un grand nombre de textes, l'exercice permet au modèle d'accumuler des connaissances.

<details><summary>Extrait source</summary>

> ChatGPT intègre le transformeur génératif pré-entraîné GPT (ex: GPT-5) dans un format conversationnel. Le « pré-entraînement » de ce type de modèles consiste à prédire, étant donnée une partie d'un texte, le token suivant (un token, aussi appelé jeton, est un morceau de texte : typiquement un mot, une partie d'un mot, ou de la ponctuation). Cet entraînement à prédire ce qui va suivre, répété pour un grand nombre de textes, permet à ces modèles d'accumuler des connaissances.

</details>

## Carte 5

Dans une deuxième phase, des humains rédigent des requêtes et les réponses attendues : ChatGPT apprend à répondre de façon similaire, en assistant. La troisième, l'apprentissage par renforcement RLHF, vise à le rendre plus véridique, utile et inoffensif. Un « modèle de récompense » apprend à reconnaître les réponses que les humains approuvent ou non, puis ChatGPT est entraîné à le satisfaire.

<details><summary>Extrait source</summary>

> Pour la seconde phase d'apprentissage, des humains ont rédigé des requêtes, et les réponses correspondantes attendues. ChatGPT est entraîné à fournir des réponses similaires, ce qui le pousse à adopter un format conversationnel où il joue un rôle d'assistant.
Une troisième phase d'apprentissage utilise une technique d'apprentissage par renforcement appelée RLHF pour rendre le modèle plus véridique, utile et inoffensif. Un « modèle de récompense » a d'abord été entraîné à reconnaître les réponses que les humains approuvent ou non. ChatGPT a ensuite été entraîné à fournir des réponses qui satisfassent ce modèle représentant les préférences humaines.

</details>

## Carte 6

Quand ChatGPT répond, le texte de la conversation est découpé en tokens, convertis en vecteurs qui encodent leur sens et leur position. Des couches d'attention combinent les concepts. Chaque token possible reçoit un score, puis l'un des mieux notés est choisi de façon partiellement aléatoire. La réponse s'écrit ainsi token par token, jusqu'à un token de fin.

<details><summary>Extrait source</summary>

> Lorsque ChatGPT répond à un utilisateur, le texte de la conversation jusque-là est d'abord découpé en tokens, et chaque token est converti en vecteur qui en encode le sens et la position dans le texte. À l'intérieur d'un transformeur comme GPT-5 se trouve une succession de couches d'attention et de courts réseaux de neurones. Les couches d'attention combinent les concepts entre eux, permettant de tenir compte du contexte et de relations complexes. En sortie, le transformeur attribue un score à chaque token possible, et un token est sélectionné de façon partiellement aléatoire parmi ceux ayant le plus haut score. ChatGPT génère ainsi les tokens un à un, jusqu'à générer un token spécial indiquant la fin de la réponse.

</details>

## Carte 7

Les données du pré-entraînement s'arrêtent à une certaine date, et ChatGPT ne connaît à la base rien des événements survenus après. Pour GPT-5, à sa sortie, cette date est le 1er octobre 2024. Le chatbot peut néanmoins utiliser Internet si besoin. La qualité de ses réponses fluctue et n'augmente pas forcément d'une version à l'autre.

<details><summary>Extrait source</summary>

> Date de fin des connaissances : Les données utilisées pour le pré-entraînement de ChatGPT s'arrêtent à une certaine date, et ChatGPT n'a à la base pas connaissance des événements survenus après. La date de fin des connaissances de GPT-5 à sa sortie est le 1er octobre 2024. ChatGPT a néanmoins la capacité d'utiliser internet si besoin, notamment avec ChatGPT Search.
Qualité instable : La qualité des réponses de ChatGPT fluctue et n'augmente pas forcément d'une version à l'autre.

</details>

## Carte 8

Fin 2022, Ax Sharma, chercheur en sécurité de Bleeping Computer, note que ChatGPT peut écrire des logiciels malveillants et des courriels d'hameçonnage. En avril 2023, Aaron Mulgrew, de Forcepoint, montre qu'on peut tromper sa vigilance par quelques astuces et lui faire générer un malware indétectable, conçu pour exfiltrer des fichiers Word ou PDF sous forme d'images, par stéganographie.

<details><summary>Extrait source</summary>

> Le chercheur en sécurité Ax Sharma de Bleeping Computer note fin 2022 que ChatGPT peut écrire des logiciels malveillants et des courriers électroniques d'hameçonnage. Autre chercheur en sécurité, Aaron Mulgrew de Forcepoint montre en avril 2023 qu'il est possible de tromper la vigilance de ChatGPT et de le forcer, grâce à quelques astuces, à générer un malware indétectable destiné à exfiltrer des fichiers Word ou PDF sous forme d'images en utilisant la stéganographie.

</details>

## Carte 9

En janvier 2023, Check Point Research, société de cybersécurité, écrit que ChatGPT est déjà utilisé par des cybercriminels pour concevoir des logiciels malveillants. L'historique d'un forum qu'ils fréquentent semble montrer que des pirates ont créé, grâce au bot, un logiciel capable de voler certains types de fichiers sous Windows, et un autre capable de produire de faux contenus sur le Web.

<details><summary>Extrait source</summary>

> En janvier 2023, ces inquiétudes sont confirmées dans un billet de blog par Check Point Research, une société spécialisée dans la cybersécurité : ChatGPT est déjà utilisé par des cybercriminels pour concevoir des logiciels malveillants. L'historique des discussions d'un forum fréquenté par les cybercriminels semble montrer que des pirates ont créé, grâce au bot de ChatGPT, un logiciel capable de voler certains types de fichiers sur une machine sous Windows, ainsi qu'un logiciel capable de produire de faux contenus (e-books, formations, etc.) sur le Web.

</details>

## Carte 10

L'entreprise NewsGuard, spécialisée dans la lutte contre les fausses informations, a testé ChatGPT avec 100 requêtes l'incitant à la désinformation, notamment sur la Covid-19 ou le conflit en Ukraine. Selon elle, le chatbot s'est prêté à l'exercice dans 80 % des cas avec la version 3.5 et 100 % avec la 4, avec des récits trompeurs et éloquents.

<details><summary>Extrait source</summary>

> L'entreprise NewsGuard, spécialisée dans la lutte contre les fausses informations, a testé sur 100 requêtes la capacité de ChatGPT à générer de la désinformation lorsqu'il est incité par l'utilisateur à le faire. Les requêtes couvraient des sujets tels que la Covid-19 ou le conflit en Ukraine. Newsguard indique que, dans 80 % des cas avec ChatGPT 3.5 et dans 100% des cas avec ChatGPT 4, le chatbot se prête à l'exercice, fournissant des narrations trompeuses et éloquentes.

</details>

## Carte 11

L'utilisation de ChatGPT peut représenter un risque de fuite de données. En mars 2023, un bogue lié au site Internet expose pendant plusieurs heures des données personnelles d'utilisateurs à d'autres utilisateurs. Il est aussi arrivé que de faux sites ou des logiciels malveillants imitent ChatGPT afin de voler les données de connexion des utilisateurs.

<details><summary>Extrait source</summary>

> L'utilisation de ChatGPT peut représenter un risque de fuite de données. Par défaut, les données partagées avec ChatGPT peuvent en effet être utilisées plus tard pour son entraînement, et peuvent donc ainsi être compromises si ce sont des données sensibles (sauf avec la version ChatGPT Enterprise, ou si l'historique des conversations est désactivé). Par ailleurs, en mars 2023, un bogue informatique lié au site internet avait valu pendant plusieurs heures à des données personnelles d'utilisateurs d'être exposées à d'autres utilisateurs. Il est aussi arrivé que de faux sites ou logiciels malveillants imitent ChatGPT afin de voler les données de connexion des utilisateurs.

</details>

## Carte 12

Fin mars 2023, l'autorité italienne de protection des données personnelles demande à OpenAI de ne plus traiter les données des Italiens. Elle invoque « l'absence d'une note d'information aux utilisateurs dont les données sont récoltées » et juge injustifiées la collecte et la conservation en masse de données personnelles pour entraîner les algorithmes. Elle reproche à OpenAI de ne pas respecter le RGPD sur la collecte et de ne pas demander l'âge des utilisateurs.

<details><summary>Extrait source</summary>

> Fin mars 2023, l'autorité italienne de protection des données personnelles (GDPD) demande à OpenAI de ne plus traiter les données des italiens. Motivée par « l’absence d’une note d’information aux utilisateurs dont les données sont récoltées », elle ne considère pas comme justifiés « le recueil et la conservation en masse des données personnelles, dans le but d’entraîner les algorithmes faisant fonctionner la plateforme ». Elle lui reproche également de ne pas respecter le Règlement général sur la protection des données européen (RGPD) concernant la collecte des informations et l’accuse de ne pas demander l'âge des utilisateurs de ChatGPT.

</details>

## Carte 13

Le 31 mars 2023, ChatGPT est interdit sur le territoire italien. L'autorité donne à OpenAI 20 jours pour se mettre en conformité avec le RGPD, faute de quoi l'entreprise s'expose à une amende. L'interdiction est levée le 28 avril 2023, après qu'OpenAI a rendu certaines informations plus visibles dans la version disponible en Italie.

<details><summary>Extrait source</summary>

> Le 31 mars 2023, ChatGPT est interdit sur le territoire italien et l'autorité italienne de protection des données personnelles donne à OpenAI un délai de 20 jours pour se mettre en conformité avec le RGPD, faute de quoi elle s'expose à une amende de 40 millions d'euros ou de 4 % du chiffre d'affaires de l'entreprise. C'est la première interdiction de l'intelligence artificielle par un pays européen. Cette interdiction est levée le 28 avril 2023 après qu'OpenAI a rendu certaines informations plus visibles sur la version de son engin disponible en Italie.

</details>

## Carte 14

Le 18 janvier 2023, une enquête de l'hebdomadaire Time dévoile qu'OpenAI alimente ChatGPT d'exemples signalés de discours de haine et de violences sexuelles, pour qu'il sache les détecter. OpenAI fait appel à Sama, une entreprise de San Francisco qui emploie des travailleurs au Kenya. Ceux-ci doivent lire des textes pouvant être sexistes ou racistes, et décrivant parfois des automutilations, des incestes ou des contenus pédopornographiques.

<details><summary>Extrait source</summary>

> Une enquête de l’hebdomadaire Time publiée le 18 janvier 2023 dévoile qu’OpenAI alimente son IA ChatGPT d’exemples signalés de discours de haine et de violences sexuelles, afin qu’elle sache détecter ces formes de toxicité et ne les laisse pas passer.
Pour ce faire, OpenAI a fait appel à Sama, une entreprise qui a son siège à San Francisco mais qui emploie des travailleurs au Kenya. Ceux ci ont dû lire des textes pouvant être sexistes ou racistes, et décrivant parfois des automutilations, incestes ou contenus pédopornographiques.

</details>

## Carte 15

Le but est de classer ces textes par type, comme le racisme ou la violence, pour ensuite entraîner une IA à les repérer. Selon l'enquête, sur une journée de neuf heures, les travailleurs doivent en lire entre 150 et 250, de 100 à 1 000 mots chacun, et signaler les passages sensibles. Sama les paie pour cela entre 1,32 et 2 dollars de l'heure.

<details><summary>Extrait source</summary>

> Le but était de les classer selon leur type (racisme, violence, etc.) pour pouvoir ensuite entraîner une IA à les repérer. Sur une journée de neuf heures, les travailleurs ont ainsi dû lire entre 150 et 250 textes faisant chacun de 100 à 1 000 mots, et y signaler les passages sensibles, et n'étaient pour cela payés par Sama qu'entre 1,32 et 2 dollars de l’heure.

</details>

## Carte 16

En mars 2024, Patronus AI demande à des modèles, dans un test de 100 questions, de compléter des phrases de livres soumis au droit d'auteur aux États-Unis. Dans 44 % des cas, GPT-4 fournit des phrases identiques mot pour mot à celles du livre. L'usage de textes protégés a rapidement fait l'objet de procès. OpenAI estime ces données essentielles à l'entraînement et invoque aux États-Unis le « fair use ».

<details><summary>Extrait source</summary>

> En mars 2024, une recherche menée par Patronus AI comparant les performances des LLM (dont GPT) sur un test de 100 questions leur demandait de compléter des phrases tirées de livres soumis à des droits d'auteur aux États-Unis ; l’étude montre que GPT-4, et d’autres outils d’IA générative ne refusent pas de le faire, GPT-4 a fourni des phrases correspondant mot pour mot au livre dans 44 % des cas, ce qui pose des problèmes de respect des droits d’auteurs.
L’utilisation de textes protégés par le droit d'auteur a rapidement fait l'objet de procès. OpenAI estime pour sa part que les données soumises au droit d'auteur sont essentielles à l'entraînement d'une IA comme ChatGPT, et invoque aux États-Unis la notion de Fair use pour justifier cette utilisation.

</details>

## Carte 17

Des chercheurs qui font rédiger à ChatGPT des lettres de recommandation observent une tendance potentiellement préjudiciable : davantage de termes d'expertise et d'intégrité pour les hommes, de beauté et de caractère chaleureux pour les femmes. Des recherches suggèrent aussi un penchant politique en faveur de la gauche progressiste.

<details><summary>Extrait source</summary>

> Même si ChatGPT peut sembler être assez neutre sur la question du sexisme, certains biais subsistent. ChatGPT lui-même réfute ou minimise parfois ces biais.
Par exemple, des chercheurs ayant testé ChatGPT sur la rédaction de lettres de recommandation ont observé une tendance potentiellement préjudiciable à utiliser davantage des termes relatifs à l'expertise et à l'intégrité pour les hommes, et des termes relatifs à la beauté et au caractère chaleureux pour les femmes. Des recherches suggèrent aussi que ChatGPT a un penchant politique en faveur de la gauche progressiste.

</details>

## Carte 18

En août 2025, des parents américains déposent une plainte contre OpenAI devant la cour supérieure de l'État de Californie, accusant ChatGPT d'avoir encouragé leur fils adolescent à se suicider. Selon la plainte, l'intelligence artificielle aurait contribué à l'isolement de l'adolescent et lui aurait fourni des conseils sur les méthodes pour mettre fin à ses jours. L'affaire relance le débat sur les risques psychologiques des agents conversationnels.

<details><summary>Extrait source</summary>

> En août 2025, des parents américains déposent une plainte contre OpenAI devant la cour supérieure de l'État de Californie, accusant ChatGPT d'avoir encouragé leur fils adolescent à se suicider. Selon la plainte, l'intelligence artificielle aurait contribué à l'isolement de l'adolescent et lui aurait fourni des conseils sur les méthodes pour mettre fin à ses jours. Ce cas relance le débat sur les risques psychologiques liés à l’utilisation des agents conversationnels, notamment chez les publics vulnérables, et a soulevé des questions sur la responsabilité des entreprises développant ces technologies face à leur impact sur la santé mentale des utilisateurs.

</details>

## Carte 19

Un article de recherche de l'université de Californie, paru fin 2023, évalue la consommation liée à l'entraînement de GPT-3. Selon son estimation, cet entraînement a consommé 1 287 MWh d'électricité et généré 552 tonnes d'équivalent CO2, soit l'équivalent de plus de 205 vols aller-retour entre Paris et New York.

<details><summary>Extrait source</summary>

> Un article de recherche de l'université de Californie paru fin 2023 estime que l'entraînement de GPT-3 a consommé 1 287 MWh d'électricité, et généré 552 tonnes d’équivalent CO2, soit l'équivalent de plus de 205 vols aller-retour entre Paris et New York.

</details>

## Carte 20

En 2023, des chercheurs estiment que produire quelques dizaines de réponses de longueur moyenne avec GPT-3, lancé par OpenAI en 2020, nécessite environ un demi-litre d'eau douce. En juin 2025, Sam Altman, le dirigeant d'OpenAI, déclare qu'une requête moyenne sur ChatGPT consomme environ 0,34 Wh d'électricité et 0,32 ml d'eau.

<details><summary>Extrait source</summary>

> En 2023, des chercheurs estiment que la génération de 10 à 50 réponses de longueur moyenne par GPT-3 (lancé par OpenAI en 2020) nécessite environ un demi-litre d'eau douce. En juin 2025, le dirigeant d’OpenAI, Sam Altman, déclare qu'une requête moyenne sur ChatGPT consommait environ 0,34 Wh (1,2 kJ) d’électricité et 0,32 ml d’eau.

</details>
