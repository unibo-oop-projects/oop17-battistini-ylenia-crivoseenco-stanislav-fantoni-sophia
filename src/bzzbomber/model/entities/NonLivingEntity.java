
package bzzbomber.model.entities;

import bzzbomber.model.GameWorld;
import bzzbomber.model.utilities.Position;

/**
 *
 */
public abstract class NonLivingEntity extends Entity {

    /**
     * @param gw game world
     * @param p position
     * @param w width
     * @param h height
     */
    public NonLivingEntity(final GameWorld gw, final Position<Number> p, final int w, final int h) {
        super(gw, p, w, h);
    }

}
