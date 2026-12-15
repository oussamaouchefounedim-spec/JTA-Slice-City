package jta6;

import java.util.Scanner;

@SuppressWarnings("java:S106") // La boutique est une interface console.
public class Shop {
    public void enter(Scanner clavier, Inventory inventory) {
        boolean shopping = true;
        while (shopping) {
            System.out.println("\n===== BOUTIQUE SLICE CITY =====");
            System.out.println("Argent disponible: $" + inventory.getMoney());
            System.out.println("1. Acheter un medicament - 20$");
            System.out.println("2. Acheter une voiture - 100$");
            System.out.println("3. Vendre un objet a collectionner");
            System.out.println("4. Acheter un pistolet - 80$");
            System.out.println("5. Acheter un gilet pare-balles - 60$");
            System.out.println("0. Quitter la boutique");
            System.out.print("Choix: ");

            int choice;
            try { choice = Integer.parseInt(clavier.nextLine().trim()); }
            catch (NumberFormatException ignored) {
                System.out.println("Veuillez saisir un nombre.");
                continue;
            }

            switch (choice) {
                case 1:
                    if (inventory.getMoney() >= 20) {
                        inventory.addMoney(-20);
                        inventory.addMedicine();
                        System.out.println("Medicament achete !");
                    } else System.out.println("Argent insuffisant.");
                    break;
                case 2:
                    if (inventory.buyCar()) System.out.println("Voiture achetee !");
                    else System.out.println(inventory.hasCar() ? "Vous possedez deja une voiture." : "Argent insuffisant.");
                    break;
                case 3:
                    if (!inventory.sellCollectible()) System.out.println("Aucun objet a vendre.");
                    break;
                case 4:
                    if (inventory.buy(new Weapon("Pistolet", 80, 25)))
                        System.out.println("Pistolet ajoute a l'inventaire.");
                    else System.out.println("Argent insuffisant.");
                    break;
                case 5:
                    if (inventory.buy(new Vest("Gilet pare-balles", 60, 8)))
                        System.out.println("Gilet ajoute a l'inventaire.");
                    else System.out.println("Argent insuffisant.");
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
