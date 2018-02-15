
package bzzbomber.model;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;

/**
 *
 */
public class TileImpl implements Tile {

    public static final int WIDTH = 36;
    public static final int HEIGHT = 36;

    private BufferedImage image;
    private TileType type;

    /**
     * @param path to image
     * @param type of image
     */
    public TileImpl(final String path, final TileType type) {
        loadImage(path);
        this.type = type;
    }

    @Override
    public void loadImage(final String path) {
        try {
            URL fileURL = getClass().getClassLoader().getResource(path);
            final BufferedImage img = ImageIO.read(fileURL);
            this.image = img;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public BufferedImage getImage() {
        return this.image;
    }

    @Override
    public void setTileType(final TileType t) {
        this.type = t;
    }

    @Override
    public TileType getTileType() {
        return this.type;
    }

}
