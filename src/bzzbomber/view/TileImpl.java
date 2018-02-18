
package bzzbomber.view;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;

import bzzbomber.model.utilities.Position;

/**
 *
 */
public class TileImpl implements Tile {

    public static final int WIDTH = 32;
    public static final int HEIGHT = 32;

    private BufferedImage image;
    private final TileType type;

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
    public TileType getTileType() {
        return this.type;
    }

    @Override
    public void update() {

    }

    @Override
    public void draw(final Graphics g, final Position p) {
        g.drawImage(
                this.image,
                p.getX().intValue() * TileImpl.WIDTH,
                p.getY().intValue() * TileImpl.HEIGHT,
                TileImpl.WIDTH,
                TileImpl.HEIGHT,
                null
        );
    }

}
