
package bzzbomber.model.entitiesNew;

import java.awt.Dimension;
import java.awt.Point;

import bzzbomber.model.Model;
import bzzbomber.model.entities.Entity;
import bzzbomber.model.utilities.Position;
import bzzbomber.view.Tile;
import bzzbomber.view.TileImg;
import bzzbomber.view.TileImpl;

/**
 *
 */
public class Bomb extends EntityImpl {

    private static final int INITIAL_DAMAGE = 1;
    private static final int INITIAL_TIMER = 3;

    private int damage;
    private int timer;
    private boolean exploded;

    public Bomb(Point pos, Dimension dim) {
        super(pos, dim);
        this.exploded = false;
        this.damage = INITIAL_DAMAGE;
        this.timer = INITIAL_TIMER;
    }

    
    /**
     * @return damage
     */
    public int getDamage() {
        return this.damage;
    }

    /**
     * @param damage
     *            damage
     */
    public void setDamage(final int damage) {
        this.damage = damage;
    }

    /**
     * @return timer
     */
    public int getTimer() {
        return this.timer;
    }

    /**
     * @param timer
     *            timer
     */
    public void setTimer(final int timer) {
        this.timer = timer;
    }

    /**
     * @return exploded
     */
    public boolean isExploded() {
        return this.exploded;
    }

    /**
     * @param exploded
     *            exploded
     */
    public void setExploded(final boolean exploded) {
        this.exploded = exploded;
    }

}
