package game.core;

public class Character {
    private String name;
    private int health;
    private int damage;
    protected int level;
    boolean alive;

    public static final String GAME_NAME = "Arena";
    private static int createdCharacters = 0;
    static int coreEvents = 0;
    public Character(String name, int health, int damage, int level) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (health <= 0) {
            throw new IllegalArgumentException("Здоровье должно быть > 0");
        }
        if (damage <= 0) {
            throw new IllegalArgumentException("Урон должен быть > 0");
        }
        if (level <= 0) {
            throw new IllegalArgumentException("Уровень должен быть > 0");
        }
        this.name = name;
        this.health = health;
        this.damage = damage;
        this.level = level;
        this.alive = true;
        createdCharacters++;
    }

    public String getName() {
        return name;
    }
    public int getDamage() {
        return damage;
    }
    public int getHealth() {
        return health;
    }
    public int getLevel() {
        return level;
    }
    public boolean isAlive() {
        return alive;
    }
    public void heal(int amount) {
        if (!alive) {
            System.out.println("Мёртвого нельзя лечить");
            return;
        }
        if (amount <= 0) {
            System.out.println("Значение не может быть 0 или меньше: ");
        }
        else {
            this.health += amount;
        }

    }
    public void takeDamage(int amount) {
        if (!alive) {
            System.out.println("Персонаж уже мертв");
            return;
        }

        if (amount <= 0) {
            System.out.println("Значение не может быть 0 или меньше: ");
            return;
        }
        this.health -= amount;
        if (health <= 0) {
            System.out.println("Смерть: ");
            this.health = 0;
            die();
        }

    }
    public static int getCreatedCharacters() {
        return createdCharacters;
    }
    private void die() {
        this.alive = false;
    }
    private void logPrivate(String msg) {
        System.out.println(msg);
    }
    void  reviveForCore(int hp) {
        if (alive) {
            System.out.println("Персонаж жив");
            return;
        }
        this.health = hp;
        this.alive = true;

    }
    void setDamageForCore(int newDamage) {
        this.damage = newDamage;
    }
    protected void addLevel(int delta) {
        this.level += delta;
    }
    protected void empower(int bonusDamage) {
        this.damage += bonusDamage;
    }

}
