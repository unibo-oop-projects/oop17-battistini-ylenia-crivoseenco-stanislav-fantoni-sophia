
package bzzbomber.model.entitiesnew;

import java.awt.Dimension;
import java.awt.Point;

/**
 *
 */
public class Door extends EntityImpl {

    private boolean closed;

    public Door(final Point pos, final Dimension dim) {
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
