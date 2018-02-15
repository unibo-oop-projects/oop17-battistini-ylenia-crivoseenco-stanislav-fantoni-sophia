
package bzzbomber.model;

/**
 *
 */
public class MapImpl implements Map {

    private int width;
    private int height;
    private int columns;
    private int rows;
    private final Tile[][] gameMap;

    /**
     * @param c columns
     * @param r rows
     */
    public MapImpl(final int r, final int c) {
        this.rows = r;
        this.columns = c;
        this.width = c * TileImpl.WIDTH;
        this.height = r * TileImpl.HEIGHT;
        this.gameMap = new Tile[this.rows][this.columns];
    }


    @Override
    public void addTile(final Position p, final Tile t) {
        this.gameMap[p.getY()][p.getX()] = t;
    }

    @Override
    public void removeTile(final Position p) {
        this.gameMap[p.getY()][p.getX()] = null;
    }


    @Override
    public void cleanMap() {
            for (int i = 0; i < this.rows; i++) {
                for (int j = 0; j < this.columns; j++) {
                this.gameMap[i][j] = null;
            }
        }
    }

    @Override
    public Tile getTile(final Position p) {
        return this.gameMap[p.getY()][p.getX()];
    }


    @Override
    public Tile[][] getMap() {
        return this.gameMap;
    }


    @Override
    public int getHeightOfMap() {
        return this.height;
    }


    @Override
    public int getWidthOfMap() {
        return this.width;
    }

}
