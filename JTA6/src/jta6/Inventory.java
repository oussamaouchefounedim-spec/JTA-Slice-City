package jta6;

import java.util.ArrayList;

@SuppressWarnings("java:S106") // Les messages d'inventaire sont affichés dans la console.
public class Inventory {
    private final ArrayList<Item> items = new ArrayList<Item>();
    private int money = 150;
    private int medicine = 0;
    private int cars = 0;

    public int getMoney() { return money; }
    public int getMedicine() { return medicine; }
    public int getCars() { return cars; }

    public void addMoney(int amount) {
        money = Math.max(0, money + amount);
    }

    public boolean buy(Item item) {
        if (item == null || item.getPrice() < 0 || money < item.getPrice()) return false;
        money -= item.getPrice();
        items.add(item);
        return true;
    }

    public void addItem(Item item) {
        if (item != null) items.add(item);
    }

    public void addMedicine() { medicine++; }

    public boolean useMedicine(Character player) {
        if (medicine <= 0 || player == null || !player.isAlive() || player.getLife() == 100)
            return false;
        medicine--;
        player.heal(30);
        return true;
    }

    public void addCar() { cars++; }
    public boolean hasCar() { return cars > 0; }

    public boolean buyCar() {
        final int price = 100;
        if (cars > 0 || money < price) return false;
        money -= price;
        cars++;
        return true;
    }

    @SuppressWarnings("java:S106") // L'inventaire s'affiche dans l'interface console du jeu.
    public void show() {
        System.out.println("Argent: $" + money + " | Medicaments: " + medicine + " | Voitures: " + cars);
        if (items.isEmpty()) System.out.println("Inventaire vide.");
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            System.out.println((i + 1) + ". " + item.getName() + " (" + item.getPrice() + "$)");
        }
    }

    public Item getItem(int number) {
        if (number < 1 || number > items.size()) return null;
        return items.get(number - 1);
    }

    public void removeItem(Item item) { items.remove(item); }

    @SuppressWarnings("java:S106") // Le retour de vente est affiché au joueur dans la console.
    public boolean sellCollectible() {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i) instanceof Collectible) {
                Collectible object = (Collectible) items.remove(i);
                money += object.getValue();
                System.out.println(object.getName() + " vendu pour $" + object.getValue());
                return true;
            }
        }
        return false;
    }
}
