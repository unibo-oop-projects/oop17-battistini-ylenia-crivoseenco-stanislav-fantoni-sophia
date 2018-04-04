package bzzbomber.model.entitiesnew;

import java.awt.Dimension;
import java.awt.Point;

import bzzbomber.model.utilities.Direction;
import bzzbomber.view.gamefield.TileImpl;

/**
 * Implementation of interface @LivingCreature and extend @MovementEntity.
 *
 */
public class LivingCreatureImpl extends MovementEntity implements LivingCreature {

    private static final int INITIAL_LIVES = 1;
    private static final int INITIAL_SCORE = 0;
    private static final Direction INITIAL_DIRECTION = Direction.DOWN;
    private static final int INITIAL_SPEED = 1;

    /// TODO: riguardare tutte le variabili locali delle entità
    /**
     * The current direction.
     */
    protected Direction currentDirection;
    /**
     * The boolean variable of movement.
     */
    protected boolean isMoving;
    /**
     * The score.
     */
    protected int score;
    private int speed;
    private int lives;

    /**
     * Constructs a new LivingCreature.
     * 
     * @param pos
     *            The creature's initial position
     * @param dim
     *            The creature's dimension
     * @param tile
     *            The tile
     */
    public LivingCreatureImpl(final Point pos, final Dimension dim, final TileImpl tile) {
        super(pos, dim, tile);
        this.currentDirection = INITIAL_DIRECTION;
        this.isMoving = false;
        this.speed = INITIAL_SPEED;
        this.lives = INITIAL_LIVES;
        this.score = INITIAL_SCORE;
    }

    @Override
    public final void move(final Direction dir) {
        this.update(this.getPossiblePos(dir.getTranslation()));
        this.updateDirection(dir);
    }

    @Override
    public final void modifyLife(final int change) {
        this.lives += change;
    }

    @Override
    public final void updateDirection(final Direction dir) {
        this.currentDirection = dir;
    }

    @Override
    public final Point getPossiblePos(final Point pos) {
        return new Point(super.getX() + pos.x, super.getY() + pos.y);
    }

    @Override
    public final Direction getDirection() {
        return this.currentDirection;
    }

    @Override
    public final int getScore() {
        return this.score;
    }

    @Override
    public final int getRemainingLives() {
        return this.lives;
    }

    @Override
    public final boolean isAlive() {
        return this.lives > 0;
    }

    @Override
    public final boolean isMoving() {
        return this.isMoving;
    }

    @Override
    public final int getSpeed() {
        return this.speed;
    }

    @Override
    public final void setSpeed(final int speed) {
        this.speed = speed;
    }

}
