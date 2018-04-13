package bzzbomber.model.entities;

import java.awt.Point;
import java.awt.Rectangle;

import bzzbomber.model.Model;
import bzzbomber.view.gamefield.TileImpl;

/**
 * Implementation of @Entity.
 *
 */
public class EntityImpl implements Entity {

    private static final int ENTITY_WIDTH = 25;
    private static final int ENTITY_HEIGHT = 25;

    private Point currentPosition;
    private Rectangle collisionBox;
    private final TileImpl tile;
    private Model model;

    /**
     * It creates a EntityImpl, a game element.
     * 
     * @param pos
     *            the initial position
     * @param tile
     *            the tile.
     * @param model
     *            the model.
     */
    public EntityImpl(final Point pos, final TileImpl tile, final Model model) {
        this.currentPosition = pos;
        this.collisionBox = new Rectangle(pos.x, pos.y, ENTITY_WIDTH, ENTITY_HEIGHT);
        this.tile = tile;
        this.model = model;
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
    public final TileImpl getTile() {
        return this.tile;
    }

    @Override
    public final void setCollisionBox(final Point point) {
        this.collisionBox.setLocation(point);
    }

}
