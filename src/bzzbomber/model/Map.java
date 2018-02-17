
package bzzbomber.model;

import bzzbomber.model.utilities.Position;

/**
 *
 */
public interface Map {

    /**
     * @param p position of a new tile
     * @param e new entity
     */
    void addEntity(Position p, Entity e);

    /**
     * @param p position of an entity to remove
     */
    void removeEntity(Position p);

    /**
     * 
     */
    void cleanMap();

    /**
     * @param p position
     * @return entity
     */
    Entity getEntity(Position p);

    /**
     * @return whole map
     */
    Entity[][] getMap();

    /**
     * @return height
     */
    int getHeightOfMap();

    /**
     * @return width
     */
    int getWidthOfMap();
}
