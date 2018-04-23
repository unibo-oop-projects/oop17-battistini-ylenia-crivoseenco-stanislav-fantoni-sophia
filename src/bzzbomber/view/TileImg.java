
package bzzbomber.view;

import bzzbomber.model.utilities.Pair;

/**
 * Enumeration of Tile for @GameFieldPanel .
 */
public enum TileImg {
    // There is a small issue with walkable/nonwalkable for the living creatures
    // We need to think on it
    /**
     * Tile of Wall.
     */
    WALL(new Pair<>(0, new Pair<>("Tiles/Blocks/SolidBlock.png", TileType.NONWALKABLE))),
    /**
     * Tile of Box.
     */
    BOX(new Pair<>(1, new Pair<>("Tiles/Blocks/box.png", TileType.NONWALKABLE))),
    /**
     * Tile of Ground.
     */
    GROUND(new Pair<>(2, new Pair<>("Tiles/Blocks/BackgroundTile.png", TileType.WALKABLE))),

    /**
     * Tile of Door.
     */
    DOOR(new Pair<>(3, new Pair<>("Tiles/Blocks/door.png", TileType.WALKABLE))),
    /**
     * Tile of Bomb.
     */
    BOMB(new Pair<>(4, new Pair<>("Tiles/Bomb/Bomb_f01.png", TileType.NONWALKABLE))),
    /**
     * Tile of Health.
     */
    HEALTH(new Pair<>(4, new Pair<>("Tiles/Powerups/HeartPowerup.png", TileType.WALKABLE))),

    /**
     * Tile of Explosion.
     */
    EXPLOSION(new Pair<>(4, new Pair<>("Tiles/explosion/explosion.png", TileType.WALKABLE))),

    /**
     * Tile of Bomber.
     */
    BOMBER(new Pair<>(5, new Pair<>("Tiles/Bomberman/Front/Bman_F_f00.png", TileType.BOMBER))),

    /**
     * Tile of Insect Back.
     */
    INSECT_UP(new Pair<>(5, new Pair<>("Tiles/Creep/Back/Insect.png", TileType.MONSTER))),
    /**
     * Tile of Insect Front.
     */
    INSECT_DOWN(new Pair<>(5, new Pair<>("Tiles/Creep/Front/Insect.png", TileType.MONSTER))),
    /**
     * Tile of Insect turn to left.
     */
    INSECT_LEFT(new Pair<>(5, new Pair<>("Tiles/Creep/Left/Insect.png", TileType.MONSTER))),
    /**
     * Tile of Insect turn to right.
     */
    INSECT_RIGHT(new Pair<>(5, new Pair<>("Tiles/Creep/Right/Insect.png", TileType.MONSTER))),
	/**
	 * Tile for Hero Immunity.
	 */
	IMMUNITY(new Pair<>(5, new Pair<>("Tiles/Bomberman/HeroImmunity.png", TileType.BOMBER)));
	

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
