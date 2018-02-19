
package bzzbomber.view;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import bzzbomber.model.utilities.Position;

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
     * @param path to image
     */
    void loadImage(String path);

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

    /**
     * @param g g
     * @param p p
     */
    void draw(Graphics g, Position<Number> p);

}
