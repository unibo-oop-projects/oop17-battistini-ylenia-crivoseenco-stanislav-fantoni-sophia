
package bzzbomber.view;

import java.awt.image.BufferedImage;

/**
 *
 */
public interface Tile {

    /**
     * Default width of every tile.
     */
    int WIDTH = 32;

    /**
     * Default height of every tile.
     */
    int HEIGHT = 32;

    /**
     * @return image of the tile
     */
    BufferedImage getImage();

    /**
     * @return tile type
     */
    TileType getTileType();

    /**
     * 
     */
    void update();

}
