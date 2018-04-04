
package bzzbomber.model.entities;

import java.awt.geom.Point2D;

import bzzbomber.model.Model;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.Tile;
import bzzbomber.view.gamefield.TileImpl;

/**
 *
 */
public class Door extends Entity {

    private boolean closed;

    /**
     * @param m 
     * @param p 
     */
    public Door(final Model m, final Point2D p) {
        super(m, p, Tile.WIDTH, Tile.HEIGHT, new TileImpl(TileImg.STONE));
        this.closed = true;

        hitBox.x = 8;
        hitBox.y = 8;
        hitBox.width = 0;
        hitBox.height = 0;
    }

    /**
     * @return is closed
     */
    public boolean isClosed() {
        return this.closed;
    }

    /**
     * @param closed
     *            closed
     */
    public void setClosed(final boolean closed) {
        this.closed = closed;
    }

    @Override
    public void update() {
    }

}