
package bzzbomber.model;

/**
 *
 */
public enum TileType {

    PASSABLE(0),
    NONPASSABLE(1);

    private int numVal;

    TileType(final int numVal) {
        this.numVal = numVal;
    }

    /**
     * @return value of a tile type
     */
    public int getNumVal() {
        return numVal;
    }
}
