package bzzbomber.model.entitiesNew;

import java.awt.Point;
import bzzbomber.model.utilities.Direction;

/**
 * Model a living creature. Interface that extend an @Entity .
 */
public interface LivingCreature extends Entity {

    /**
     * Allows the entity to move.
     * 
     * @param dir
     *            The direction where to move
     */
    void move(Direction dir);

    /**
     * Modifies the current value of lives.
     * 
     * @param change
     *            The life to be added
     */
    void modifyLife(int change);

    /**
     * Updates the entity's direction.
     * 
     * @param dir
     *            The new direction
     */
    void updateDirection(Direction dir);

    /**
     * Get the position where the hero would be if there's no collision.
     * 
     * @param pos
     *            The point whose coordinates are to be added
     * @return The position where the hero would move
     */
    Point getPossiblePos(Point pos);

    /**
     * Get the actual direction of the entity.
     * 
     * @return The entity's direction
     */
    Direction getDirection();

    /**
     * Get the entity's score.
     * 
     * @return The entity's score
     */
    int getScore();

    /**
     * Get remaining lives.
     * 
     * @return The remaining lives
     */
    int getRemainingLives();

    /**
     * Checks if the entity is alive.
     * 
     * @return True if the entity is alive.
     */
    boolean isAlive();

    /**
     * Checks if the entity is in movement.
     * 
     * @return True if he's in movement, false otherwise
     */
    boolean isMoving();

    /**
     * Get the current speed.
     * 
     * @return The speed.
     */
    int getSpeed();

    /**
     * Set the speed.
     * 
     * @param The
     *            new speed.
     */
    void setSpeed(int speed);

}
