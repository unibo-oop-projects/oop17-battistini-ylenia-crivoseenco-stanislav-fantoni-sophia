package bzzbomber.model.entitiesNew;

import java.awt.Rectangle;
import java.util.Set;

import bzzbomber.controller.collision.HeroCollision;
import bzzbomber.model.utilities.Direction;

/**
 * This class models a Hero.
 */
public interface Hero extends LivingCreature {

    /**
     * Implements hero's movement.
     * 
     * @param dir
     *            the direction where to move
     * @param blockSet
     *            the set of blocks
     * @param bombSet
     *            the set of bombs
     */
    void move(Direction dir, Set<Rectangle> blockSet, Set<Rectangle> bombSet);

    /**
     * Verifies if hero can plant a bomb in that position.
     * 
     * @param nTiles
     *            the gameMap's size
     * @return true if he can, false otherwise
     */
    // boolean canPlantBomb(int nTiles); PIANTI LA BOMBA NEL POSTO IN CUI SEI E
    // QUINDI GLIELA PUOI PIANTARE SEMPRE

    /**
     * Plants a bomb.
     * 
     * @param nTiles
     *            the gameMap's size
     */
    void plantBomb(int nTiles);

    /**
     * Increase hero's score.
     * 
     * @param scoreToAdd
     *            score to add
     */
    void increaseScore(int scoreToAdd);

    /**
     * This method sets correctly hero for the next level.
     * 
     * @param lives
     *            the lives
     * @param attack
     *            the attack
     * @param score
     *            the score
     */
    void nextLevel(int lives, int attack, int score);

    /**
     * Gets hero's collision.
     * 
     * @return hero's collision
     */
    HeroCollision getHeroCollision();

    /**
     * Gets the direction where the hero would move.
     * 
     * @param dir
     *            the direction
     * @return the direction where to move
     */
    Direction getCorrectDirection(Direction dir);

    /**
     * This method sets the hero in movement or not.
     * 
     * @param bool
     *            true if he's in movements, false otherwise
     */
    void setMoving(boolean bool);

    /**
     * Sets the key.
     */
    void setKey();

    /**
     * Checks if the hero's got the key.
     * 
     * @return true if he's got it, false otherwise
     */
    boolean hasKey();

}
