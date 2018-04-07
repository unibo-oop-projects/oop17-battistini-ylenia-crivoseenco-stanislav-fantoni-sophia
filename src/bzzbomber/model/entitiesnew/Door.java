
package bzzbomber.model.entitiesnew;

import java.awt.Point;

import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;

/**
 *
 */
public class Door extends EntityImpl {

    private boolean closed;

    /**
     * Constructor of Door.
     * 
     * @param pos
     *            The position
     */
    public Door(final Point pos) {
        super(pos, new TileImpl(TileImg.DOOR));
        this.closed = true;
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

}
