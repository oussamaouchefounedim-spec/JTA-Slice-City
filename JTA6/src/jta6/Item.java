package jta6;

public class Item{
    protected final String name;
    protected final int price;

    public Item(String name,int price){
        this.name=name;
        this.price=price;
    }

    public String getName(){return name;}
    public int getPrice(){return price;}

    public boolean equipTo(Character character) { return false; }
}
