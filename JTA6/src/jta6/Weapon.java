package jta6;

public class Weapon extends Item{
    private final int power;

    public Weapon(String name,int price,int power){
        super(name,price);
        this.power=power;
    }

    public int getPower(){return power;}

    @Override
    public boolean equipTo(Character character) {
        if (character == null) return false;
        character.equipWeapon(this);
        return true;
    }
}
