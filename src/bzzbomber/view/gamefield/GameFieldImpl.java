
package bzzbomber.view.gamefield;

import java.awt.Point;

/**
 *
 */
public class GameFieldImpl implements GameField {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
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
    public GameFieldImpl(final int r, final int c) {
        this.rows = r;
        this.columns = c;
        this.width = c * Tile.WIDTH;
        this.height = r * Tile.HEIGHT;
        this.gameMap = new Tile[this.rows][this.columns];
    }

    @Override
    public void addTile(final Point p, final Tile t) {
        if (p != null) {
            this.gameMap[(int) p.getY()][(int) p.getX()] = t;
        }
    }

    @Override
    public void removeTile(final Point p) {
        if (p != null) {
            this.gameMap[(int) p.getY()][(int) p.getX()] = null;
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
    public Tile getTile(final Point p) {
        if (p != null) {
            return this.gameMap[(int) p.getY()][(int) p.getX()];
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