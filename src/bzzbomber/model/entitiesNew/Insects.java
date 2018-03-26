package bzzbomber.model.entitiesNew;

import java.awt.Rectangle;
import java.util.Set;

import bzzbomber.controller.collision.InsectCollision;
import bzzbomber.model.utilities.Direction;

public interface Insects extends LivingCreature {

    void move(final Direction direction);

    /**
     * This method chooses a random direction.
     * 
     * @return the random direction
     */
    Direction getRandomDirection();

    /**
     * This method updates the enemies movement.
     * 
     * @param blockSet
     *            the set of block
     * @param hero
     *            the Hero entity
     * @param dir
     *            the direction where to go to the enemy
     * @param bombSet
     *            the set of bomb planted
     */

    void updateMove(final Set<Rectangle> blockSet, final Direction dir, final Set<Rectangle> bombSet);

    /**
     * Gets eney's collision.
     * 
     * @return enemy's collision
     */

    InsectCollision getEnemyCollision();

}
