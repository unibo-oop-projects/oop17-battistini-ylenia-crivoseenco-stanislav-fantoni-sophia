
package bzzbomber.model;

import bzzbomber.model.utilities.Position;
import bzzbomber.view.Tile;

/**
 *
 */
public interface Entity {

    /**
     * @return position
     */
    Position getPosition();

    /**
     * @return tile
     */
    Tile getTile();
}
