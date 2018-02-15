
package bzzbomber.model;

import bzzbomber.model.utilities.Pair;

/**
 *
 */
public enum TileImg {
    WALL(new Pair<>(0, "Tiles/_rocky/rocky01.png")),
    STONE(new Pair<>(1, "Tiles/_rocky/rocky02.png")),
    GROUND(new Pair<>(2, "Tiles/_ground/ground06.png")),
    DOOR(new Pair<>(3, "Tiles/treasure_chest/chest1_128.png"));

    private Pair<Integer, String> val;

    TileImg(final Pair<Integer, String> val) {
        this.val = val;
    }

    /**
     * @return value of a tile type
     */
    public Pair<Integer, String> getVal() {
        return val;
    }
}
