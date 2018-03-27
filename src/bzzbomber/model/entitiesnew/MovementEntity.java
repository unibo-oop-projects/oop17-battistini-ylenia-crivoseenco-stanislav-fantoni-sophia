package bzzbomber.model.entitiesnew;

import java.awt.Dimension;
import java.awt.Point;

/**
 * Models the characteristics of a entity with the possibility to move in the
 * space.
 */

public class MovementEntity extends EntityImpl {

    /**
     * Construct an @Entity .
     * 
     * @param pos
     *            the position
     * @param dim
     *            the dimension
     */
    public MovementEntity(final Point pos, final Dimension dim) {
        super(pos, dim);
    }

    /**
     * Update the element's position.
     * 
     * @param newPos
     *            The new position
     */
    private void updatePosition(final Point newPos) {
        this.setPosition(new Point(newPos));
    }

    /**
     * Updates element's collision box.
     */
    private void updateCollisionbox() {
        this.collisionBox.setLocation(this.getPosition());
    }

    /**
     * Updates both position and collision box of the game element.
     * 
     * @param newPos
     *            The new position
     */
    public void update(final Point newPos) {
        this.updatePosition(newPos);
        this.updateCollisionbox();
    }
}
