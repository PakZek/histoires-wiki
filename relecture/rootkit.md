# Rootkit : les techniques qui cachent un accès à un ordinateur

![Iat_hooking.png](https://upload.wikimedia.org/wikipedia/commons/c/c7/Iat_hooking.png)
<sub>Shiningfm · CC BY-SA 4.0 · [Commons](https://commons.wikimedia.org/wiki/File:Iat_hooking.png)</sub>

*Informatique · 5 min · 20 cartes* — [article source](https://fr.wikipedia.org/wiki/Rootkit) (révision 230250319)

## Carte 1

Un rootkit est présent sur quatre millions de CD produits en 2005 : XCP, le composant DRM de Sony, présent sur 52 CD audio, dont certains de Céline Dion. Sony a été confronté à deux reprises à la présence masquée de rootkits : dans ses clés USB biométriques et dans XCP. XCP est parfois instable et possède lui-même des failles exploitables.

<details><summary>Extrait source</summary>

> À deux reprises, Sony a été confronté à la présence masquée de rootkits dans ses produits : dans ses clés usb biométriques et dans son composant de gestion numérique des droits (DRM), nommé « XCP » (pour « Extended Copy Protection »), présent sur 52 CD audio (dont certains de Céline Dion et de Sarah McLachlan). L'entreprise cherchait à réduire le nombre de copies illégales de ses disques en limitant le droit de copie et en traçant la circulation des CD par internet.
Le kit XCP, présent sur quatre millions de CD produits en 2005, est parfois instable et possède lui-même des failles qui peuvent être exploitées, permettant notamment de tricher sous World of Warcraft ou de créer un virus l'utilisant.

</details>

## Carte 2

Un rootkit est un ensemble de techniques mises en œuvre par un ou plusieurs logiciels pour obtenir et pérenniser un accès, généralement non autorisé, à un ordinateur, le plus furtivement possible, à la différence d'autres logiciels malveillants. Le terme peut désigner la technique de dissimulation ou, plus généralement, un ensemble d'objets informatiques qui la mettent en œuvre.

<details><summary>Extrait source</summary>

> Un rootkit ou simplement « kit » (aussi appelé « outil de dissimulation d'activité », « maliciel furtif », « trousse administrateur pirate »), est un ensemble de techniques mises en œuvre par un ou plusieurs logiciels, dont le but est d'obtenir et de pérenniser un accès (généralement non autorisé) à un ordinateur le plus furtivement possible, à la différence d'autres logiciels malveillants. Le terme peut désigner la technique de dissimulation ou plus généralement un ensemble particulier d'objets informatiques mettant en œuvre cette technique.

</details>

## Carte 3

Les premiers rootkits apparaissent en 1994 sur Linux et SunOS, en 1998 sous Windows avec Back Orifice, en 2004 sous Mac OS X avec WeaponX. Les recherches commencent en 1997, quand Phrack publie un cheval de Troie détournant une partie du noyau Linux, le LKM, qui permet d'ajouter des modules au noyau en fonctionnement. Ce cheval de Troie ouvre la porte aux techniques des rootkits actuels.

<details><summary>Extrait source</summary>

> Les premiers rootkits sont apparus en 1994 sur Linux et SunOS ; en 1998, sous Windows, avec le célèbre Back Orifice (voir infra) ; et en 2004 apparaissait le premier rootkit sous Mac OS X, WeaponX.
Les analyses et les recherches sur les rootkits ont commencé à partir de 1997, avec la publication par le webzine Phrack d'un cheval de Troie détournant une partie du noyau Linux (le LKM, qui permet d'ajouter des modules au noyau pendant son fonctionnement) et ouvrant la porte aux techniques des rootkits actuels.

</details>

## Carte 4

La première phase consiste généralement à trouver un hôte vulnérable, par balayage d'adresses IP ou grâce à une base d'IP vulnérables. Le rootkit cherche ensuite à obtenir un accès au système, pas forcément privilégié. Il existe trois manières de contaminer un système, dont l'exploit : profiter d'une vulnérabilité de sécurité, connue ou non, à n'importe quel niveau du système (application, système d'exploitation, BIOS...).

<details><summary>Extrait source</summary>

> La première phase d'action d'un rootkit sert généralement à trouver un hôte vulnérable par balayage d'un ensemble d'adresses IP ou grâce à une base de données d'IP vulnérables.
L'étape suivante consiste à chercher à obtenir un accès au système, sans forcément que celui-ci soit un accès privilégié (ou en mode administrateur). Il existe trois manières de contaminer un système, en suivant les techniques habituelles des programmes malveillants.
Il est possible de mettre en œuvre un exploit, c'est-à-dire profiter d'une vulnérabilité de sécurité connue ou non, à n'importe quel niveau du système (application, système d'exploitation, BIOS, etc.).

</details>

## Carte 5

Une autre voie : les techniques virales, notamment un cheval de Troie. Un virus peut avoir pour objet de répandre des rootkits, ou utiliser leurs techniques pour parfaire sa dissimulation. Enfin, la force brute profite de la faiblesse des mots de passe de certains utilisateurs : il suffit de tester les plus courants.

![Complexit%C3%A9_mot_de_passe.png](https://upload.wikimedia.org/wikipedia/commons/0/04/Complexit%C3%A9_mot_de_passe.png)
<sub>Shiningfm · CC BY-SA 3.0 · [Commons](https://commons.wikimedia.org/wiki/File:Complexit%C3%A9_mot_de_passe.png)</sub>

<details><summary>Extrait source</summary>

> Même s'il n'est pas un virus à proprement parler, un rootkit peut utiliser des techniques virales pour se transmettre, notamment via un cheval de Troie. Un virus peut avoir pour objet de répandre des rootkits sur les machines infectées. A contrario, un virus peut aussi utiliser les techniques utilisées par des rootkits pour parfaire sa dissimulation.
Enfin, l’attaque par force brute permet d'accéder au système, en profitant de la faiblesse des mots de passe mis en œuvre par certains utilisateurs. À ces fins, il suffit de tester les mots de passe les plus courants.

</details>

## Carte 6

Le rootkit dissimule notamment ses propres fichiers, ceux de l'attaquant, les processus qu'il exécute et les connexions qu'il ouvre. Il le fait pour minimiser le risque d'être découvert, profiter le plus longtemps possible de l'accès frauduleux et rendre sa désinstallation difficile. Cette faculté le différencie des virus, qui cherchent principalement à se répandre.

<details><summary>Extrait source</summary>

> Le rootkit cherche à dissimuler son activité pour minimiser le risque qu'on le découvre, afin de profiter le plus longtemps possible de l'accès frauduleux, mais aussi pour rendre sa désinstallation difficile. Il va notamment dissimuler ses propres fichiers, les autres fichiers utilisés par l'attaquant, les processus qu'il exécute et les connexions qu'il va ouvrir. Cette faculté de dissimulation le différencie des virus, qui cherchent principalement à se répandre, bien que ces deux fonctions soient parfois jumelées pour une efficacité supérieure. Plusieurs méthodes de dissimulation peuvent être combinées.

</details>

## Carte 7

Certains exécutables ou bibliothèques sont remplacés, tout en conservant leur horodatage, par des programmes malveillants contrôlables à distance, des chevaux de Troie. Il est aussi possible de détourner par hooking certains appels aux tables de travail utilisées par le système : des programmes d'apparence légitime exécutent alors les fonctions voulues par l'attaquant.

![Iat_hooking.png](https://upload.wikimedia.org/wikipedia/commons/c/c7/Iat_hooking.png)
<sub>Shiningfm · CC BY-SA 4.0 · [Commons](https://commons.wikimedia.org/wiki/File:Iat_hooking.png)</sub>

<details><summary>Extrait source</summary>

> Certains objets exécutables ou certaines bibliothèques sont remplacés par des programmes malveillants contrôlables à distance (chevaux de Troie), tout en conservant leur horodatage. Il est également possible de détourner certains appels aux tables de travail utilisées par le système par hooking, de manière que des programmes d'apparence légitime exécutent les fonctions voulues par l'attaquant.

</details>

## Carte 8

Le rootkit tente de ne pas apparaître dans les fichiers log : il efface certaines entrées ou implémente en lui-même des fonctions système, pour ne pas appeler les fonctions standards du système et éviter l'enregistrement d'événements suspects (« Stealth by Design », « furtif par conception »). Certains rootkits peuvent se charger intégralement en mémoire, sans trace sur les périphériques de stockage.

<details><summary>Extrait source</summary>

> Le rootkit tente de ne pas apparaître dans les fichiers log. Pour cela, il efface certaines entrées des logs ou, de manière beaucoup plus sophistiquée, utilisera des techniques de type « Stealth by Design » (« furtif par conception »), à savoir implémenter à l'intérieur du rootkit des fonctions système afin de ne pas avoir à appeler les fonctions standards du système d'exploitation et ainsi éviter l'enregistrement d'événements système suspects. Il peut ainsi désactiver certains daemons et l'historique des shells.
Enfin, certains rootkits peuvent se charger intégralement en mémoire, ne laissant ainsi aucune trace sur les périphériques de stockage de la machine.

</details>

## Carte 9

Un rootkit doit pouvoir être manipulé à distance. L'attaquant cherche donc souvent à maintenir un shell (interpréteur de commandes) disponible idéalement à tout moment, ou au moins pendant l'installation, en remplaçant des commandes comme ping ou xterm. Généralement, il installe plusieurs de ces portes dérobées, au cas où l'une viendrait à être découverte et supprimée.

<details><summary>Extrait source</summary>

> Un rootkit doit pouvoir être manipulé à distance par un attaquant. Celui-ci cherche donc souvent à maintenir un shell (ou « interpréteur de commandes ») disponible idéalement à n'importe quel moment (ou au moins durant l'installation du rootkit), en remplaçant des commandes comme ping ou xterm. Généralement, l'attaquant installe plusieurs de ces portes dérobées au cas où l'une viendrait à être découverte et supprimée.

</details>

## Carte 10

La charge utile, partie active du rootkit, accomplit les tâches assignées. Elle donne accès aux ressources de la machine infectée, notamment le processeur, pour décrypter des mots de passe, effectuer des calculs distribués malveillants ou envoyer des mails en quantité. La machine peut aussi servir de base à d'autres attaques (DDoS, exploits) ou à l'inspection de l'activité réseau.

<details><summary>Extrait source</summary>

> La charge utile est la partie active du rootkit (et de tout programme malveillant en général), dont le rôle est d'accomplir la (ou les) tâche(s) assignée(s).
Cette charge utile permet d'avoir accès aux ressources de la machine infectée, et notamment le processeur, pour décrypter des mots de passe, pour effectuer des calculs distribués à des fins malveillantes ou pour mettre en œuvre (ou détourner l'usage légitime) des applications comme un serveur de messagerie afin d'envoyer des mails (pourriel ou spam) en quantité. Les ressources réseaux intéressent également les attaquants, la machine pouvant alors servir de base pour d'autres attaques (DDoS, exploits) ou pour inspecter, sniffer l'activité réseau.

</details>

## Carte 11

Au niveau du micrologiciel, les mémoires flash peuvent servir à injecter durablement du code, par exemple en détournant un module de persistance souvent implanté dans le BIOS de certains systèmes. L'outil légitime LoJack emploie cette technique pour suivre un ordinateur portable volé. Son code reste après un formatage du disque dur, voire après un flashage du BIOS si le module de persistance est présent et actif.

<details><summary>Extrait source</summary>

> Il est possible d'installer des rootkits directement au niveau du micrologiciel (ou firmware). De nombreux produits proposent désormais des mémoires flash qui peuvent être utilisées pour injecter durablement du code en détournant par exemple l'usage d'un module de persistance souvent implanté dans le BIOS de certains systèmes.
Un outil légitime utilise cette technique : LoJack, d'Absolute Software, qui permet de suivre un ordinateur à l'insu de l'utilisateur pour retrouver un ordinateur portable en cas de vol. Ce code reste en place après un formatage du disque dur, voire après un flashage du BIOS si le module de persistance est présent et actif. Tout périphérique disposant d'un tel type de mémoire est donc potentiellement vulnérable.

</details>

## Carte 12

Un rootkit de niveau hyperviseur modifie la séquence de démarrage pour être lancé en tant qu'hyperviseur natif. Le système d'exploitation original devient un invité du rootkit, qui peut intercepter tout appel au matériel. Le rootkit devient quasiment impossible à détecter depuis ce système. Des chercheurs de l'université du Michigan et de Microsoft ont démontré la possibilité d'un tel rootkit, baptisé VMBR, et l'ont installé sur Windows XP et Linux.

<details><summary>Extrait source</summary>

> Ce type de rootkit se comporte comme un hyperviseur natif, après s'être installé et avoir modifié la séquence de démarrage, pour être lancé en tant qu'hyperviseur à l'initialisation de la machine infectée. Le système d'exploitation original devient alors un hôte (invité) du rootkit, lequel peut intercepter tout appel au matériel. Il devient quasiment impossible à détecter depuis le système original.
Une étude conjointe de chercheurs de l'université du Michigan et de Microsoft a démontré la possibilité d'un tel type de rootkit, qu'ils ont baptisé « virtual-machine based rootkit » (VMBR). Ils ont pu l'installer sur un système Windows XP et sur un système Linux.

</details>

## Carte 13

Depuis 1997, le type de rootkit noyau le plus courant s'attaque au LKM des noyaux Unix, qui peut modifier certains appels système. Compromis, il peut remplacer « ouvrir le fichier foo » par « ouvrir le fichier foo sauf s'il s'appelle rootkit », rendant invisibles les fichiers du rootkit. Adore est l'un de ces rootkits : il remplace entre autres fork(), open() et write().

<details><summary>Extrait source</summary>

> Le type le plus courant, depuis 1997, de rootkit noyau s'attaque au LKM des noyaux Unix. Le LKM a naturellement la possibilité de modifier certains appels système ; c'est ce qui rend le noyau modulaire. S'il est compromis par un kit, il peut remplacer la commande « ouvrir le fichier foo » – open() – par « ouvrir le fichier foo sauf s'il s'appelle rootkit », rendant les fichiers du rootkit invisibles pour l'utilisateur. Adore est un de ceux-là : il remplace entre autres les appels à fork(), open() et write().

</details>

## Carte 14

Le CERTA analyse une attaque ayant permis d'installer un rootkit, non identifié mais dont les caractéristiques semblent correspondre à « Rk ». Une seule faille est utilisée à l'origine : celle du module d'impression LPRng de certains systèmes Linux. Cette faille permet l'exécution à distance de code arbitraire. L'attaque est menée en moins de deux minutes.

<details><summary>Extrait source</summary>

> Le CERTA (Centre d'Expertise Gouvernemental de Réponse et de Traitement des Attaques informatiques de l'État français) a publié, dans une note d'information, l'analyse d'une attaque ayant permis d'installer un rootkit (non identifié, mais dont les caractéristiques semblent correspondre au rootkit « Rk »), n'utilisant à l'origine qu'une seule faille, laquelle concernait le module d'impression LPRng présents dans certains systèmes Linux (faille répertoriée CERTA-2000-AVI-087). Cette faille, qui aurait pu être corrigée soit par la mise à jour du système, soit par le blocage d'un port spécifique grâce à un pare-feu, permettait l'exécution à distance de code arbitraire.
Cette attaque a été menée en moins de deux minutes.

</details>

## Carte 15

L'attaquant identifie la vulnérabilité, puis envoie une requête spécialement formée sur le port 515. Le code exécuté, « SEClpd », ouvre un port en écoute (tcp/3879). Le pirate s'y connecte, dépose l'archive rk.tgz contenant un rootkit, la décompresse et lance le script d'installation. Ce script ferme certains services, installe des chevaux de Troie, cache des processus, envoie par mail les mots de passe du système et corrige même la faille exploitée.

<details><summary>Extrait source</summary>

> L'attaquant a identifié la vulnérabilité, puis envoyé une requête spécialement formée sur le port 515 (qui était le port exposé de cette vulnérabilité) pour permettre l'exécution d'un code arbitraire à distance. Ce code, nommé « SEClpd », a permis d'ouvrir un port en écoute (tcp/3879) sur lequel le pirate est venu se connecter pour déposer une archive (nommée rk.tgz, qui contenait un rootkit) avant de la décompresser et de lancer le script d'installation.
Ce script a fermé certains services, installé des chevaux de Troie, caché des processus, envoyé un fichier contenant les mots de passe du système par mail, et il est même allé jusqu'à corriger la faille qui a été exploitée, afin qu'un autre pirate ne vienne pas prendre le contrôle de la machine.

</details>

## Carte 16

La recherche d'objets cachés (processus, clés de registre, fichiers) est essentielle. Sous Linux, unhide peut révéler les processus cachés. Sous Windows, RootkitRevealer liste les fichiers via l'API normale, puis compare cette liste à une lecture physique du disque : les différences sont suspectes, sauf les fichiers légitimes connus de Windows, comme les métadonnées NTFS $MFT ou $Secure.

<details><summary>Extrait source</summary>

> La recherche d'objets cachés (tels que des processus informatiques, des clés de registre, des fichiers, etc.) est essentielle. Des outils comme unhide sous Linux peuvent révéler les processus cachés. Sous Windows, des outils comme RootkitRevealer recherchent les fichiers cachés en listant les fichiers via l'API normale de Windows puis en comparant cette liste à une lecture physique du disque ; les différences entre les deux sont alors repérées comme suspectes, à l'exception des fichiers légitimes connus de Windows, tels que les fichiers de métadonnées de NTFS comme $MFT ou $Secure.

</details>

## Carte 17

Le contrôle d'intégrité calcule une empreinte pour chaque fichier sensible. Une modification inattendue de l'empreinte indique une modification du fichier, donc une contamination potentielle. Tout système subit pourtant des modifications légitimes lors des mises à jour : idéalement, l'outil accède à une base de référence des sommes de contrôle selon la version du système, comme rkhunter.

![Controle_d_int%C3%A9grit%C3%A9.png](https://upload.wikimedia.org/wikipedia/commons/6/65/Controle_d_int%C3%A9grit%C3%A9.png)
<sub>Shiningfm · CC BY-SA 4.0 · [Commons](https://commons.wikimedia.org/wiki/File:Controle_d_int%C3%A9grit%C3%A9.png)</sub>

<details><summary>Extrait source</summary>

> Le contrôle de l'intégrité des fichiers consiste à calculer, pour chaque fichier sensible (bibliothèque, commande système, etc.), une empreinte. Toute modification inattendue de cette empreinte indique une modification du fichier, et donc une contamination potentielle. Cependant, tout système subit des modifications légitimes lors des mises à jour ; idéalement, l'outil de contrôle a la possibilité d'accéder à une base de référence de ces sommes de contrôles, selon la version du système utilisée (rkhunter par exemple).

</details>

## Carte 18

L'analyse des flux réseau permet de détecter une surcharge anormale. Il convient aussi de surveiller l'utilisation de ports inhabituels ; on peut comparer ce que le système connaît des ports avec ce qui est effectivement ouvert, par exemple avec unhide-tcp. Mais la stéganographie ou les canaux cachés rendent la détection directe impossible et exigent une analyse statistique qui n'est pas forcément déterminante.

<details><summary>Extrait source</summary>

> De la même manière, l’analyse des flux réseau permet de détecter une surcharge anormale. Mais il convient également de surveiller une utilisation de ports logiciels inhabituels grâce aux traces issues d'un pare-feu ou grâce à un outil spécialisé. Il est également possible de faire une recherche des ports ouverts et cachés, en comparant ce que connaît le système avec ce qui est effectivement ouvert, grâce à des outils d'investigation comme unhide-tcp. Toute différence peut être considérée comme anormale. Il existe cependant des moyens de dissimulation réseau, comme de la stéganographie ou l'utilisation de canaux cachés, qui rend la détection directe impossible, et nécessite une analyse statistique qui n'est pas forcément déterminante.

</details>

## Carte 19

Démarrer depuis une image saine et réputée valide, sur un support fixe (LiveCD, clé USB) ou par réseau, permet de s'assurer que les éléments logiciels principaux ne sont pas compromis : une version valide est chargée à chaque redémarrage. Un système corrompu serait ainsi remis en état, sauf si le rootkit a infecté un niveau plus bas, comme le BIOS.

<details><summary>Extrait source</summary>

> Le démarrage du système à partir d'une image saine, contrôlée et réputée valide du système d'exploitation, via un support fixe (comme un LiveCD, une clé USB) ou par réseau, permet de s'assurer que les éléments logiciels principaux du système ne sont pas compromis, puisqu'à chaque redémarrage de la machine concernée, une version valide de ces objets est chargée. Un système corrompu serait donc remis en état au redémarrage (sauf dans le cas de rootkit ayant infecté un plus bas niveau, comme le BIOS).

</details>

## Carte 20

Les affaires de rootkits font un tort important à Sony, qui finit par abandonner ces logiciels. Dans plusieurs pays, Sony est poursuivi en justice, obligé de reprendre les CD contenant un rootkit et de dédommager les clients. En 2007, aux États-Unis, il est condamné à rembourser jusqu'à 150 $ par acheteur, pour un total de 5,75 millions de dollars.

<details><summary>Extrait source</summary>

> Ces affaires ont fait un tort important à Sony, qui a fini par abandonner ces logiciels, aussi bien pour sa respectabilité que financièrement. Dans plusieurs pays, Sony a été poursuivi en justice et obligé de reprendre les CD contenant un rootkit et de dédommager les clients. En 2007, aux États-Unis, Sony est condamné à rembourser jusqu'à 150 $ par acheteur pour un total de 5,75 millions de dollars.

</details>
