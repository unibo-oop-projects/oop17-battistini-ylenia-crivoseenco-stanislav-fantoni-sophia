package bzzbomber.controller.collision;

import bzzbomber.model.entitiesNew.Hero;

public interface InsectCollision extends Collision{
    /**
     * 
     * @param hero
     * @return
     */
    boolean heroCollision(final Hero hero);

}
