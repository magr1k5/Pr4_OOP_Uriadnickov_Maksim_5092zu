package game.app;

import game.core.Character;
import game.core.BossCharacter;
import game.core.GameCoreService;
import javax.crypto.AEADBadTagException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Character hero = new Character("Воин", 100, 10, 1);
        System.out.println("Создан: " + hero.getName() + ", health=" + hero.getHealth() + ", level=" + hero.getLevel());
        System.out.println("Всего создано: " + Character.getCreatedCharacters());
        System.out.println();

        hero.takeDamage(30);
        System.out.println("После урона 30: health=" + hero.getHealth() + ", alive=" + hero.isAlive());

        hero.takeDamage(100);
        System.out.println("После смертельного урона: health=" + hero.getHealth() + ", alive=" + hero.isAlive());
        System.out.println();

        GameCoreService service = new GameCoreService();
        service.revive(hero, 50);
        System.out.println("После revive(50): health=" + hero.getHealth() + ", alive=" + hero.isAlive());
        System.out.println();

        // === Блок 4: Boss и ярость ===
        BossCharacter boss = new BossCharacter("Дракон", 300, 30, 5, 50);
        System.out.println("Босс: " + boss.getName() + ", damage=" + boss.getDamage() + ", level=" + boss.getLevel());

        boss.gainRage(30);      // 50 -> 80
        System.out.println("После gainRage(30): rage ~80");

        boss.unleashRage();     // 80 < 90 — отказ
        boss.gainRage(20);      // 80 -> 100
        boss.unleashRage();     // 100 >= 90 — сработает

        System.out.println("После unleashRage: level=" + boss.getLevel() + ", damage=" + boss.getDamage());
        System.out.println();
        System.out.println("GAME_NAME (public static final): " + Character.GAME_NAME);
        System.out.println("Создано (public static): " + Character.getCreatedCharacters());
        System.out.println();

        // === Блок 6: Проверка инварианта — некорректные данные ===
        try {
            Character broken = new Character("", 100, 10, 1);
            System.out.println("Этого не должно быть");
        } catch (IllegalArgumentException e) {
            System.out.println("Ожидаемая ошибка: " + e.getMessage());
        }
        System.out.println();

        // === Блок 7: Debug через сервис ===
        service.printCoreDebug(hero);

    }

}

