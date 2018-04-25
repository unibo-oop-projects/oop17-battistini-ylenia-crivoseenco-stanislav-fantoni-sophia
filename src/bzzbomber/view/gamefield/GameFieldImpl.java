package bzzbomber.view.gamefield;

import java.awt.Point;
import java.util.Arrays;

/**
 * Represents an implementation of Game field grid 2D of Tiles.
 */
public class GameFieldImpl implements GameField {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private final int rows;
    private final int columns;
    private final Tile[][] gameMap;

    /**
     * @param r
     *            Number of rows of this grid.
     * @param c
     *            Number of columns of this grid.
     */
    public GameFieldImpl(final int r, final int c) {
        this.rows = r;
        this.columns = c;
        this.gameMap = new Tile[this.rows][this.columns];
    }

    /*
     * (non-Javadoc)
     * 
     * @see bzzbomber.view.gamefield.GameField#addTile(java.awt.Point,
     * bzzbomber.view.gamefield.Tile)
     */
    @Override
    public void addTile(final Point p, final Tile t) {
        if (p != null) {
            this.gameMap[(int) p.getY()][(int) p.getX()] = t;
        }
    }

    /*
     * (non-Javadoc)
     * 
     * @see bzzbomber.view.gamefield.GameField#removeTile(java.awt.Point)
     */
    @Override
    public void removeTile(final Point p) {
        if (p != null) {
            this.gameMap[(int) p.getY()][(int) p.getX()] = null;
        }
    }

    /*
     * (non-Javadoc)
     * 
     * @see bzzbomber.view.gamefield.GameField#cleanMap()
     */
    @Override
    public void cleanMap() {
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.columns; j++) {
                this.gameMap[i][j] = null;
            }
        }
    }

    /*
     * (non-Javadoc)
     * 
     * @see bzzbomber.view.gamefield.GameField#getTile(java.awt.Point)
     */
    @Override
    public Tile getTile(final Point p) {
        if (p != null) {
            return this.gameMap[(int) p.getY()][(int) p.getX()];
        }
        return null;
    }

    /*
     * (non-Javadoc)
     * 
     * @see bzzbomber.view.gamefield.GameField#getMap()
     */
    @Override
    public Tile[][] getMap() {
        return Arrays.copyOf(this.gameMap, this.gameMap.length);
    }

    /*
     * (non-Javadoc)
     * 
     * @see bzzbomber.view.gamefield.GameField#getRows()
     */
    @Override
    public int getRows() {
        return this.rows;
    }

    /*
     * (non-Javadoc)
     * 
     * @see bzzbomber.view.gamefield.GameField#getColumns()
     */
    @Override
    public int getColumns() {
        return this.columns;
    }

}
