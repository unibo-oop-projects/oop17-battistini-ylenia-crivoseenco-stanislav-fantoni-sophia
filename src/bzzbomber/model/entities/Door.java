
package bzzbomber.model.entities;

import java.awt.Dimension;
import java.awt.Point;

import bzzbomber.model.Model;
import bzzbomber.model.entitiesNew.EntityImpl;
import bzzbomber.model.utilities.Position;
import bzzbomber.view.Tile;
import bzzbomber.view.TileImg;
import bzzbomber.view.TileImpl;

/**
 *
 */
public class Door extends Entity {

    private boolean closed;

    public Door(final Model m, final Position<Number> p) {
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
