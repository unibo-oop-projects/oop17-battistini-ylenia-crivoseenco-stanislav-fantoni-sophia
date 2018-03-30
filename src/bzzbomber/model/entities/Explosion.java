
package bzzbomber.model.entities;

import bzzbomber.model.Model;
import bzzbomber.model.utilities.Position;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.Tile;
import bzzbomber.view.gamefield.TileImpl;

/**
 *
 */
public class Explosion extends Entity {

    private static final int DEFAULT_TIMER = 2;

    private int timer;
    private boolean dissolved;

    /**
     * @param m
     *            game world
     * @param p
     *            position
     */
    public Explosion(final Model m, final Position<Number> p) {
        super(m, p, Tile.WIDTH, Tile.HEIGHT, new TileImpl(TileImg.BOMB));

        this.timer = Explosion.DEFAULT_TIMER;
        this.dissolved = false;

        hitBox.x = 0;
        hitBox.y = 0;
        hitBox.width = Tile.WIDTH;
        hitBox.height = Tile.HEIGHT;
    }

    @Override
    public void update() {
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
     * @return dissolved
     */
    public boolean isDissolved() {
        return dissolved;
    }

    /**
     * @param dissolved
     *            dissolved
     */
    public void setDissolved(final boolean dissolved) {
        this.dissolved = dissolved;
    }

}
