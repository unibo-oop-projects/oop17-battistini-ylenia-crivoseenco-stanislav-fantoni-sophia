
package bzzbomber.view.gamefield;

import java.awt.Point;
import java.io.Serializable;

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
    void addTile(Point p, Tile t);

    /**
     * @param p
     *            position of an tile to remove
     */
    void removeTile(Point p);

    /**
     * 
     */
    void cleanMap();

    /**
     * @param p
     *            position
     * @return tile
     */
    Tile getTile(Point p);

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