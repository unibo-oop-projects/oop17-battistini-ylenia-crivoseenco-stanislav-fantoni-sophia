
package bzzbomber.model;

import bzzbomber.model.utilities.Position;

/**
 *
 */
public class MapImpl implements Map {

    private final int rows;
    private final int columns;
    private final Entity[][] gameMap;


    /**
     * @param r rows
     * @param c columns
     */
    public MapImpl(final int r, final int c) {
        this.rows = r;
        this.columns = c;
        this.gameMap = new Entity[this.rows][this.columns];
    }

    @Override
    public void addEntity(final Position p, final Entity e) {
        if (p != null) {
            this.gameMap[p.getY()][p.getX()] = e;
        }
    }

    @Override
    public void removeEntity(final Position p) {
        if (p != null) {
            this.gameMap[p.getY()][p.getX()] = null;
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
    public Entity getEntity(final Position p) {
        if (p != null) {
            return this.gameMap[p.getY()][p.getX()];
        }
        return null;
    }

    @Override
    public Entity[][] getMap() {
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

}
