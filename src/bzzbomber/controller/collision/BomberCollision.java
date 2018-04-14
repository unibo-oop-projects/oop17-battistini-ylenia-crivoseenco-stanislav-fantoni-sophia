package bzzbomber.controller.collision;

import java.util.Optional;
import java.util.Set;

import bzzbomber.model.entities.Door;
import bzzbomber.model.entities.Insects;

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
    boolean openDoorCollision(Optional<Door> doorOpened);

    /**
     * Control the collision with the insects.
     * 
     * @param insects
     *            The set of insects.
     * @return true if there's a collision, false otherwise.
     */
    boolean insectsCollision(Set<Insects> insects);

}
