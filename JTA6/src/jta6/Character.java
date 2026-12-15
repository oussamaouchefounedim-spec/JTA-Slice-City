package jta6;

@SuppressWarnings("java:S106") // La sortie console fait partie de l'interface du jeu.
public class Character {
    private static final int XP_PER_LEVEL = 100;
    private final String name;
    private int life;
    private int attack;
    private int defense;
    private int skill;
    private int experience;
    private int level;
    private Weapon weapon;
    private Vest vest;

    public Character(String name) {
        this.name = name;
        life = 100;
        attack = 10;
        defense = 0;
        skill = 1;
        experience = 0;
        level = 1;
    }

    public String getName() { return name; }
    public int getLife() { return life; }
    public int getAttack() { return attack + skill; }
    public int getDefense() { return defense; }
    public int getSkill() { return skill; }
    public int getExperience() { return experience; }
    public int getLevel() { return level; }
    public int getExperienceToNextLevel() { return level * XP_PER_LEVEL - experience; }
    public boolean isAlive() { return life > 0; }

    public void loseLife(int points) {
        int damage = Math.max(0, points - defense);
        life = Math.max(0, life - damage);
    }

    public void heal(int points) {
        if (points > 0) life = Math.min(100, life + points);
    }

    public int addExperience(int points) {
        if (points <= 0) return 0;
        experience += points;
        int levelsGained = 0;
        while (experience >= level * XP_PER_LEVEL) {
            level++;
            skill++;
            levelsGained++;
        }
        return levelsGained;
    }

    public void equipWeapon(Weapon weapon) {
        if (weapon != null) {
            this.weapon = weapon;
            attack = 10 + weapon.getPower();
        }
    }

    public void equipVest(Vest vest) {
        if (vest != null) {
            this.vest = vest;
            defense = vest.getProtection();
        }
    }

    @SuppressWarnings("java:S106" )
    public void show() {
        System.out.println(name + " | Vie: " + life + "/100 | Attaque: " + getAttack()
                + " | Defense: " + defense + " | Niveau: " + level + " | XP: " + experience
                + " (" + getExperienceToNextLevel() + " XP pour le prochain niveau)");
        System.out.println("Arme: " + (weapon == null ? "Aucune" : weapon.getName()));
        System.out.println("Gilet: " + (vest == null ? "Aucun" : vest.getName()));
    }
}
