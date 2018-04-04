package bzzbomber.model.entitiesnew;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;

import bzzbomber.view.gamefield.TileImpl;

/**
 * Implementation of @Entity.
 *
 */
public class EntityImpl implements Entity {

    private Point currentPosition;
    /**
     * Collision box of entity.
     */
    protected Rectangle collisionBox;
    private final TileImpl tile;

    /**
     * It creates a EntityImpl, a game element.
     * 
     * @param pos
     *            the initial position.
     * @param dim
     *            the dimension.
     * @param tile
     *            the tile.
     */
    public EntityImpl(final Point pos, final Dimension dim, final TileImpl tile) {
        this.currentPosition = pos;
        this.collisionBox = new Rectangle(pos.x, pos.y, dim.width, dim.height);
        this.tile = tile;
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
    public final Rectangle getCollisionBox() {
        return this.collisionBox;
    }

    @Override
    public final int getX() {
        return this.currentPosition.x;
    }

    @Override
    public final int getY() {
        return this.currentPosition.y;
    }

    @Override
    public final TileImpl getTile() {
        return this.tile;
    }

}
