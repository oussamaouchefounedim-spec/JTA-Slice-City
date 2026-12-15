package jta6;

import java.util.Scanner;
import java.util.Random;

@SuppressWarnings("java:S106") // La console est l'interface utilisateur du jeu.
public class Game {
    private static final int XP_PER_VICTORY = 50;
    private static final String CHOICE_PROMPT = "Choix: ";
    private static final String INVALID_CHOICE = "Choix incorrect.";
    private final Scanner clavier;
    private final Random hasard = new Random();
    private final Character brandon = new Character("Brandon");
    private final Character maria = new Character("Maria");
    private Character active = brandon;
    private final Inventory inventory = new Inventory();
    private final Shop shop = new Shop();

    public Game(Scanner clavier) { this.clavier = clavier; }

    public void start() {
        boolean running = true;
        System.out.println("*** JTA 6 : SLICE CITY ***");
        System.out.println("Vous commencez avec 150$ et aucun equipement.");
        while (running) {
            System.out.println("\nPersonnage actif : " + active.getName());
            System.out.println("1. Voir les personnages");
            System.out.println("2. Voir l'inventaire");
            System.out.println("3. Entrer dans une boutique");
            System.out.println("4. S'equiper");
            System.out.println("5. Explorer Slice City");
            System.out.println("6. Changer de personnage");
            System.out.println("7. Combat multijoueur");
            System.out.println("0. Quitter");
            System.out.print(CHOICE_PROMPT);

            switch (readNumber()) {
                case 1: brandon.show(); maria.show(); break;
                case 2: inventory.show(); break;
                case 3: shop.enter(clavier, inventory); break;
                case 4: equip(); break;
                case 5: explore(); break;
                case 6: switchPlayer(); break;
                case 7: multiplayer(); break;
                case 0: running = false; break;
                default: System.out.println(INVALID_CHOICE);
            }
        }
        System.out.println("Fin du jeu.");
    }

    private void equip() {
        inventory.show();
        System.out.print("Numero de l'objet a equiper (0 pour annuler): ");
        int number = readNumber();
        if (number == 0) return;
        Item item = inventory.getItem(number);
        if (item != null && item.equipTo(active)) {
            inventory.removeItem(item);
            System.out.println(item.getName() + " equipe par " + active.getName() + ".");
        } else {
            System.out.println("Numero invalide ou objet non equipable.");
        }
    }

    private void explore() {
        if (!inventory.hasCar()) {
            System.out.println("Vous devez acheter ou trouver une voiture avant d'explorer.");
            return;
        }
        switch (hasard.nextInt(3)) {
            case 0 -> {
                System.out.println("Vous trouvez une voiture abandonnee !");
                inventory.addCar();
            }
            case 1 -> {
                System.out.println("Vous trouvez une cache.");
                inventory.addMoney(30);
                inventory.addMedicine();
                inventory.addItem(new Collectible("Montre ancienne", 20, 40));
                System.out.println("Vous gagnez 30$, un medicament et une montre a collectionner.");
            }
            default -> startRandomFight();
        }
    }

    private void fight(Enemy enemy) {
        while (enemy.getLife() > 0 && active.isAlive()) {
            showFightStatus(enemy);
            if (performTurn(enemy) && enemy.getLife() > 0) enemyAttacks(enemy);
        }
        finishFight(enemy);
    }

    private void startRandomFight() {
        String[] enemies = {"Gang rival", "Policier", "Animal sauvage"};
        String name = enemies[hasard.nextInt(enemies.length)];
        System.out.println("Un " + name + " vous attaque !");
        fight(new Enemy(name, 40, 12));
    }

    private void showFightStatus(Enemy enemy) {
        System.out.println("\n" + active.getName() + " : " + active.getLife() + "/100 PV");
        System.out.println(enemy.getName() + " : " + enemy.getLife() + " PV");
        System.out.println("1. Attaquer");
        System.out.println("2. Se soigner");
        System.out.println("3. Changer de personnage");
        System.out.print(CHOICE_PROMPT);
    }

