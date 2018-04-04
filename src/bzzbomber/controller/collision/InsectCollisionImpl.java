package bzzbomber.controller.collision;

import bzzbomber.model.entitiesnew.Entity;
import bzzbomber.model.entitiesnew.Hero;

/**
 * Implementation of @InsectCollision .
 * 
 * @author Ylenia Battistini
 *
 */
public class InsectCollisionImpl extends CollisionImpl implements InsectCollision {

    /**
     * Constructor of @InsectCollisionImpl .
     * 
     * @param entity
     *            The insect associated at this collision controller.
     */
    public InsectCollisionImpl(final Entity entity) {
        super(entity);
    }

    @Override
    public final boolean heroCollision(final Hero hero) {
        return this.getCollisionBox().intersects(hero.getCollisionBox());
    }

}
