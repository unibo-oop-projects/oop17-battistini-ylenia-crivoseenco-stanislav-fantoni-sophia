package bzzbomber.controller.collision;

import bzzbomber.model.entitiesNew.Entity;
import bzzbomber.model.entitiesNew.Hero;

public class InsectCollisionImpl extends CollisionImpl implements InsectCollision {

    public InsectCollisionImpl(Entity entity) {
        super(entity);
    }

    @Override
    public final boolean heroCollision(final Hero hero) {
        return this.entityHitbox.intersects(hero.getHitbox());
    }


}
