# JTA 6 -- SLICE CITY

## Présentation

SLICE CITY est un jeu vidéo en Java jouable dans la console. Le joueur
peut gérer ses personnages, utiliser un inventaire, acheter des
équipements et explorer la ville. Le projet comprend également un mode
de combat multijoueur.

## Fonctionnalités

-   Afficher et changer de personnage.
-   Consulter et gérer l'inventaire.
-   Acheter des objets dans la boutique.
-   Acheter et utiliser une voiture pour explorer.
-   Trouver des objets et de l'argent pendant l'exploration.
-   Combattre des ennemis.
-   Équiper des armes et des gilets de protection.
-   Jouer en mode multijoueur avec un serveur et un client.

## Technologies utilisées

-   Java
-   Eclipse IDE
-   Programmation orientée objet
-   Communication réseau avec sockets Java pour le mode multijoueur

## Organisation du projet

Les fichiers source se trouvent dans le dossier `src`.

  -----------------------------------------------------------------------
  Classe                              Rôle
  ----------------------------------- -----------------------------------
  `Main`                              Point d'entrée du programme.

  `Game`                              Gère le déroulement du jeu, les
                                      menus, l'exploration et les
                                      combats.

  `Character`                         Représente un personnage du jeu.

  `Inventory`                         Gère l'argent, les objets, les
                                      médicaments et les voitures.

  `Shop`                              Gère les achats et la vente
                                      d'objets.

  `Item`                              Classe de base des objets.

  `Weapon`                            Représente une arme.

  `Vest`                              Représente un gilet de protection.

  `Collectible`                       Représente un objet pouvant être
                                      récupéré et vendu.

  `Enemy`                             Représente un ennemi.

  `MultiplayerServer`                 Gère le serveur du mode
                                      multijoueur.

  `MultiplayerClient`                 Permet à un joueur de se connecter
                                      au serveur.
  -----------------------------------------------------------------------

## Lancer le jeu dans Eclipse

1.  Ouvrir Eclipse.
2.  Sélectionner **File → Import**.
3.  Choisir **General → Existing Projects into Workspace**.
4.  Sélectionner le dossier du projet.
5.  Cliquer sur **Finish**.
6.  Ouvrir `src/Main.java`.
7.  Faire un clic droit sur le fichier, puis choisir **Run As → Java
    Application**.

## Mode multijoueur

Pour jouer en multijoueur, lancer le serveur depuis le menu du jeu, puis
démarrer un deuxième client et le connecter à l'adresse du serveur. Les
deux joueurs peuvent ensuite participer au combat à tour de rôle.

## Auteur

Projet réalisé dans le cadre du TP de Java.

## Diagramme de classes

![Diagramme UML Java](docs/UML%20JAVA.png)

## Note sur l’utilisation de l’IA

J’ai utilisé une IA pour m’aider à créer la classe multijoueur.
