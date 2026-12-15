package jta6;

public class Enemy {
    private final String name;
    private int life;
    private final int attack;

    public Enemy(String name, int life, int attack) {
        this.name = name;
        this.life = Math.max(0, life);
        this.attack = Math.max(0, attack);
    }

    public String getName() { return name; }
    public int getLife() { return life; }
    public int getAttack() { return attack; }

    public void loseLife(int points) {
        life = Math.max(0, life - Math.max(0, points));
    }
}
