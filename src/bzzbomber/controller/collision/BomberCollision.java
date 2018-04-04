package bzzbomber.controller.collision;

import java.util.Set;

import bzzbomber.model.entitiesnew.Door;
import bzzbomber.model.entitiesnew.Insects;

/**
 * Models the specific hero's collision.
 * 
 * @author Enrico Gnagnarella
 */
public interface BomberCollision extends Collision {

    // boolean powerUpCollision(final Set<Tile> powerUpSet);

    /**
     * Control the collision with the open door.
     * 
     * @param doorOpened
     *            the open door.
     * @return true if there's a collision, false otherwise.
     */
    boolean openDoorCollision(Door doorOpened);

    /**
     * Control the collision with the insects.
     * 
     * @param insects
     *            The set of insects.
     * @return true if there's a collision, false otherwise.
     */
    boolean insectsCollision(Set<Insects> insects);

}
