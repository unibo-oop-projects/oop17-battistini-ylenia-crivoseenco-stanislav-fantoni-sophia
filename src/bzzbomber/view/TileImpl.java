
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

    private BufferedImage image;
    private final TileType type;

    /**
     * @param t tile
     */
    public TileImpl(final TileImg t) {
        loadImage(t.getVal().getSecond().getFirst());
        this.type = t.getVal().getSecond().getSecond();
    }

    @Override
    public void loadImage(final String path) {
        try {
            final URL fileURL = getClass().getClassLoader().getResource(path);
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
    public void draw(final Graphics g, final Position<Number> p) {
        g.drawImage(
                this.image,
                p.getX().intValue(),
                p.getY().intValue(),
                Tile.WIDTH,
                Tile.HEIGHT,
                null
        );
    }

}
