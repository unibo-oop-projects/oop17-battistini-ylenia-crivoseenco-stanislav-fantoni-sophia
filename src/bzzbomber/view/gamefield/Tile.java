

package bzzbomber.view.gamefield;

import java.awt.image.BufferedImage;
import java.io.Serializable;

import bzzbomber.view.TileType;

/**
 *
 */
public interface Tile extends Serializable {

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