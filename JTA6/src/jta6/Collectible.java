package jta6;

public class Collectible extends Item{
    private final int value;

    public Collectible(String name,int price,int value){
        super(name,price);
        this.value=value;
    }

    public int getValue(){return value;}
}
