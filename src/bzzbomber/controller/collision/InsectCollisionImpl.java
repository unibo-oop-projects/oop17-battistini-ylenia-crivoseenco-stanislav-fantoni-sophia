package bzzbomber.controller.collision;

import bzzbomber.model.entities.Entity;
import bzzbomber.model.entities.BzzBomber;

/**
 * Implementation of @InsectCollision .
 * 
 * @author Ylenia Battistini
 *
 */
public class InsectCollisionImpl extends CollisionImpl implements InsectCollision {

    /**
     * Constructor of @InsectCollisionImpl .
     */
    public InsectCollisionImpl(final Entity entity) {
        super(entity);
    }

    @Override
    public final boolean heroCollision(final BzzBomber hero) {
        return this.getCollisionBox().intersects(hero.getCollisionBox());
    }

}
