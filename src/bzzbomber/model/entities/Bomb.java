
package bzzbomber.model.entities;

import bzzbomber.model.Model;
import bzzbomber.model.entities.Entity;
import bzzbomber.model.utilities.Position;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.Tile;
import bzzbomber.view.gamefield.TileImpl;

/**
 *
 */
public class Bomb extends Entity {

    private static final int DEFAULT_DAMAGE = 1;
    private static final int DEFAULT_TIMER = 3;

    private int damage;
    private int timer;
    private boolean exploded;

    /**
     * @param m
     *            game world
     * @param p
     *            position
     */
    public Bomb(final Model m, final Position<Number> p) {
        super(m, p, Tile.WIDTH, Tile.HEIGHT, new TileImpl(TileImg.BOMB));
        this.damage = Bomb.DEFAULT_DAMAGE;
        this.timer = Bomb.DEFAULT_TIMER;
        this.exploded = false;

        hitBox.x = 8;
        hitBox.y = 8;
        hitBox.width = 0;
        hitBox.height = 0;
    }

    @Override
    public void update() {
    }

    /**
     * @return damage
     */
    public int getDamage() {
        return damage;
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
        return timer;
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
        return exploded;
    }

    /**
     * @param exploded
     *            exploded
     */
    public void setExploded(final boolean exploded) {
        this.exploded = exploded;
    }

}
