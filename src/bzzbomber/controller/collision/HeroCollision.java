package bzzbomber.controller.collision;

import java.util.Set;

import bzzbomber.model.entities.Insect;
import bzzbomber.model.entitiesNew.Door;

/**
 * This class models all the hero's collision with other game elements.
 */
public interface HeroCollision extends Collision {

    /**
     * Checks if there's a collision with a powerup.
     * 
     * @param powerUpSet
     *            the set of powerups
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
    boolean openDoorCollision(final Door doorOpened);

    /**
     * 
     * @param insects
     * @return
     */
    boolean insectsCollision(final Set<Insect> insects);

}
