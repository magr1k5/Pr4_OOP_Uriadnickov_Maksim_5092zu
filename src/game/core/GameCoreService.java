package game.core;

public class GameCoreService {

    public void applyTick(Character c) {
        Character.coreEvents++;
    }

    public void revive(Character c , int hp) {
        c.reviveForCore(hp);
    }
    public void balance(Character c , int newDamage) {
        c.setDamageForCore(newDamage);
    }
    public void printCoreDebug(Character c) {
        System.out.println(c.getHealth() + c.getName() + c.getLevel());
        System.out.println("Alive: " + c.alive);
    }
}
