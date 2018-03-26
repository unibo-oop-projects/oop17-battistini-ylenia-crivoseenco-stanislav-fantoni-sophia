
package bzzbomber.model.entitiesNew;

import java.awt.Dimension;
import java.awt.Point;

import bzzbomber.model.entitiesNew.EntityImpl;

/**
 *
 */
public class Door extends EntityImpl {

    private boolean closed;

    public Door(Point pos, Dimension dim) {
        super(pos, dim);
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
