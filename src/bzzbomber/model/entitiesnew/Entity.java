package bzzbomber.model.entitiesnew;

import java.awt.Point;
import java.awt.Rectangle;

import bzzbomber.view.gamefield.TileImpl;

/**
 * Model of a game entity.
 * 
 * @author ylenia battistini, enrico gnagnarella
 * 
 */
public interface Entity {

    /**
     * Get the position of entity.
     * 
     * @return The current position
     */
    Point getPosition();

    /**
     * Set the entity's position.
     * 
     * @param position
     *            The entity's position.
     */
    void setPosition(Point position);

    /**
     * Get the geometric space of the entity, for conflict.
     * 
     * @return the geometric figure of the entity
     */
    Rectangle getCollisionBox();

    /**
     * Get the x coordinate of the entity's position.
     * 
     * @return the x coordinate
     */
    int getX();

    /**
     * Get the y coordinate of the entity's position.
     * 
     * @return the y coordinate
     */
    int getY();

    /**
     * Get the tile of entity.
     * 
     * @return the @Tile of entity.
     */

    TileImpl getTile();
}
