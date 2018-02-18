
package bzzbomber.view;

import bzzbomber.model.utilities.Pair;

/**
 *
 */
public enum TileImg {
    WALL(new Pair<>(0, new Pair<>("Tiles/_rocky/rocky01.png", TileType.NONWALKABLE))),
    STONE(new Pair<>(1, new Pair<>("Tiles/_rocky/rocky02.png", TileType.NONWALKABLE))),
    GROUND(new Pair<>(2, new Pair<>("Tiles/_ground/ground06.png", TileType.WALKABLE))),
    DOOR(new Pair<>(3, new Pair<>("Tiles/treasure_chest/chest1_128.png", TileType.WALKABLE)));

    private Pair<Integer, Pair<String, TileType>> val;

    TileImg(final Pair<Integer, Pair<String, TileType>> val) {
        this.val = val;
    }

    /**
     * @return value of a tile type
     */
    public Pair<Integer, Pair<String, TileType>> getVal() {
        return val;
    }
}
