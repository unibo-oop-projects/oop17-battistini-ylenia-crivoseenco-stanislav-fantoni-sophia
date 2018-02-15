
package bzzbomber.model;

import java.awt.image.BufferedImage;

/**
 *
 */
public interface Tile {

    /**
     * @param path to image
     */
    void loadImage(String path);
    /**
     * @return image of the tile
     */
    BufferedImage getImage();

    /**
     * @param t type
     */
    void setTileType(TileType t);

    /**
     * @return tile type
     */
    TileType getTileType();

}
