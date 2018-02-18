
package bzzbomber.model;

import bzzbomber.model.utilities.Position;

/**
 *
 */
public abstract class LivingCreature extends Entity {

    public static final int DEFAULT_HP = 100;
    public static final float DEFAULT_SPEED = 3.0f;
    public static final int DEFAULT_CREATURE_WIDTH = 64;
    public static final int DEFAULT_CREATURE_HEIGHT = 64;

    /**
     * 
     */
    protected int health;
    protected float speed;
    protected float xMove, yMove;

    /**
     * @param p position
     * @param w width
     * @param h height
     */
    public LivingCreature(final Position p, final int w, final int h) {
        super(p, w, h);
        this.health = DEFAULT_HP;
        this.speed = DEFAULT_SPEED;
        this.xMove = 0;
        this.yMove = 0;
    }

    public void move() {
        this.getPosition().setX(this.getPosition().getX() + this.xMove);
        this.getPosition().setY(this.getPosition().getY() + this.yMove);
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public float getSpeed() {
        return speed;
    }

    public void setSpeed(float speed) {
        this.speed = speed;
    }

    public float getxMove() {
        return xMove;
    }

    public void setxMove(float xMove) {
        this.xMove = xMove;
    }

    public float getyMove() {
        return yMove;
    }

    public void setyMove(float yMove) {
        this.yMove = yMove;
    }

}
