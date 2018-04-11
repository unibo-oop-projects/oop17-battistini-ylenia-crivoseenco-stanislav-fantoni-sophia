package bzzbomber.view.gamefield;

/**
 *
 */
public interface TileAdvanced extends Tile {

    /**
     * @param w width
     */
    void setTileWidth(int w);

    /**
     * @param h height
     */
    void setTileHeight(int h);

    /**
     * @return width
     */
    int getWidth();

    /**
     * @return height
     */
    int getHeight();

}
