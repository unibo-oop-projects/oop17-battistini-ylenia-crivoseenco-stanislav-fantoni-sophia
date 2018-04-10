package bzzbomber.view.gamefield;

import bzzbomber.view.TileImg;

/**
 *
 */
public class TileForGameField extends TileImpl implements TileAdvanced {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private int width = Tile.WIDTH;
    private int height = Tile.HEIGHT;

    /**
     * @param tileImage image
     * @param w width
     * @param h height
     */
    public TileForGameField(final TileImg tileImage, final int w, final int h) {
        super(tileImage);
        this.width = w;
        this.height = h;
    }

    /**
     * @param w width
     */
    public void setTileWidth(final int w) {
        this.width = w;
    }

    /**
     * @param h height
     */
    public void setTileHeight(final int h) {
        this.height = h;
    }

    /**
     * @return width
     */
    public int getWidth() {
        return width;
    }

    /**
     * @return height
     */
    public int getHeight() {
        return height;
    }

}
