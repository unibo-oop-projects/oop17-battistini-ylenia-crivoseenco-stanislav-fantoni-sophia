package bzzbomber.model.entitiesNew;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;

/**
 * Implementation of @Entity.
 *
 */
public class EntityImpl implements Entity {

    /**
     * The variable of current position.
     */
    protected Point currentPosition;

    /**
     * The rectangle used for collisions between entity.
     */
    protected Rectangle collisionBox;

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
    public void setPosition(final Point position) {
        this.currentPosition = position;
    }

    @Override
    public Point getPosition() {
        return new Point(this.currentPosition);
    }

    @Override
    public Rectangle getHitbox() {
        return (Rectangle) this.collisionBox.clone();
    }

    @Override
    public int getX() {
        return this.currentPosition.x;
    }

    @Override
    public int getY() {
        return this.currentPosition.y;
    }

}
