
package bzzbomber.model.entities;

import bzzbomber.model.utilities.Position;

/**
 *
 */
public abstract class NonLivingEntity extends Entity {

    /**
     * @param p position
     * @param w width
     * @param h height
     */
    public NonLivingEntity(final Position<Number> p, final int w, final int h) {
        super(p, w, h);
    }

}
