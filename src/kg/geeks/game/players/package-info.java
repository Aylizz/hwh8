package kg.geeks.game.players;

import kg.geeks.game.logic.RPG_Game;
import kg.geeks.game.general.Boss;
import java.util.Random;

public class Ludoman extends Hero {

    public Ludoman(int health, int damage, String name) {
        super(health, damage, name, SuperAbility.GAMBLE);
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        Random random = new Random();
        int dice1 = random.nextInt(6) + 1; // от 1 до 6
        int dice2 = random.nextInt(6) + 1;

        if (dice1 == dice2) {
            int damageToBoss = dice1 * dice2;
            boss.setHealth(boss.getHealth() - damageToBoss);
            System.out.println(this.getName() + " rolled " + dice1 + " and " + dice2 +
                    " -> Boss loses " + damageToBoss + " health!");
        } else {
            int damageToAlly = dice1 + dice2;
            Hero randomAlly = getRandomTeammate(heroes, this);
            if (randomAlly != null) {
                randomAlly.setHealth(randomAlly.getHealth() - damageToAlly);
                System.out.println(this.getName() + " rolled " + dice1 + " and " + dice2 +
                        " -> " + randomAlly.getName() + " loses " + damageToAlly + " health!");
            }
        }
    }

    private Hero getRandomTeammate(Hero[] heroes, Hero self) {
        Random rand = new Random();
        Hero teammate;
        int attempts = 0;
        do {
            teammate = heroes[rand.nextInt(heroes.length)];
            attempts++;
        } while (teammate == self && attempts < 10); // избегаем выбора самого себя
        return teammate != self ? teammate : null;
    }
}

