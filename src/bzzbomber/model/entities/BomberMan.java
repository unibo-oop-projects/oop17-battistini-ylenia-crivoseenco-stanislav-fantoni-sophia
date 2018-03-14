
package bzzbomber.model.entities;

import bzzbomber.model.Model;
import bzzbomber.model.utilities.Position;
import bzzbomber.view.TileImg;
import bzzbomber.view.TileImpl;

/**
 *
 */
public class BomberMan extends LivingCreature {

    public static final int DEFAULT_HP = 100;
    public static final float DEFAULT_SPEED = 3.0f;
    public static final int DEFAULT_BOMBS = 3;

    private int points;
    private int bombs;
    private int killedEnemies;
    private boolean won;

    /**
     * @param m game world
     * @param p position
     */
    public BomberMan(final Model m, final Position<Number> p) {
        super(
                m, 
                p, 
                LivingCreature.DEFAULT_CREATURE_WIDTH, 
                LivingCreature.DEFAULT_CREATURE_HEIGHT, 
                new TileImpl(TileImg.BOMBER),
                BomberMan.DEFAULT_HP,
                BomberMan.DEFAULT_SPEED
        );

        this.points = 0;
        this.bombs = BomberMan.DEFAULT_BOMBS;
        this.killedEnemies = 0;
        this.won = false;

        hitBox.x = 8;
        hitBox.y = 16;
        hitBox.width = 16;
        hitBox.height = 16;

    }

    @Override
    public void update() {
        super.move();
    }

    /**
     * @return points
     */
    public int getPoints() {
        return points;
    }

    /**
     * @param points 
     */
    public void setPoints(final int points) {
        this.points = points;
    }

    /**
     * @return bombs
     */
    public int getBombs() {
        return bombs;
    }

    /**
     * @param bombs 
     */
    public void setBombs(final int bombs) {
        this.bombs = bombs;
    }

    /**
     * @return killed enemies
     */
    public int getKilledEnemies() {
        return killedEnemies;
    }

    /**
     * @param killedEnemies 
     */
    public void setKilledEnemies(final int killedEnemies) {
        this.killedEnemies = killedEnemies;
    }

    /**
     * @return won
     */
    public boolean isWon() {
        return won;
    }

    /**
     * @param won 
     */
    public void setWon(final boolean won) {
        this.won = won;
    }

}
