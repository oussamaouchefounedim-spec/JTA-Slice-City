package jta6;

public class Vest extends Item{
    private final int protection;

    public Vest(String name,int price,int protection){
        super(name,price);
        this.protection=protection;
    }

    public int getProtection(){return protection;}

    @Override
    public boolean equipTo(Character character) {
        if (character == null) return false;
        character.equipVest(this);
        return true;
    }
}
