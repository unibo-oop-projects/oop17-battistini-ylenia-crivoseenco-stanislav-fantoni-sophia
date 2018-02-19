
package bzzbomber.view;

import bzzbomber.model.utilities.Position;

/**
 *
 */
public class GameFieldImpl implements GameField {

    private final int width;
    private final int height;
    private final int columns;
    private final int rows;
    private final Tile[][] gameField;

    /**
     * @param c columns
     * @param r rows
     */
    public GameFieldImpl(final int r, final int c) {
        this.rows = r;
        this.columns = c;
        this.width = c * Tile.WIDTH;
        this.height = r * Tile.HEIGHT;
        this.gameField = new Tile[this.rows][this.columns];
    }


    @Override
    public void addTile(final Position<Number> p, final Tile t) {
        this.gameField[p.getY().intValue()][p.getX().intValue()] = t;
    }

    @Override
    public void removeTile(final Position<Number> p) {
        this.gameField[p.getY().intValue()][p.getX().intValue()] = null;
    }


    @Override
    public void cleanMap() {
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.columns; j++) {
                this.gameField[i][j] = null;
            }
        }
    }

    @Override
    public Tile getTile(final Position<Number> p) {
        return this.gameField[p.getY().intValue()][p.getX().intValue()];
    }


    @Override
    public Tile[][] getMap() {
        return this.gameField;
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
