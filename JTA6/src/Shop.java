
import java.util.Scanner;

public class Shop {

    public void enter(Scanner clavier, Inventory inventory) {

        boolean shopping = true;

        while (shopping) {

            System.out.println("\n===== BOUTIQUE SLICE CITY =====");
            System.out.println("Argent disponible: $" + inventory.getMoney());

            System.out.println("1. Acheter un medicament - 20$");
            System.out.println("2. Acheter une voiture - 100$");
            System.out.println("3. Vendre un objet");
            System.out.println("4. Acheter un pistolet - 80$");
            System.out.println("0. Quitter la boutique");

            System.out.print("Choix: ");

            int choice;

            try {
                choice = Integer.parseInt(clavier.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Choix incorrect.");
                continue;
            }

            switch (choice) {

                case 1:

                    if (inventory.getMoney() >= 20) {
                        inventory.addMoney(-20);
                        inventory.addMedicine();
                        System.out.println("Medicament achete !");
                    } else {
                        System.out.println("Argent insuffisant.");
                    }

                    break;

                case 2:

                    if (inventory.buyCar()) {
                        System.out.println("Felicitations ! Vous avez achete une voiture.");
                    } else if (inventory.hasCar()) {
                        System.out.println("Vous possedez deja une voiture.");
                    } else {
                        System.out.println("Argent insuffisant.");
                    }

                    break;

                case 3:

                    if (!inventory.sellCollectible()) {
                        System.out.println("Vous n'avez aucun objet a vendre.");
                    }

                    break;

                case 4:

                    Weapon pistol = new Weapon("Pistolet", 25, 80);

                    if (inventory.buy(pistol)) {
                        System.out.println("Pistolet achete !");
                    } else {
                        System.out.println("Argent insuffisant.");
                    }

                    break;

                case 0:

                    shopping = false;
                    System.out.println("Vous quittez la boutique.");

                    break;

                default:

                    System.out.println("Choix incorrect.");
            }
        }
    }
}
