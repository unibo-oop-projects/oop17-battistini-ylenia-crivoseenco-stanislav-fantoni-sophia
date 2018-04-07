package bzzbomber.model.entitiesnew;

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
     * Gets eney's collision.
     * 
     * @return enemy's collision
     */

    InsectCollision getEnemyCollision();

}
