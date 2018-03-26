package bzzbomber.controller.collision;

import java.util.Set;

import bzzbomber.model.entitiesNew.Door;
import bzzbomber.model.entitiesNew.Insects;

/**
 * This class models all the hero's collision with other game elements.
 */
public interface HeroCollision extends Collision {

    /**
     * Checks if there's a collision with a powerup.
     * 
     * @param powerUpSet
     *            The set of powerups
     * @return false
     */
    // boolean powerUpCollision(final Set<Tile> powerUpSet);

    /**
     * Checks the collision with the open door.
     * 
     * @param doorOpened
     *            the open door
     * @return true if there's a collision, false otherwise
     */
    boolean openDoorCollision( Door doorOpened);

    /**
     * Checks the collision with the insects.
     * 
     * @param insects
     *            The insetcs
     * @return true if there's a collision, false otherwise
     */
    boolean insectsCollision( Set<Insects> insects);

}
