
package bzzbomber.model;

import bzzbomber.model.utilities.Position;
import bzzbomber.view.gamefield.Tile;
import bzzbomber.view.gamefield.TileImpl;

/**
 *
 */
public class MapImpl implements Map {

    private final int rows;
    private final int columns;
    private final int width;
    private final int height;
    private final Tile[][] gameMap;

    /**
     * @param r
     *            rows
     * @param c
     *            columns
     */
    public MapImpl(final int r, final int c) {
        this.rows = r;
        this.columns = c;
        this.width = c * Tile.WIDTH;
        this.height = r * Tile.HEIGHT;
        this.gameMap = new Tile[this.rows][this.columns];
    }

    @Override
    public void addTile(final Position<Number> p, final Tile t) {
        if (p != null) {
            this.gameMap[p.getY().intValue()][p.getX().intValue()] = t;
        }
    }

    @Override
    public void removeTile(final Position<Number> p) {
        if (p != null) {
            this.gameMap[p.getY().intValue()][p.getX().intValue()] = null;
        }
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
    public Tile getTile(final Position<Number> p) {
        if (p != null) {
            return this.gameMap[p.getY().intValue()][p.getX().intValue()];
        }
        return null;
    }

    @Override
    public Tile[][] getMap() {
        return this.gameMap;
    }

    @Override
    public int getRows() {
        return this.rows;
    }

    @Override
    public int getColumns() {
        return this.columns;
    }

    @Override
    public int getWidth() {
        return this.width;
    }

    @Override
    public int getHeigth() {
        return this.height;
    }

}
