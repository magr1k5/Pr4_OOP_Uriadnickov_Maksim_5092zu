package game.core;

public class BossCharacter extends Character {

    private int rage;

    public BossCharacter(String name, int health, int damage, int level, int rage) {
        super(name, health, damage, level);
        if (rage < 0 || rage > 100) {
            throw new IllegalArgumentException("Ярость должна быть в диапазоне 0..100, получено: " + rage);
        }
        this.rage = rage;
    }

    public void gainRage(int amount) {
        if (amount < 0)
        {
            System.out.println("Рейдж не может быть меньше 0");
            return;
        }
        this.rage += amount;
        if (this.rage > 100) {
            this.rage = 100;
        }

    }
    public void unleashRage() {
        if (rage >= 90) {
            empower(100);
            addLevel(1);
            this.rage = 0;
        } else {
            System.out.println("Недостаточно ярости: " + rage + " (нужно 90)");
        }
    }

}
