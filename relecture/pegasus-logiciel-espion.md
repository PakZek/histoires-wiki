# Pegasus, le logiciel espion de NSO Group qui peut infecter un téléphone sans un clic

*Informatique · 5 min · 19 cartes* — [article source](https://fr.wikipedia.org/wiki/Pegasus_%28logiciel_espion%29) (révision 242210582)

## Carte 1

En mai 2019, un simple appel, même laissé sans réponse, permet au groupe NSO d'infecter un téléphone. WhatsApp, dont Facebook est propriétaire, le reconnaît publiquement : une vulnérabilité de son logiciel rend cette infection possible. WhatsApp invite toute sa base d'usagers à installer une mise à jour.

<details><summary>Extrait source</summary>

> En mai 2019, le Citizen Lab a alerté Facebook, propriétaire de WhatsApp, après avoir découvert une activité suspecte dans le téléphone d'un avocat britannique, Yahya Assiri, impliqué dans des poursuites visant NSO Group. L'entreprise est accusée de fournir à l'Arabie saoudite des outils pour pirater les téléphones d'Omar Abdulaziz (vlogger), un dissident saoudien installé au Canada — dont l'espionnage est susceptible d'avoir concouru à l'assassinat de Jamal Khashoggi —, un citoyen qatari et un groupe de journalistes et de militants mexicains. Dès le 12 mai, WhatsApp reconnait publiquement qu'une vulnérabilité de son logiciel permet au groupe NSO d'infecter un téléphone par un simple appel, même laissé sans réponse, et il invite toute sa base d'usagers à installer une mise à jour.

</details>

## Carte 2

Pegasus est un logiciel espion destiné à attaquer les smartphones sous iOS et Android. L'entreprise israélienne NSO Group le commercialise dès 2013, et les premières traces de ses intrusions ne sont découvertes qu'en 2016. Installé à distance, il peut accéder aux fichiers et aux mots de passe, écouter les appels ou déclencher la caméra.

<details><summary>Extrait source</summary>

> Pegasus est un logiciel espion destiné à attaquer les smartphones sous iOS et Android. Il est conçu et commercialisé dès 2013 par l'entreprise israélienne NSO Group et les premières traces de ses intrusions n'ont été découvertes qu'en 2016.
Installé à distance sur un appareil, il peut contourner tous les systèmes de sécurité et accéder aux fichiers, messages, photos et mots de passe sur les smartphones. Il peut aussi écouter les appels téléphoniques, et déclencher l'enregistrement audio, la caméra ou la géolocalisation.

</details>

## Carte 3

L'utilisation du logiciel est controversée. NSO Group revendique une utilisation légale, pour des enquêtes criminelles comme celle qui a mené à l'arrestation du baron de la drogue El Chapo. Dans la pratique, Pegasus est utilisé par des agences de renseignement étatiques, parfois de dictatures, pour espionner des journalistes, des opposants politiques et des militants des droits de l'homme.

<details><summary>Extrait source</summary>

> L'utilisation du logiciel est controversée et si l'entreprise revendique une utilisation légale de cette technologie (enquêtes criminelles comme celle qui a mené à l'arrestation du baron de la drogue El Chapo), Pegasus est dans la pratique utilisé par des agences de renseignement étatiques, parfois de dictatures, pour espionner des journalistes, des opposants politiques et des militants des droits de l'homme.

</details>

## Carte 4

Le 10 août 2016, Ahmed Mansoor, militant émirati, signale aux chercheurs du Citizen Lab deux SMS suspects sur son iPhone 6. Ils promettent des secrets sur les prisonniers torturés aux Émirats arabes unis. Mansoor se méfie aussitôt : il a été emprisonné pour son activisme et est régulièrement la cible de malwares commerciaux que les analystes ont rattachés au gouvernement émirati.

<details><summary>Extrait source</summary>

> Ahmed Mansoor est un militant émirati, lauréat 2015 du prix Martin Ennals. Le 10 août 2016, il informe les chercheurs du Citizen Lab, Bill Marczak et John Scott-Railton, qu'il vient de recevoir deux SMS suspects sur son iPhone 6. Ces SMS promettent de lui révéler des secrets sur les prisonniers torturés dans les prisons des Émirats arabes unis (EAU). Mansoor devient immédiatement suspicieux : il a été emprisonné pour son activisme et est régulièrement la cible de malwares commerciaux que les analystes ont rattachés au gouvernement des EAU.

</details>

## Carte 5

Selon l'analyse de Citizen Lab et Lookout, l'URL du SMS, un hameçonnage ciblé, mène au téléchargement d'un logiciel malveillant exploitant trois vulnérabilités critiques « zero-day » d'iOS. Il s'installe discrètement, transmet au commanditaire localisation GPS, communications, photos et contacts, et donne accès au micro et à la caméra. Les chercheurs découvrent qu'il s'agit d'un produit référencé par NSO Group, appelé Pegasus dans des documents confidentiels.

<details><summary>Extrait source</summary>

> L'analyse publiée par Citizen Lab et Lookout indique que l'URL du SMS (qui relève de l'hameçonnage ciblé) dirige vers le téléchargement d'un logiciel malveillant qui exploite trois vulnérabilités critiques dites « zero-day » du système d'exploitation iOS, dénommé Trident. Le logiciel s'installe alors discrètement sur l'iPhone sans en informer l'utilisateur et transmet au commanditaire de nombreuses données (localisation GPS, communications, photos, liste des contacts, accès aux micro et caméra, etc.). Les chercheurs découvrent que le virus est un produit référencé par NSO Group, appelé Pegasus dans des documents confidentiels.

</details>

## Carte 6

Dès 2016, sur l'iPhone 6, Pegasus exploite plusieurs vulnérabilités de la bibliothèque WebKit. Ces failles permettent, au chargement d'une page web, d'exécuter du code tiers puis de débrider iOS. Le logiciel chargé localise ensuite les zones mémoire du noyau pour les modifier, mettant hors d'usage les couches de protection applicative. Le piratage se termine par le téléchargement et l'installation de Pegasus.

<details><summary>Extrait source</summary>

> Par exemple, dès 2016, l'iPhone 6 est la cible de Pegasus qui exploitait plusieurs vulnérabilités logées dans la bibliothèque WebKit. Les failles permettent, en chargeant une page web, d'exécuter du code tiers sur l'iPhone puis de réaliser un débridage d'iOS sur un iPhone ; ensuite, le logiciel chargé localise les zones mémoire du noyau de système d'exploitation pour les modifier, mettant hors d'usage les différentes couches de protection applicative. Le piratage se termine par le téléchargement et l'installation de Pegasus.

</details>

## Carte 7

Les vulnérabilités zero-day, difficiles à trouver, font l'objet d'un marché où des hackers vendent leurs trouvailles au plus offrant. Une faille Android peut par exemple coûter jusqu'à 2,5 millions d'euros. Pegasus exploite de nouvelles vulnérabilités à mesure qu'elles sont détectées, avant qu'Apple ne les identifie et les corrige. Plusieurs failles sont détectées a posteriori, de 2016 à 2023.

<details><summary>Extrait source</summary>

> Les vulnérabilités zero-day étant difficiles à trouver — elles font l'objet d'un véritable marché dans lequel des hackers vendent leurs trouvailles au plus offrant —, elles ont un coût élevé, par exemple, jusqu'à 2,5 millions d'euros pour une faille concernant le système d'exploitation Android. En 2016, la découverte de vulnérabilités sur iOS était relativement rare, mais Pegasus exploite de nouvelles vulnérabilités au fur et à mesure qu'elles sont détectées, avant qu'elles ne soient identifiées et corrigées par Apple : plusieurs failles ont ainsi été détectées a posteriori de 2016 à 2023.

</details>

## Carte 8

L'installation sur le smartphone visé peut passer par plusieurs moyens. Avec le spear phishing, l'utilisateur doit cliquer sur un lien envoyé par SMS ou iMessage, qui exploite ensuite des failles logicielles. Autre moyen, la redirection Internet : l'utilisateur est redirigé à son insu vers une autre URL que celle du site web qu'il souhaite visiter.

<details><summary>Extrait source</summary>

> L'installation du logiciel sur le smartphone visé peut se faire par plusieurs moyens :

par spear phishing : elle nécessite que l'utilisateur clique sur un lien envoyé via un SMS ou un iMessage qui exploite ensuite des failles logicielles ;
par redirection Internet : l'utilisateur est redirigé à son insu vers une autre URL que celle du site web qu'il souhaite visiter ;

</details>

## Carte 9

Depuis mai 2018, NSO recourt à des techniques dites « zero click », qui installent Pegasus sans action de l'utilisateur. Elles s'appuient notamment sur les vulnérabilités zero-day de divers logiciels, comme WhatsApp, iMessage ou Apple Music. L'installation peut aussi passer par un émetteur-récepteur sans fil à proximité du terminal, ou se faire manuellement si le smartphone passe entre les mains du commanditaire.

<details><summary>Extrait source</summary>

> par radiocommunication : depuis mai 2018, NSO recourt à des techniques dites « zero click » qui installent Pegasus sans action de l'utilisateur. Ces techniques s'appuient notamment sur les vulnérabilités zero-day de divers logiciels, comme WhatsApp, iMessage ou Apple Music ;
par émetteur-récepteur sans fil à proximité du terminal ;
manuellement : si le smartphone de la cible passe entre les mains du commanditaire.

</details>

## Carte 10

L'architecture du système repose sur trois niveaux : une station de travail, un serveur d'infection et une infrastructure cloud. L'opérateur lance son attaque depuis sa station, ce qui provoque l'envoi du SMS piégé. Le lien de ce SMS pointe vers un serveur web du cloud, qui redirige la victime vers le serveur d'infection. Ce dernier exécute l'attaque.

<details><summary>Extrait source</summary>

> L'architecture technique du système s'appuie sur trois niveaux : une station de travail, un serveur informatique d'infection et une infrastructure cloud. L'opérateur lance son attaque depuis sa station, ce qui provoque l'envoi du SMS piégé. Le lien qu'il incorpore pointe vers l'un des serveurs web de l'infrastructure cloud. Le serveur web redirige la victime ensuite vers le serveur d'infection qui va exécuter l'attaque.

</details>

## Carte 11

Pegasus donne au commanditaire un large accès aux données du téléphone : SMS et messages, y compris chiffrés, carnet d'adresses, historique internet. Il peut activer micro et caméra, capter la localisation GPS et permettre l'enregistrement des appels. Il peut aussi capter les données d'applications comme WhatsApp, Skype, Facebook ou Gmail, enregistrer tous les caractères saisis ou photographier l'écran.

<details><summary>Extrait source</summary>

> Pegasus fournit au commanditaire un large accès aux données du téléphone, incluant les sms et les messages (y compris chiffrés) envoyés et reçus, le carnet d'adresses, il peut activer micro et caméra, capter les données de localisation GPS et permettre l'enregistrement des appels téléphoniques. Il peut accéder aussi aux publications sur les réseaux sociaux, aux photos, aux vidéos, aux enregistrements. Il a accès aux historiques des consultations internet. Il peut aussi retracer l’itinéraire de son utilisateur. Par exemple, Pegasus est capable de capter des données d’applications, comme WhatsApp, Skype, Facebook ou Gmail. Il peut aussi enregistrer tous les caractères saisis sur le téléphone ou photographier l’écran.

</details>

## Carte 12

Pegasus est modulaire. Il utilise un chiffrement pour se protéger de la détection des outils de sécurité traditionnels et dispose d'un mécanisme de surveillance et d'autodestruction. Ses versions les plus récentes sont susceptibles de se loger uniquement dans la mémoire vive, ce qui permet de faire disparaître toute trace à l'extinction du téléphone. Quand des ONG ou des journalistes publient des éléments sur son fonctionnement, NSO Group l'adapte pour qu'il demeure furtif.

<details><summary>Extrait source</summary>

> Le logiciel espion Pegasus est sophistiqué et modulaire, en plus de permettre une personnalisation selon le pays d'utilisation ou les propriétés achetées par l'utilisateur final. Il utilise un chiffrement pour se protéger de la détection des outils de sécurité traditionnels et dispose d'un mécanisme de surveillance et d'autodestruction. Les versions les plus récentes du logiciel sont susceptibles de se loger uniquement dans la mémoire vive du smartphone, et non sa mémoire permanente, ce qui permet d'en faire disparaître toute trace lors de l'extinction du téléphone. Enfin, lorsque des ONG ou journalistes publient des éléments sur le fonctionnement du logiciel, NSO Group l'adapte pour qu'il demeure furtif.

</details>

## Carte 13

Pour vérifier si un téléphone est infecté, il faut une analyse technique par des experts en sécurité informatique. Dans le projet Pegasus, le Security Lab d'Amnesty International détecte des traces d'intrusions sur des téléphones ciblés, avec une méthode validée indépendamment par Citizen Lab. Apple lance plusieurs fois par an des alertes sur les appareils supposés infectés : celle du 10 avril 2024 concerne plusieurs centaines de personnes dans 92 pays.

<details><summary>Extrait source</summary>

> Pour vérifier si un téléphone intelligent est infecté, une analyse technique par des experts en sécurité informatique est nécessaire. Dans le cadre de l'enquête journalistique du projet Pegasus, le Security Lab d’Amnesty International, qui par ailleurs offre pour les initiés un outil de détection, a analysé des téléphones ciblés et y a détecté des traces d’intrusions. La méthode de détection a été validée de manière indépendante par les chercheurs du Citizen Lab de l’université de Toronto. La société suisse DigiDNA annonce une application de détection des traces de Pegasus.
Apple lance plusieurs fois par an des alertes sur les ordiphones supposés infectés, la dernière datée du 10 avril 2024 concerne plusieurs centaines de personnes réparties dans 92 pays.

</details>

## Carte 14

En juillet 2021, le « Projet Pegasus » de Forbidden Stories, avec l'expertise technique d'Amnesty International, montre un usage politique du logiciel par onze États. Sur 50 000 numéros de téléphone présélectionnés par des États, mille cibles potentielles sont identifiées, dont 189 journalistes, 85 militants des droits de l'homme, 65 dirigeants d'entreprises et 600 personnalités politiques ou membres d'instances gouvernementales, dont plusieurs chefs d'État.

<details><summary>Extrait source</summary>

> En juillet 2021, une enquête nommée « Projet Pegasus » du collectif de journalistes Forbidden Stories s'appuyant sur l'expertise technique d'Amnesty International (Security Lab d’Amnesty International), montre que le logiciel est utilisé à des fins politiques par onze États, notamment pour espionner des opposants, des militants, des journalistes et des juges.
Parmi les mille cibles potentielles identifiées, sur 50 000 numéros de téléphone présélectionnés par des États, on dénombre 189 journalistes, 85 militants des droits de l'homme, 65 dirigeants d'entreprises et 600 personnalités politiques ou membres d'instances gouvernementales, dont plusieurs chefs d'État.

</details>

## Carte 15

Au Mexique, le gouvernement d'Enrique Peña Nieto paie sa copie du logiciel 80 millions de dollars. Il suit des journalistes, des opposants politiques et des enquêteurs internationaux, comme le démontre le Citizen Lab de l'université de Toronto. En Arabie saoudite, Pegasus sert contre des activistes, notamment un confident de Jamal Khashoggi en octobre 2018.

<details><summary>Extrait source</summary>

> Au Mexique, le gouvernement d'Enrique Peña Nieto, qui a payé 80 millions de dollars sa copie du logiciel, a suivi le journaliste mexicain Javier Valdez Cárdenas, assassiné en 2017, et au moins huit autres journalistes, des opposants politiques et des enquêteurs internationaux comme le démontre le Citizen Lab de l'université de Toronto.
En Arabie saoudite, il a servi contre des activistes, notamment un confident de Jamal Khashoggi en octobre 2018.

</details>

## Carte 16

En avril 2022, Citizen Lab confirme qu'au moins 63 personnes ont été visées par Pegasus, notamment entre 2017 et 2020, dont des présidents catalans et des députés européens favorables à l'indépendance de la Catalogne. Le 5 mai, Paz Esteban, responsable des services secrets espagnols, admet que des indépendantistes catalans ont été espionnés avec ce logiciel, mais assure que cette surveillance a été menée dans un cadre légal.

<details><summary>Extrait source</summary>

> En avril 2022, Citizen Lab publie un rapport confirmant qu'au moins 63 individus, membres du Parlement européen en faveur de l'indépendance de la Catalogne, présidents catalans, juristes représentant des catalans éminents et membres d'organisations catalanes telles que l'Assemblée nationale catalane et Òmnium Cultural ont été visés par Pegasus, notamment entre 2017 et 2020. Le 5 mai 2022, la responsable des services secrets espagnols (Centro Nacional de Inteligencia (CNI)), Paz Esteban, a admis que des indépendantistes catalans avaient été espionnés via Pegasus, mais assure que cette surveillance a été menée dans un cadre légal.

</details>

## Carte 17

En 2023, une enquête de l'Union européenne établit que Pegasus a été utilisé contre des opposants d'États membres, notamment en Pologne et en Hongrie. Au total, 14 États membres sont alors clients de NSO. En Pologne, la presse et le Citizen Lab démontrent que plusieurs figures de l'opposition ont été ciblées : selon le nouveau gouvernement de Donald Tusk, elles ne sont qu'un exemple d'une « longue liste » de victimes.

<details><summary>Extrait source</summary>

> En 2023, une enquête de l'Union européenne établit que le logiciel a été utilisé contre des membres de l'opposition d'États membres de l'union, notamment en Pologne et en Hongrie. Au total, 14 états membres sont alors clients de NSO. Le précédent gouvernement polonais a reconnu en janvier 2022 avoir acquis le logiciel espion et l'utiliser dans un cadre légal. Depuis, la presse polonaise et les chercheurs en sécurité informatique du Citizen Lab de l’université de Toronto ont pu démontrer que plusieurs figures de l’opposition polonaise avaient été ciblées et ne sont que l'exemple d'une « longue liste » de victimes du logiciel Pegasus, selon le nouveau gouvernement de Donald Tusk.

</details>

## Carte 18

Après les révélations du Projet Pegasus, plusieurs personnes morales, dont Amnesty International, Apple et WhatsApp, filiale de Meta, portent plainte contre NSO Group. Des personnes effectivement espionnées, ou sélectionnées pour un espionnage potentiel, déposent ou annoncent déposer plainte. L'affaire entraîne de multiples enquêtes judiciaires et parlementaires, ainsi que des sanctions internationales.

<details><summary>Extrait source</summary>

> À la suite des révélations du Projet Pegasus, plusieurs personnes morales – dont Amnesty International, Apple et WhatsApp, filiale de Meta, portent plainte contre NSO Group, l'éditeur du logiciel espion Pegasus.

Plusieurs personnes physiques effectivement espionnées ou sélectionnées pour un espionnage potentiel déposent ou annoncent déposer plainte. L’affaire entraîne de multiples enquêtes judiciaires et parlementaires, et des sanctions internationales.

</details>

## Carte 19

En mars 2023, onze pays, dont les États-Unis et la France, publient un engagement commun pour encadrer et limiter la prolifération de logiciels espions commerciaux comme Pegasus. Le 29 août 2024, des experts de Google révèlent des programmes exploitant des failles de sécurité, extrêmement proches de ceux de NSO Group et d'Intellexa, dans des codes utilisés par le renseignement russe pour espionner des citoyens mongols.

<details><summary>Extrait source</summary>

> En mars 2023, onze pays, les États-Unis, la France, l’Australie, le Canada, le Costa Rica, le Danemark, la Nouvelle-Zélande, la Norvège, la Suisse, la Suède, et le Royaume-Uni publient un engagement commun visant à encadrer et limiter la « prolifération » de logiciels espions commerciaux comme Pegasus.
Le 29 août 2024, des experts de la sécurité informatique de Google révèlent la découverte de programmes exploitant des failles de sécurité, extrêmement proches de ceux développés par les entreprises NSO Group et Intellexa (qui commercialise le logiciel espion Predator), dans leurs codes ayant été utilisés par les services de renseignement de la Russie afin d’espionner les citoyens mongols visant en particulier les employés du ministère des affaires étrangères.

</details>
