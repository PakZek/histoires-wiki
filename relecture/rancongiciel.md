# Rançongiciels : de PC Cyborg à Reveton, chiffrer ou bloquer pour faire payer

![Goldeneye-ransomware-161212.jpg](https://thumb.wikimedia.org/wikipedia/commons/thumb/d/d9/Goldeneye-ransomware-161212.jpg/1280px-Goldeneye-ransomware-161212.jpg)
<sub>BlueBreezeWiki · CC BY-SA 3.0 · [Commons](https://commons.wikimedia.org/wiki/File:Goldeneye-ransomware-161212.jpg)</sub>

*Informatique · 5 min · 19 cartes* — [article source](https://fr.wikipedia.org/wiki/Ran%C3%A7ongiciel) (révision 239777223)

## Carte 1

Un service gratuit de déchiffrement cesse de fonctionner après avoir été détourné : de nombreux pirates l'imitaient à des fins frauduleuses. Les sociétés FireEye et Fox-IT, spécialisées dans la sécurité informatique, l'avaient mis en ligne pour permettre aux victimes d'un crypto-verrouilleur de déchiffrer leurs fichiers.

<details><summary>Extrait source</summary>

> Les sociétés FireEye et Fox-IT, spécialisées dans la sécurité informatique, ont mis en ligne un service qui permet gratuitement aux victimes d'un crypto-verrouilleur de déchiffrer leurs fichiers. Ce service a cessé de fonctionner à la suite du détournement qui en a été fait. En effet, de nombreux pirates imitaient cet outil à des fins frauduleuses.

</details>

## Carte 2

Un rançongiciel se propage généralement comme un cheval de Troie : il s'insinue dans le système, par exemple par un Web Exploit ou une campagne de courriels malveillants, puis exécute une charge active, comme un exécutable qui chiffre les fichiers de l'utilisateur sur son disque dur. Des versions plus sophistiquées emploient une cryptographie hybride, avec une clé symétrique aléatoire et une clé publique fixe. Seul l'auteur détient la clé privée de déchiffrement.

![Goldeneye-ransomware-161212.jpg](https://thumb.wikimedia.org/wikipedia/commons/thumb/d/d9/Goldeneye-ransomware-161212.jpg/1280px-Goldeneye-ransomware-161212.jpg)
<sub>BlueBreezeWiki · CC BY-SA 3.0 · [Commons](https://commons.wikimedia.org/wiki/File:Goldeneye-ransomware-161212.jpg)</sub>

<details><summary>Extrait source</summary>

> Un rançongiciel se propage généralement de la même manière qu'un cheval de Troie (Trojan horse en anglais) : il s'insinue dans le système par exemple par le biais d'un Web Exploit ou d'une campagne de courriels malveillants. Il exécute ensuite une charge active (payload), par exemple un exécutable qui va chiffrer les fichiers de l'utilisateur sur son disque dur. Des rançongiciels plus sophistiqués utilisent des algorithmes de cryptographie hybride sur les données de la victime, avec une clé symétrique aléatoire et une clé publique fixe. Ainsi, l'auteur du logiciel malveillant est le seul qui connaisse la clé privée qui permette de déchiffrer les documents.

</details>

## Carte 3

Certains rançongiciels n'utilisent pas de chiffrement. Leur charge active est alors une simple application qui restreint toute interaction avec le système, couramment en changeant le shell par défaut (explorer.exe) dans la base de registre Windows. Elle peut même changer le Master Boot Record (MBR), pour empêcher le système d'exploitation de démarrer tant qu'il n'a pas été réparé.

<details><summary>Extrait source</summary>

> Certains rançongiciels n'utilisent pas de chiffrement. Dans ce cas, la payload est une simple application qui va restreindre toute interaction avec le système, couramment en changeant le shell par défaut (explorer.exe) dans la base de registre Windows, ou même changer le Master Boot Record (MBR), pour empêcher le système d'exploitation de démarrer tant qu'il n'a pas été réparé.

</details>

## Carte 4

La charge active, surtout sans chiffrement des fichiers, use de tactiques dites scarewares pour forcer à payer. Elle peut afficher une alerte faussement issue d'une agence gouvernementale : le système a été pris à partie par un pirate, qui aurait mené des actions illégales ou stocké des contenus illégaux. Certains rançongiciels imitent l'apparence de Windows Product Activation et déclarent le logiciel illégal ou à réactiver.

![Ransomware-pic.jpg](https://thumb.wikimedia.org/wikipedia/commons/thumb/1/12/Ransomware-pic.jpg/1280px-Ransomware-pic.jpg)
<sub>screenshot of Motormille2 · Public domain · [Commons](https://commons.wikimedia.org/wiki/File:Ransomware-pic.jpg)</sub>

<details><summary>Extrait source</summary>

> La payload des rançongiciels, plus particulièrement ceux qui n'utilisent pas de technique de chiffrement de fichiers, se sert de tactiques dites scarewares pour forcer l'utilisateur à payer pour le rétablissement de ses données. La charge active peut, par exemple, afficher une alerte à l'utilisateur, faussement issue d'une agence gouvernementale qui avertit l'utilisateur que son système a été pris à partie par un pirate informatique, qui aurait effectué des actions illégales ou bien aurait stocké des contenus illégaux comme des contenus pornographiques ou des logiciels piratés. Certains rançongiciels imitent l'apparence de Windows Product Activation, en indiquant que la version de leur logiciel est illégale ou requiert une ré-activation.

</details>

## Carte 5

En 1989 apparaît PC Cyborg Trojan, codé par Joseph Popp. Sa charge active avertit l'utilisateur qu'une certaine licence d'un certain logiciel aurait expiré, chiffre des fichiers sur le disque dur et demande de payer 189 $ à la société « PC Cyborg Corporation » pour déverrouiller le système.

<details><summary>Extrait source</summary>

> Le premier rançongiciel référencé est apparu en 1989 : PC Cyborg Trojan, codé par Joseph Popp, possédait une payload qui avertissait l'utilisateur qu'une certaine licence d'un certain logiciel aurait expiré, en chiffrant des fichiers sur le disque dur, et en demandant à l'utilisateur de payer 189 $ à la société « PC Cyborg Corporation » pour déverrouiller le système.

</details>

## Carte 6

Les chercheurs découvrent toutefois que PC Cyborg chiffre de façon symétrique : la même clé sert à chiffrer et à déchiffrer, et le logiciel doit la transporter sur lui. La rétro-ingénierie permet ainsi de retrouver l'algorithme et la clé. Popp est déclaré psychologiquement irresponsable de ses actes, mais il promet de donner les profits de ce logiciel à la recherche contre le SIDA.

<details><summary>Extrait source</summary>

> Les chercheurs ont toutefois découvert que le chiffrement était réalisé symétriquement, ce qui signifie que la clé de chiffrement et de déchiffrement est la même. Et pour que le logiciel soit capable de chiffrer le contenu du disque dur, il faut dès lors qu’il transporte la clé sur lui. Un travail de rétro-ingénierie permet ainsi de retrouver et l’algorithme utilisé, et la clé. Popp a été déclaré psychologiquement irresponsable de ses actes, mais il a promis de donner les profits de ce logiciel malveillant à la recherche contre le SIDA.

</details>

## Carte 7

En 1996, Adam L. Young et Moti Yung émettent l'idée d'introduire la cryptographie asymétrique dans ce genre d'attaques. Ils présentent une preuve de concept de virus cryptographique visant les Macintosh SE/30, avec les algorithmes RSA ou TEA. Ils qualifient ces attaques de « cryptovirus d'extorsion » : des attaques non dissimulées, qui relèvent de la cryptovirologie.

<details><summary>Extrait source</summary>

> L'idée d'introduire de la cryptographie asymétrique pour ce genre d'attaques a été émise par Adam L. Young et Moti Yung en 1996, qui a présenté une preuve de concept pour un virus cryptographique conçu contre les systèmes Macintosh SE/30, en utilisant les algorithmes RSA ou TEA. Young et Yung ont qualifié ce type d'attaques de « cryptovirus d'extorsion », une attaque non-dissimulée faisant partie de la plus grande famille de la cryptovirologie, qui inclut des attaques à la fois ouvertes et dissimulées.

</details>

## Carte 8

En juin 2006, des rançongiciels comme GPcode, Archiveus ou Cryzip commencent à utiliser des schémas RSA plus sophistiqués, notamment avec des clés plus grandes. GPcode.AG, détecté ce mois-là, chiffre en RSA à 660 bits. En juin 2008 est découverte la variante GPcode.AK, à 1 024 bits : une taille alors jugée suffisante pour être incassable sans une puissance de calcul considérable, concertée et distribuée.

<details><summary>Extrait source</summary>

> En juin 2006, des rançongiciels comme GPcode, TROJ.RANSOM.A, Archiveus, Krotten, Cryzip ou MayArchive ont commencé à utiliser des schémas de chiffrement RSA plus sophistiqués, notamment en augmentant la taille des clés de chiffrement. GPcode.AG, détecté en juin 2006, utilisait un schéma de chiffrement RSA à 660 bits. En juin 2008, une nouvelle variante de cette souche virale connue sous le nom de GPcode.AK a été découverte. Elle utilisait une clé RSA à 1 024 bits, qui était considérée comme suffisamment grande pour être incassable sans utiliser une puissance de calcul considérable, concertée et distribuée.

</details>

## Carte 9

Le rançongiciel introduit des fichiers texte, html ou image contenant les instructions de paiement. La tentative de paiement passe très souvent par des sites hébergés sur le réseau TOR. En mars 2016 sévit KeRanger, qui vise les systèmes MacOSX. Un faux popup de mise à jour du logiciel Transmission en propose l'installation. Le certificat du développeur est révoqué pour limiter la contagion.

<details><summary>Extrait source</summary>

> Le rançongiciel introduit aussi des fichiers texte, html ou au format image contenant les instructions de paiement. Très souvent, la tentative de paiement se fait à travers des sites web hébergés sur le réseau TOR.
En mars 2016 sévit KeRanger, le premier rançongiciel visant les systèmes MacOSX. Ce dernier était proposé à l'installation à travers un faux popup de mise à jour du logiciel Transmission. Le certificat du développeur a été révoqué pour limiter la contagion.

</details>

## Carte 10

CryptoLocker se diffuse principalement par des courriels infectés, déguisés en factures UPS, FedEx ou de banques américaines. Activé, il chiffre les données personnelles via une clé RSA secrète, stockée sur des serveurs pirates, et demande une rançon, payable en bitcoins ou via GreenDot. Un compte à rebours de 72 ou 100 heures menace de supprimer les données ; à zéro, le montant augmente en réalité fortement.

<details><summary>Extrait source</summary>

> Ce type de rançongiciel se diffuse principalement via des courriels infectés, déguisés en factures UPS, FedEx ou de banques américaines. Une fois activé, il chiffre les données personnelles de l'utilisateur via une clé RSA secrète – stockée sur des serveurs pirates – et demande une rançon (payable en bitcoins ou par des services externes comme GreenDot ou MoneyPack) pour les rendre à nouveau accessibles. Le message d'alerte s'accompagne d'un compte à rebours de 72 ou 100 heures qui menace de supprimer les données si la rançon n'est pas payée. Une fois arrivé à zéro, il augmente en réalité fortement le montant de cette dernière.

</details>

## Carte 11

En août 2010, les autorités russes arrêtent dix pirates reliés à WinLock. Ce rançongiciel affichait des images pornographiques et demandait aux victimes un SMS surtaxé, d'environ 8 euros, contre un code de déverrouillage. De nombreux utilisateurs de Russie et de pays voisins sont touchés ; le butin est estimé à plus de 14 millions d'euros. Contrairement au type GPcode, WinLock n'utilisait pas de chiffrement.

<details><summary>Extrait source</summary>

> En août 2010, les autorités russes ont arrêté dix pirates qui étaient reliés à WinLock, un rançongiciel qui affichait des images à caractère pornographique en demandant aux victimes d'envoyer un SMS surtaxé (d'environ 8 euros de surtaxe) pour recevoir un code permettant de déverrouiller leurs machines. Un grand nombre d'utilisateurs de Russie et de pays voisins a été affecté par ce virus, le montant du butin étant estimé à plus de 14 millions d'euros. Contrairement à ses prédécesseurs du type GPCode, WinLock n'utilisait pas de chiffrement mais seulement un programme plus simple demandant un code d'activation.

</details>

## Carte 12

En 2012 apparaît Reveton, ou « the Police Trojan ». Il se propage par des publicités malicieuses (malvertising) qui visent à charger un Web Exploit. Sa charge active affiche un faux avertissement d'une autorité gouvernementale : la machine servirait à des fins illégales, comme télécharger des logiciels crackés. Pour déverrouiller le système, un pop-up réclame l'achat d'un coupon via un service de pré-paiement comme Ukash ou Paysafecard.

<details><summary>Extrait source</summary>

> En 2012, un nouveau rançongiciel important est apparu : il est connu sous le nom de « Reveton », ou encore « the Police Trojan ». Ce dernier se propageait par des publicités malicieuses (malvertising) qui visent à charger un Web Exploit sur l'ordinateur, sa charge active affiche un faux avertissement d'une autorité gouvernementale, signalant que l'ordinateur infecté serait utilisé à des fins illégales, comme du téléchargement de logiciels crackés. Un pop-up informe l'utilisateur que pour déverrouiller son système, il doit acheter un coupon via un service de pré-paiement comme Ukash ou Paysafecard.

</details>

## Carte 13

Pour faire croire à une surveillance policière, Reveton affiche l'adresse IP de la machine, voire un aperçu de la webcam. Des variantes plus spécifiques à la Grande-Bretagne se réclament de la Metropolitan Police Service, ou de PRS for Music en accusant l'utilisateur de télécharger illégalement des musiques. La Metropolitan Police Service explique qu'elle ne bloque jamais un ordinateur pour enquêter.

<details><summary>Extrait source</summary>

> Pour accroitre l'illusion que l'ordinateur est surveillé par la police, le logiciel affiche aussi l'adresse IP de la machine, voire un aperçu de la webcam pour faire croire à la victime que la police enregistre son visage en temps réel.
D'autres variantes, plus spécifiques à la Grande-Bretagne, se revendiquaient d'émaner de la Metropolitan Police Service, de la SPRD (Société de Perception et de Répartition des Droits) PRS for Music (qui accusait plus spécifiquement l'utilisateur de télécharger illégalement des musiques), ou de la division nationale de police pour la Cybercriminalité (Police National E-Crime Unit). En réponse à cette diffusion du virus, le Metropolitan Police Service a clairement expliqué qu'il ne bloquait jamais un ordinateur pour mener une enquête.

</details>

## Carte 14

En août 2012, une nouvelle variante de Reveton apparaît aux États-Unis et demande 200 dollars par carte MoneyPak. Par la suite, Reveton s'attaque aussi au navigateur avec BrowLock, qui bloque la fermeture de la page par des popups incessantes. L'abandon de la diffusion du Trojan pour Browlock coïncide avec l'arrêt du Web ExploitKit BlackHole. En 2015, la variante Koler vise téléphones et tablettes Android.

<details><summary>Extrait source</summary>

> En août 2012, une nouvelle variante de Reveton est finalement apparue aux États-Unis, demandant une rançon de 200 dollars au FBI avec une carte de type MoneyPak.
Par la suite, Reveton est aussi devenu un rançongiciel s'attaquant au navigateur web « BrowLock » (pour « Browser Locker »), le rançongiciel bloque la fermeture de la page par des popups incessantes. Cette nouvelle variante permet de toucher tous les systèmes d'exploitation. L'abandon de la diffusion de la version Trojan, pour la version Browlock coïncide avec l'arrêt du Web ExploitKit BlackHole. Enfin en 2015, Reveton s'est aussi attaqué aux téléphones et tablettes Android à travers la variante Koler.

</details>

## Carte 15

Winwebsec est une catégorie de logiciels malveillants sous Windows qui produisent des pop-ups et se revendiquent vrais antivirus. Les pop-ups proposent un scan du système, puis affichent de faux résultats, comme « 32 Virus and Trojans Detected on your computer ». Un message demande ensuite de payer pour activer le logiciel, afin d'éliminer les hypothétiques menaces.

<details><summary>Extrait source</summary>

> Winwebsec est une catégorie de logiciels malveillants s'exécutant sur des plateformes Windows et produisant des pop-ups, en se revendiquant être un vrai logiciel antivirus. Leurs pop-ups proposent à l'utilisateur un scan de son système à la recherche de logiciels malveillants, puis affiche de faux résultats tels que « 32 Virus and Trojans Detected on your computer. Click on Fix Now button to clean these threats » (« 32 virus et chevaux de Troie ont été détectés sur votre ordinateur. Cliquez sur « Corriger maintenant » pour éliminer ces menaces »). Ensuite, un message est affiché pour demander à l'utilisateur de payer pour activer le logiciel, afin d'éliminer les hypothétiques menaces.

</details>

## Carte 16

Le chiffrement d'un crypto-verrouilleur vise notamment des extensions (Microsoft Office, Open Document, AutoCAD, images) sur disques durs ou partagés et clés USB, parfois des fichiers synchronisés dans le cloud. Moyens de lutte préconisés : déconnecter les appareils infectés des réseaux partagés, changer ses mots de passe après nettoyage du réseau, sauvegarder régulièrement hors ligne, consulter un expert en sécurité.

<details><summary>Extrait source</summary>

> Le système de chiffrement d'un crypto-verrouilleur vise certaines extensions de fichiers, notamment celles des fichiers Microsoft Office, Open Document, AutoCAD, mais aussi les images. Il s'attaque aux disques durs, aux disques partagés sur les réseaux, aux clés USB, et parfois aux fichiers synchronisés dans le cloud.
Les moyens de lutte préconisés contre un crypto-verrouilleur sont les suivants :

déconnecter les appareils infectés des réseaux partagés, avec ou sans fil ;
changer ses mots de passe après avoir nettoyé le réseau ;
faire des sauvegardes régulières de ses données, et les stocker hors ligne ;
consulter un expert en sécurité informatique pour connaître la marche à suivre.

</details>

## Carte 17

Les victimes d'un crypto-verrouilleur peuvent essayer les sauvegardes instantanées de Windows pour récupérer leurs fichiers, s'il ne les a pas effacées. La plateforme No More Ransom, initiative de la police néerlandaise, d'Europol, de Kaspersky Lab et de McAfee, vise à les aider à retrouver leurs données chiffrées sans verser d'argent aux criminels.

<details><summary>Extrait source</summary>

> Les victimes de ce rançongiciel peuvent essayer de récupérer leurs fichiers avec d'autres solutions comme les sauvegardes instantanées de Windows si ces dernières ne sont pas effacées par le crypto-verrouilleur.
Afin de combattre les entreprises cybercriminelles exploitant des rançongiciels, les agences de police et les sociétés spécialisées en sécurité informatique se sont associées. Ainsi, la plateforme No More Ransom est une initiative de la police néerlandaise, d’Europol et des entreprises de cybersécurité Kaspersky Lab et McAfee, visant à aider les victimes à retrouver leurs données chiffrées sans avoir à verser de l'argent aux criminels.

</details>

## Carte 18

Les États-Unis mettent sur pied l'International Counter Ransomware Initiative pour lutter, par la coopération internationale, contre la propagation des rançongiciels. L'initiative rassemble 40 pays qui décident de ne plus payer de rançon en cas d'attaque. Parmi les mesures figure aussi le partage des informations, notamment sur les adresses des portefeuilles numériques des groupes de hackers.

<details><summary>Extrait source</summary>

> Les États-Unis ont mis sur pieds une International Counter Ransomware Initiative (Initiative internationale contre les rançongiciels) dans l'objectif de lutter contre la propagation des rançongiciels par le biais de la coopération internationale. L'initiative rassemble 40 pays qui décident de ne plus payer de rançon dans le cas d'une attaque par rançongiciel. Parmi les mesures figure aussi le partage des informations, notamment sur les adresses des portefeuilles numériques des groupes de hackers.

</details>

## Carte 19

Côté prévention, il est crucial de ne pas ouvrir de pièces jointes aux extensions inhabituelles ou suspectes, telles que .pif, .com, .bat, .exe, .vbs ou .lnk. Des extensions comme .scr ou .cab sont couramment associées à des campagnes de ransomware visant particuliers, petites entreprises ou municipalités. Mises à jour régulières des logiciels et vigilance accrue face aux pièces jointes sont des mesures essentielles.

<details><summary>Extrait source</summary>

> De plus, il est crucial de ne pas ouvrir de fichiers en pièce jointe ayant des extensions inhabituelles ou suspectes, telles que .pif, .com, .bat, .exe, .vbs, .lnk, etc. Certains types de fichiers, comme les extensions .scr ou .cab, sont couramment associés à des campagnes de ransomware et sont utilisés pour infecter les ordinateurs, qu'il s'agisse de particuliers, de petites entreprises ou de municipalités.
En somme, la mise à jour régulière des programmes et logiciels, ainsi qu'une vigilance accrue lors de l'ouverture de pièces jointes, constituent des mesures essentielles dans la prévention des ransomwares et dans la préservation de la sécurité informatique.

</details>
