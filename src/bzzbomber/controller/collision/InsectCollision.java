package bzzbomber.controller.collision;

import bzzbomber.model.entitiesnew.Hero;

/**
 * Interface for the specific monster collisions.
 * 
 * @author Ylenia Battistini
 *
 */
public interface InsectCollision extends Collision {
    /**
     * Control the collision with @Hero.
     * 
     * @param hero
     *            The @Hero .
     * @return true if there's a collision, false otherwise.
     */
    boolean heroCollision(Hero hero);

}
