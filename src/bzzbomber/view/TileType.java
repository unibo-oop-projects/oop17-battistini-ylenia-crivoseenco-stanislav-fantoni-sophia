
package bzzbomber.view;

/**
 *
 */
public enum TileType {

    NONWALKABLE(0), WALKABLE(1), BOMBER(2), MONSTER(3), ITEM(4), PORTAL(5), BOMBERBACK(6), BOMBERRIGHT(7), INSECTRIGHT(8), INSECTBACK(9);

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
