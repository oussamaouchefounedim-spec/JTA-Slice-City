
import java.util.Scanner;
import java.util.Random;

public class Game {

    private Scanner clavier;
    private Random hasard = new Random();
    private Character brandon = new Character("Brandon");
    private Character maria = new Character("Maria");
    private Character active = brandon;
    private Inventory inventory = new Inventory();
    private Shop shop = new Shop();

    public Game(Scanner clavier) {
        this.clavier = clavier;
    }

    public void start() {
        boolean running = true;
        System.out.println("*** JTA 6 : SLICE CITY ***");

        while (running) {
            System.out.println("\n1. Voir les personnages");
            System.out.println("2. Voir l'inventaire");
            System.out.println("3. Entrer dans une boutique");
            System.out.println("4. S'equiper");
            System.out.println("5. Explorer Slice City");
            System.out.println("6. Changer de personnage");
            System.out.println("7. Combat multijoueur");
            System.out.println("0. Quitter");
            System.out.print("Choix: ");

            int choice = readNumber();

            switch (choice) {
                case 1: brandon.show(); maria.show(); break;
                case 2: inventory.show(); break;
                case 3: shop.enter(clavier, inventory); break;
                case 4: equip(); break;
                case 5: explore(); break;
                case 6: switchPlayer(); break;
                case 7: multiplayer(); break;
                case 0: running = false; break;
                default: System.out.println("Choix incorrect.");
            }
        }
        System.out.println("Fin du jeu.");
    }

    private void equip() {
        inventory.show();
        System.out.print("Numero de l'objet: ");
        int number = readNumber();
        Item item = inventory.getItem(number);

        if (item instanceof Weapon) {
            active.equipWeapon((Weapon) item);
            inventory.removeItem(item);
            System.out.println("Arme equipee.");
        }
        else if (item instanceof Vest) {
            active.equipVest((Vest) item);
            inventory.removeItem(item);
            System.out.println("Gilet equipe.");
        }
        else {
            System.out.println("Objet impossible a utiliser.");
        }
    }

    private void explore() {
        if (!inventory.hasCar()) {
            System.out.println("Vous n'avez pas de voiture.");
            return;
        }

        int event = hasard.nextInt(3);

        if (event == 0) {
            System.out.println("Vous trouvez une voiture.");
            inventory.addCar();
        }
        else if (event == 1) {
            System.out.println("Vous trouvez une cache.");
            inventory.addMoney(30);
            inventory.addMedicine();
            Collectible object = new Collectible("Montre ancienne", 20, 40);
            inventory.addItem(object);
            System.out.println("Vous gagnez 30 dollars, un medicament et un objet.");
        }
        else {
            String name = "Gang rival";
            int type = hasard.nextInt(3);
            if (type == 1) name = "Policier";
            if (type == 2) name = "Animal sauvage";
            Enemy enemy = new Enemy(name, 40, 12);
            System.out.println("Un " + name + " vous attaque !");
            fight(enemy);
        }
    }

    private void fight(Enemy enemy) {
        while (enemy.getLife() > 0 && active.getLife() > 0) {
            System.out.println("\nVotre vie: " + active.getLife());
            System.out.println("Vie de l'ennemi: " + enemy.getLife());
            System.out.println("1. Attaquer");
            System.out.println("2. Se soigner");
            System.out.println("3. Changer de personnage");
            System.out.print("Choix: ");

            int choice = readNumber();

            if (choice == 1) {
                enemy.loseLife(active.getAttack());
                System.out.println("Vous attaquez l'ennemi.");
            }
            else if (choice == 2) {
                if (!inventory.useMedicine(active))
                    System.out.println("Pas de medicament.");
            }
            else if (choice == 3) {
                switchPlayer();
                continue;
            }
            else {
                System.out.println("Choix incorrect.");
                continue;
            }

            if (enemy.getLife() > 0) {
                active.loseLife(enemy.getAttack());
                System.out.println("L'ennemi vous attaque.");
            }
        }

        if (enemy.getLife() <= 0) {
            System.out.println("Ennemi vaincu !");
            inventory.addMoney(50);
            active.addSkill();
            System.out.println("Vous gagnez 50 dollars et 1 competence.");

            if (hasard.nextBoolean()) {
                Collectible object = new Collectible("Objet rare", 10, 30);
                inventory.addItem(object);
                System.out.println("Vous trouvez un objet rare.");
            }
        }
        else System.out.println("Vous avez perdu le combat.");
    }

    private void switchPlayer() {
        if (active == brandon) active = maria;
        else active = brandon;
        System.out.println("Personnage actif: " + active.getName());
    }

    private void multiplayer() {
        System.out.println("1. Lancer le serveur");
        System.out.println("2. Rejoindre le serveur");
        System.out.print("Choix: ");
        int choice = readNumber();

        try {
            if (choice == 1) new MultiplayerServer().start();
            else if (choice == 2) {
                System.out.print("Adresse IP du serveur (localhost si meme ordinateur): ");
                String ip = clavier.nextLine();
                new MultiplayerClient(ip, active.getAttack(), active.getDefense()).start();
            }
            else System.out.println("Choix incorrect.");
        }
        catch (Exception e) {
            System.out.println("Connexion impossible: " + e.getMessage());
        }
    }

    private int readNumber() {
        try {
            return Integer.parseInt(clavier.nextLine());
        }
        catch (NumberFormatException e) {
            return -1;
        }
    }
}
