# JTA 6 – Slice City

**Présentation du projet**

Ce projet a été réalisé dans le cadre du TP JTA 6. Le but est de développer un jeu en Java dans lequel le joueur découvre la ville de Slice City, gère ses personnages, achète des équipements et participe à des combats.

## Réalisé par
- Oussama OUCHEFOUNE
- Adam El Ouafi

## Ce qu'il faut pour lancer le jeu

Pour utiliser le programme, il faut avoir installé :
- Java JDK 8 ou une version plus récente.
- Un terminal ou un environnement de développement comme Eclipse.

## Compilation et exécution

Ouvrir un terminal dans le dossier `JTA6`, puis exécuter les commandes suivantes :

```bash
mkdir -p bin
javac -encoding UTF-8 -d bin src/jta6/*.java
java -cp bin jta6.Main
```

Sous Windows, si le dossier `bin` n'existe pas encore, il est possible de le créer avec la commande `mkdir bin`.

## Fonctionnement du jeu

Au début de la partie, le joueur dispose de deux personnages : Brandon et Maria. Chacun possède ses propres points de vie, ses capacités d'attaque et de défense ainsi que son niveau de compétence.

Pendant le jeu, il est possible de :

- Consulter les informations des deux personnages.
- Gérer son argent et les objets dans l'inventaire.
- Acheter des armes, des gilets pare-balles, des médicaments et des voitures.
- Explorer Slice City et découvrir différents événements.
- Rencontrer des ennemis et participer à des combats au tour par tour.
- Utiliser des médicaments pour récupérer des points de vie.
- Changer de personnage pendant un combat.
- Gagner de l'argent et récupérer des objets après une victoire.
- Revendre les objets à collectionner dans la boutique.
- Affronter un autre joueur grâce au mode multijoueur.

## Comment jouer en multijoueur ?

Le jeu propose également un mode PvP qui permet à deux joueurs de s'affronter en utilisant une connexion réseau.

Pour lancer une partie :

1. Le premier joueur lance le jeu et choisit l'option 7, puis 1 pour démarrer le serveur.
2. Le deuxième joueur lance le jeu et choisit l'option 7, puis 2 pour rejoindre la partie.
3. Il saisit l'adresse IP de l'ordinateur qui héberge le serveur.
4. Si les deux joueurs utilisent le même ordinateur, ils peuvent saisir `localhost`.

La communication entre les deux joueurs utilise le protocole TCP sur le port 5000. Le serveur attend les deux connexions et organise le combat en alternant les tours.

## Diagramme UML

Le diagramme de classes UML amélioré est affiché ci-dessous. Le fichier image est inclus dans le dépôt sous `JTA6_UML_clair.png`.

![Diagramme de classes UML amélioré de JTA 6 – Slice City](JTA6_UML_clair.png)

La version PlantUML modifiable est disponible dans `UML.puml`.


## Utilisation de l'intelligence artificielle

Une assistance par intelligence artificielle a été utilisée ponctuellement pour nous aider à relire le code, identifier certains problèmes et améliorer la documentation. Le développement, la compréhension et la vérification du projet restent sous notre responsabilité.
