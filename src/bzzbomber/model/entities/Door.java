
package bzzbomber.model.entities;

import java.awt.Point;

import bzzbomber.model.Model;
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
     *            The position.
     * @param model
     *            The model.
     */
    public Door(final Point pos, final Model model) {
        super(pos, new TileImpl(TileImg.DOOR), model);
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
