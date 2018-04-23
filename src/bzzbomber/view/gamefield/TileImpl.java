
package bzzbomber.view.gamefield;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;

import bzzbomber.view.TileImg;
import bzzbomber.view.TileType;

/**
 * Implementation of @Tile interface.
 */
public class TileImpl implements Tile {

    private static final long serialVersionUID = 1L;
    private BufferedImage image;
    private final TileType type;

    /**
     * Constructor of TileImpl.
     * 
     * @param tileImage
     *            The image.
     */
    public TileImpl(final TileImg tileImage) {
        loadImage(tileImage.getVal().getSecond().getFirst());
        this.type = tileImage.getVal().getSecond().getSecond();
    }

    private void loadImage(final String path) {
        try {
            final URL fileURL = getClass().getClassLoader().getResource(path);
            final BufferedImage img = ImageIO.read(fileURL);
            this.image = img;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Getter for a buffered image.
     */
    @Override
    public BufferedImage getImage() {
        return this.image;
    }

    /**
     * Getter for the type of tile.
     */
    @Override
    public TileType getTileType() {
        return this.type;
    }

}
