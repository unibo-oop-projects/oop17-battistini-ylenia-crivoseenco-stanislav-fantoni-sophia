
package bzzbomber.model.entities;

import java.awt.Point;

import bzzbomber.model.Model;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;

/**
 * Model Bomb's entity.
 */
public class Bomb extends EntityImpl {

    private static final int INITIAL_DAMAGE = 1;
    private static final int INITIAL_TIMER = 3;

    private int damage;
    private int timer;
    private boolean exploded;

    /**
     * Constructor of @Bomb .
     * 
     * @param pos
     *            The position of bomb.
     */
    public Bomb(final Point pos, final Model model) {
        super(pos, new TileImpl(TileImg.BOMB), model);
        this.exploded = false;
        this.damage = INITIAL_DAMAGE;
        this.timer = INITIAL_TIMER;
    }

    /**
     * Getter of damage.
     * 
     * @return damage
     */
    public int getDamage() {
        return this.damage;
    }

    /**
     * Setter of damage.
     * 
     * @param damage
     *            the damage
     */
    public void setDamage(final int damage) {
        this.damage = damage;
    }

    /**
     * Getter of timer.
     * 
     * @return timer
     */
    public int getTimer() {
        return this.timer;
    }

    /**
     * Setter of timer.
     * 
     * @param timer
     *            timer
     */
    public void setTimer(final int timer) {
        this.timer = timer;
    }

    /**
     * Getter of exploded.
     * 
     * @return true if is exploded, false otherwise
     */
    public boolean isExploded() {
        return this.exploded;
    }

    /**
     * Setter of explosion.
     * 
     * @param exploded
     *            true if is exploded, false otherwise
     */
    public void setExploded(final boolean exploded) {
        this.exploded = exploded;
    }

}
