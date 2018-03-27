
package bzzbomber.view.hud; //per me questa classe va in model forse

import bzzbomber.model.Timer;

/**
 * @author Sophia Fantoni
 *
 */

public class Hud {

    private static final int NUM_HEART_INIT = 3;
    private static final int NUM_MONSTER = 5;
    private int numHeart;
    private int numMonsterDied;
    private final Timer time;

    public Hud(final int seconds) {
        this.numHeart = Hud.NUM_HEART_INIT;
        this.numMonsterDied = 0;
        this.time = new Timer(seconds);
    }

    public int getHeart() {
        return numHeart;
    }

    public void addHeart() {
        this.numHeart++;
    }

    public void subHeart() {
        this.numHeart--;
    }

    public boolean isLooser() {
        return this.numHeart == 0 || this.time.getSeconds() == 0;
    }

    public void addMonsterDied() {
        this.numMonsterDied++;
    }

    public int getMonsterDied() {
        return this.numMonsterDied;
    }

    public boolean isWinner() {
        return this.numMonsterDied == Hud.NUM_MONSTER;
    }

    public int getNumMonster() {
        return Hud.NUM_MONSTER;
    }

}
