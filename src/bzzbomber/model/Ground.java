
package bzzbomber.model;

import bzzbomber.model.utilities.Position;
import bzzbomber.view.Tile;
import bzzbomber.view.TileImg;
import bzzbomber.view.TileImpl;
import bzzbomber.view.TileType;

/**
 *
 */
public class Ground implements Entity {

    private final Position position;
    private final Tile tile;

    /**
     * @param p position
     */
    public Ground(final Position p) {
        this.position = p;
        this.tile = new TileImpl(TileImg.GROUND.getVal().getSecond(), TileType.PASSABLE);
    }

    /**
     * @return position
     */
    public Position getPosition() {
        return position;
    }

    /**
     * @return tile
     */
    public Tile getTile() {
        return tile;
    }
}
