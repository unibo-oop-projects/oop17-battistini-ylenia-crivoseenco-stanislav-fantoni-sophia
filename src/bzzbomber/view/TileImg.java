
package bzzbomber.view;

import bzzbomber.model.utilities.Pair;

/**
 *
 */
public enum TileImg {
    // There is a small issue with walkable/nonwalkable for the living creatures
    // We need to think on it
    WALL(new Pair<>(0, new Pair<>("Tiles/Blocks/SolidBlock.png", TileType.NONWALKABLE))),
    BOX(new Pair<>(1, new Pair<>("Tiles/Blocks/box.png", TileType.NONWALKABLE))),
    GROUND(new Pair<>(2, new Pair<>("Tiles/Blocks/BackgroundTile.png", TileType.WALKABLE))),

    DOOR(new Pair<>(3, new Pair<>("Tiles/Blocks/Portal.png", TileType.WALKABLE))),
    BOMB(new Pair<>(4, new Pair<>("Tiles/Bomb/Bomb_f01.png", TileType.NONWALKABLE))),
    HEALTH(new Pair<>(4, new Pair<>("Tiles/crystals/crystal02.png", TileType.WALKABLE))),
    EXPLOSION(new Pair<>(4, new Pair<>("Tiles/explosion/explosion.png", TileType.WALKABLE))),

    BOMBER_UP(new Pair<>(5, new Pair<>("Tiles/Bomberman/Back/Bman_B_f00.png", TileType.BOMBER))),
    BOMBER_DOWN(new Pair<>(5, new Pair<>("Tiles/Bomberman/Front/Bman_F_f00.png", TileType.BOMBER))),
    BOMBER_LEFT(new Pair<>(5, new Pair<>("Tiles/Bomberman/Side/Bman_S_f00.png", TileType.BOMBER))),
    BOMBER_RIGHT(new Pair<>(5, new Pair<>("Tiles/Bomberman/Side/Bman_S_f00.png", TileType.BOMBER))),

    INSECT_UP(new Pair<>(5, new Pair<>("Tiles/Creep/Back/Creep_B_f00.png", TileType.MONSTER))),
    INSECT_DOWN(new Pair<>(5, new Pair<>("Tiles/Creep/Front/Creep_F_f00.png", TileType.MONSTER))),
    INSECT_LEFT(new Pair<>(5, new Pair<>("Tiles/Creep/Side/Creep_S_f00.png", TileType.MONSTER))),
    INSECT_RIGHT(new Pair<>(5, new Pair<>("Tiles/Creep/Side/Creep_S_f00.png", TileType.MONSTER)));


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
