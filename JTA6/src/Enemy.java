public class Enemy{
    private String name;
    private int life;
    private int attack;

    public Enemy(String name,int life,int attack){
        this.name=name;
        this.life=life;
        this.attack=attack;
    }

    public String getName(){return name;}
    public int getLife(){return life;}
    public int getAttack(){return attack;}

    public void loseLife(int points){
        life=life-points;
        if(life<0) life=0;
    }
}
