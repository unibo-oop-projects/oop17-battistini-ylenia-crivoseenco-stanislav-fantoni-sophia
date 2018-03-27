package bzzbomber.controller.collision;

import bzzbomber.model.entitiesnew.Hero;

public interface InsectCollision extends Collision {
    /**
     * 
     * @param hero
     * @return
     */
    boolean heroCollision(Hero hero);

}
