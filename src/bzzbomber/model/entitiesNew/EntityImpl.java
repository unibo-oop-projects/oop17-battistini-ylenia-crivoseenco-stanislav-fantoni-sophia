package bzzbomber.model.entitiesNew;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;

/**
 * Implementation of @Entity.
 *
 */
public class EntityImpl implements Entity {

    private Point currentPosition;

    /**
     * The rectangle used for collisions between entity.
     */
    protected final Rectangle collisionBox;

    /**
     * It creates a EntityImpl, a game element.
     * 
     * @param pos
     *            the initial position
     * @param dim
     *            the dimension
     */
    public EntityImpl(final Point pos, final Dimension dim) {
        this.currentPosition = pos;
        this.collisionBox = new Rectangle(pos.x, pos.y, dim.width, dim.height);
    }

    @Override
    public final void setPosition(final Point position) {
        this.currentPosition = position;
    }

    @Override
    public final Point getPosition() {
        return new Point(this.currentPosition);
    }

    @Override
    public final Rectangle getHitbox() {
        return (Rectangle) this.collisionBox.clone();
    }

    @Override
    public final int getX() {
        return this.currentPosition.x;
    }

    @Override
    public final int getY() {
        return this.currentPosition.y;
    }

}
