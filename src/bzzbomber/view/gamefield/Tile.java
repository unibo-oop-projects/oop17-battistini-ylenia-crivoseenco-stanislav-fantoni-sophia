
package bzzbomber.view.gamefield;

import java.awt.image.BufferedImage;
import java.io.Serializable;

import bzzbomber.view.TileType;

/**
 *
 */
public interface Tile extends Serializable {

    /**
     * @return image of the tile
     */
    BufferedImage getImage();

    /**
     * @return tile type
     */
    TileType getTileType();

}
