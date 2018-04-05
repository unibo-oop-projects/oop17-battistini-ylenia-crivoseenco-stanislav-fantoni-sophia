
package bzzbomber.model.entities;

import java.awt.geom.Point2D;

import bzzbomber.model.Model;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.Tile;
import bzzbomber.view.gamefield.TileImpl;

/**
 *
 */
public class Box extends NonLivingEntity {

    private boolean destroyed;

    /**
     * @param m
     *            game world
     * @param p
     *            position
     */
    public Box(final Model m, final Point2D p) {
        super(m, p, Tile.WIDTH, Tile.HEIGHT, new TileImpl(TileImg.STONE));
        this.destroyed = false;

        hitBox.x = 8;
        hitBox.y = 8;
        hitBox.width = 0;
        hitBox.height = 0;
    }

    @Override
    public void update() {
    }

    /**
     * @return is destroyed
     */
    public boolean isDestroyed() {
        return destroyed;
    }

    /**
     * @param destroyed
     *            destroyed
     */
    public void setDestroyed(final boolean destroyed) {
        this.destroyed = destroyed;
    }

}