    private boolean performTurn(Enemy enemy) {
        return switch (readNumber()) {
            case 1 -> { enemy.loseLife(active.getAttack());
                System.out.println(active.getName() + " inflige " + active.getAttack() + " degats."); yield true; }
            case 2 -> healActiveCharacter();
            case 3 -> switchCombatCharacter();
            default -> { System.out.println(INVALID_CHOICE); yield false; }
        };
    }

    private boolean healActiveCharacter() {
        if (!inventory.useMedicine(active)) {
            System.out.println("Soin impossible : aucun medicament ou vie deja au maximum.");
            return false;
        }
        System.out.println(active.getName() + " recupere des points de vie.");
        return true;
    }

    private boolean switchCombatCharacter() {
        switchPlayer();
        if (active.isAlive()) return true;
        System.out.println(active.getName() + " ne peut pas combattre : personnage KO.");
        switchPlayer();
        return false;
    }

    private void enemyAttacks(Enemy enemy) {
        active.loseLife(enemy.getAttack());
        System.out.println(enemy.getName() + " attaque " + active.getName() + ".");
    }

    private void finishFight(Enemy enemy) {
        if (enemy.getLife() <= 0) {
            System.out.println("Ennemi vaincu !");
            inventory.addMoney(50);
            int levelsGained = active.addExperience(XP_PER_VICTORY);
            System.out.println("Recompense : 50$ et " + XP_PER_VICTORY + " XP pour "
                    + active.getName() + ".");
            if (levelsGained > 0) {
                System.out.println(active.getName() + " passe au niveau " + active.getLevel()
                        + " ! Son attaque augmente.");
            }
            System.out.println(active.getExperience() + " XP au total, encore "
                    + active.getExperienceToNextLevel() + " XP pour le prochain niveau.");
            grantReward();
        } else {
            System.out.println("Votre personnage est KO. Changez de personnage pour continuer.");
        }
    }

    private void grantReward() {
        switch (hasard.nextInt(4)) {
            case 0 -> { inventory.addItem(new Weapon("Arme recuperee", 35, 18));
                System.out.println("Vous trouvez une arme !"); }
            case 1 -> { inventory.addItem(new Vest("Gilet recupere", 30, 5));
                System.out.println("Vous trouvez un gilet pare-balles !"); }
            case 2 -> { inventory.addCar(); System.out.println("Vous trouvez une voiture !"); }
            default -> { inventory.addItem(new Collectible("Objet rare", 10, 30));
                System.out.println("Vous trouvez un objet rare."); }
        }
    }

    private void switchPlayer() {
        active = (active == brandon) ? maria : brandon;
        System.out.println("Personnage actif: " + active.getName());
    }

    private void multiplayer() {
        System.out.println("1. Lancer le serveur");
        System.out.println("2. Rejoindre le serveur");
        System.out.print(CHOICE_PROMPT);
        int choice = readNumber();
        try {
            switch (choice) {
                case 1 -> new MultiplayerServer().start();
                case 2 -> joinMultiplayerServer();
                default -> System.out.println(INVALID_CHOICE);
            }
        } catch (java.io.IOException e) {
            System.out.println("Connexion impossible: " + e.getMessage());
        }
    }

    private void joinMultiplayerServer() throws java.io.IOException {
        System.out.print("Adresse IP du serveur (localhost si meme ordinateur): ");
        String ip = clavier.nextLine().trim();
        if (ip.isEmpty()) ip = "localhost";
        new MultiplayerClient(ip, active.getAttack(), active.getDefense()).start();
    }

    @SuppressWarnings("java:S7467") // Le projet reste compatible avec Java 21, sans motif anonyme.
    private int readNumber() {
        try { return Integer.parseInt(clavier.nextLine().trim()); }
        catch (NumberFormatException ignored) { return -1; }
    }
}
