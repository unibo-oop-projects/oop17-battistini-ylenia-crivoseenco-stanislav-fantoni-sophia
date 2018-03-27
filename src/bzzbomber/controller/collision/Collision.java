package bzzbomber.controller.collision;

import java.util.Set;

import bzzbomber.model.entitiesnew.Block;
import bzzbomber.model.entitiesnew.Bomb;
import bzzbomber.model.utilities.Direction;

/**
 * This class control the collision. Some method are abstract because some
 * collision must be managed differently. This class manages the hero's
 * collision and insects's collisions.
 * 
 * @author Enrico Gnagnarella, Ylenia Battistini
 *
 */

public interface Collision {

    /**
     * This method control a block collision.
     * 
     * @param blockSet
     *            Is a tile block.
     * @return true if there's a collision, false otherwise
     */

    boolean blockCollision(Set<Block> blockSet);

    /**
     * This method control a bomb collision.
     * 
     * @param bombSet
     *            Is the Bomb's Rectangle.
     * @return true if there's a collision, false otherwise
     * 
     *         This method is abstract because. Insects's collision with bomb. is
     *         different by Hero's collision with bomb.
     */

    boolean bombCollision(Set<Bomb> bombSet);

    /**
     * This method control exploded bombs collision. This method is used only by
     * Hero, when all Insects are died.
     * 
     * @param doorTile
     *            Is a tile door(it only appears when all insects are died)
     * @return true if there's a collision, false otherwise
     */

    boolean explosionCollision(Set<Bomb> explosionSet);

    /**
     * This method update the position of entity's hitbox.
     * 
     * @param dir
     *            The direction of the entity
     */
    void updateEntityHitbox(Direction direction);
}
