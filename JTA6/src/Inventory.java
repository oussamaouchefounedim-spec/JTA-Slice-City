
import java.util.ArrayList;

public class Inventory {

    private ArrayList<Item> items = new ArrayList<Item>();

    private int money = 150;
    private int medicine = 0;
    private int cars = 0;

    public int getMoney() {
        return money;
    }

    public void addMoney(int amount) {
        money = money + amount;
    }

    public boolean buy(Item item) {

        if (money < item.getPrice()) {
            return false;
        }

        money = money - item.getPrice();
        items.add(item);

        return true;
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void addMedicine() {
        medicine++;
    }

    public boolean useMedicine(Character player) {

        if (medicine == 0) {
            return false;
        }

        medicine--;
        player.heal(30);

        return true;
    }

    public void addCar() {
        cars++;
    }

    public boolean hasCar() {
        return cars > 0;
    }

    public boolean buyCar() {

        int price = 100;

        if (cars > 0) {
            return false;
        }

        if (money < price) {
            return false;
        }

        money = money - price;
        cars++;

        return true;
    }

    public void show() {

        System.out.println("Argent: $" + money
            + " | Medicaments: " + medicine
            + " | Voitures: " + cars);

        if (items.isEmpty()) {
            System.out.println("Inventaire vide.");
        }

        for (int i = 0; i < items.size(); i++) {
            System.out.println(
                (i + 1) + ". " + items.get(i).getName()
            );
        }
    }

    public Item getItem(int number) {

        if (number < 1 || number > items.size()) {
            return null;
        }

        return items.get(number - 1);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public boolean sellCollectible() {

        for (int i = 0; i < items.size(); i++) {

            if (items.get(i) instanceof Collectible) {

                Collectible object =
                    (Collectible) items.get(i);

                money = money + object.getValue();

                System.out.println(
                    object.getName()
                    + " vendu pour $"
                    + object.getValue()
                );

                items.remove(i);

                return true;
            }
        }

        return false;
    }
}
