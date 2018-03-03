
package bzzbomber.model.entities;

import bzzbomber.model.GameWorld;
import bzzbomber.model.utilities.Position;
import bzzbomber.view.Tile;

/**
 *
 */
public abstract class NonLivingEntity extends Entity {
    /**
     * @param gw game world
     * @param p position
     * @param w width
     * @param h height
     * @param t tile
     */
    public NonLivingEntity(final GameWorld gw, final Position<Number> p, final int w, final int h, final Tile t) {
        super(gw, p, w, h, t);
    }

}
