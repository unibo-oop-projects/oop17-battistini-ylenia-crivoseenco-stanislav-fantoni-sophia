
package bzzbomber.view;

import bzzbomber.model.utilities.Position;

/**
 *
 */
public interface GameField {

    /**
     * @param p position of a new tile
     * @param t new tile
     */
    void addTile(Position<Number> p, Tile t);

    /**
     * @param p position of a tile to remove
     */
    void removeTile(Position<Number> p);

    /**
     * 
     */
    void cleanMap();

    /**
     * @param p position
     * @return tile
     */
    Tile getTile(Position<Number> p);

    /**
     * @return whole map
     */
    Tile[][] getMap();

    /**
     * @return height
     */
    int getHeightOfMap();

    /**
     * @return width
     */
    int getWidthOfMap();
}
