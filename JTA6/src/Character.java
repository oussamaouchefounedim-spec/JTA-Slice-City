public class Character{
    private String name;
    private int life;
    private int attack;
    private int defense;
    private int skill;
    private Weapon weapon;
    private Vest vest;

    public Character(String name){
        this.name=name;
        life=100;
        attack=10;
        defense=0;
        skill=1;
    }

    public String getName(){return name;}
    public int getLife(){return life;}
    public int getAttack(){return attack+skill;}
    public int getDefense(){return defense;}
    public int getSkill(){return skill;}

    public void loseLife(int points){
        int damage=points-defense;
        if(damage<0) damage=0;
        life=life-damage;
        if(life<0) life=0;
    }

    public void heal(int points){
        life=life+points;
        if(life>100) life=100;
    }

    public void addSkill(){skill++;}

    public void equipWeapon(Weapon weapon){
        this.weapon=weapon;
        attack=10+weapon.getPower();
    }

    public void equipVest(Vest vest){
        this.vest=vest;
        defense=vest.getProtection();
    }

    public void show(){
        System.out.println(name+" | Vie: "+life+" | Attaque: "+getAttack()+" | Defense: "+defense+" | Competence: "+skill);
        if(weapon!=null) System.out.println("Arme: "+weapon.getName());
        if(vest!=null) System.out.println("Gilet: "+vest.getName());
    }
}
