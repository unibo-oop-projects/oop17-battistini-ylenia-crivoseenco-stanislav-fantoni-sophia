
package bzzbomber.view.gamefield;

import java.io.Serializable;

import bzzbomber.model.utilities.Position;
import bzzbomber.view.Tile;

/**
 *
 */
public interface GameField extends Serializable {

    /**
     * @param p
     *            position of a new tile
     * @param t
     *            new tile
     */
    void addTile(Position<Number> p, Tile t);

    /**
     * @param p
     *            position of an tile to remove
     */
    void removeTile(Position<Number> p);

    /**
     * 
     */
    void cleanMap();

    /**
     * @param p
     *            position
     * @return tile
     */
    Tile getTile(Position<Number> p);

    /**
     * @return whole map
     */
    Tile[][] getMap();

    /**
     * @return rows
     */
    int getRows();

    /**
     * @return columns
     */
    int getColumns();

    /**
     * @return width of the map in pixels
     */
    int getWidth();

    /**
     * @return height of the map in pixels
     */
    int getHeigth();

}