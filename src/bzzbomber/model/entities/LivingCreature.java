
package bzzbomber.model.entities;

import bzzbomber.game.states.GlobalManager;
import bzzbomber.model.utilities.Position;
import bzzbomber.model.utilities.PositionFloatImpl;
import bzzbomber.model.utilities.PositionIntImpl;
import bzzbomber.view.TileImpl;
import bzzbomber.view.TileType;

/**
 *
 */
public abstract class LivingCreature extends Entity {

    public static final int DEFAULT_HP = 100;
    public static final float DEFAULT_SPEED = 3.0f;
    public static final int DEFAULT_CREATURE_WIDTH = TileImpl.WIDTH;
    public static final int DEFAULT_CREATURE_HEIGHT = TileImpl.HEIGHT;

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

    /**
     * 
     */
    public void move() {
        this.moveX();
        this.moveY();
    }

    /**
     * 
     */
    public void moveX() {
        // Moving Right
        if (this.xMove > 0) {
            // Checking collision before moving

            // Upper right corner of the hitBox
            float tmpX = (int) (this.getPosition().getX() + this.xMove + hitBox.x + hitBox.width) / TileImpl.WIDTH;
            float tmpYURC = (int) (this.getPosition().getY() + hitBox.y) / TileImpl.HEIGHT;
            Position<Number> tmpPURC = new PositionFloatImpl(tmpX, tmpYURC);

            // Lower right corner of the hitBox
            float tmpYLRC = (int) (this.getPosition().getY() + hitBox.y + hitBox.height) / TileImpl.HEIGHT;
            Position<Number> tmpPLRC = new PositionFloatImpl(tmpX, tmpYLRC);

            if (!isColliedWithTile(tmpPURC) && !isColliedWithTile(tmpPLRC)) {
                this.getPosition().setX(this.getPosition().getX() + this.xMove);
            } else {
                this.getPosition().setX(tmpX * TileImpl.WIDTH - hitBox.x - hitBox.width - 1);
            }

        // Moving Left
        } else if (this.xMove < 0) {
            // Upper left corner of the hitBox
            float tmpX = (int) (this.getPosition().getX() + this.xMove + hitBox.x) / TileImpl.WIDTH;
            float tmpYULC = (int) (this.getPosition().getY() + hitBox.y) / TileImpl.HEIGHT;
            Position<Number> tmpPULC = new PositionFloatImpl(tmpX, tmpYULC);

            // Lower left corner of the hitBox
            float tmpYLLC = (int) (this.getPosition().getY() + hitBox.y + hitBox.height) / TileImpl.HEIGHT;
            Position<Number> tmpPLLC = new PositionFloatImpl(tmpX, tmpYLLC);

            if (!isColliedWithTile(tmpPULC) && !isColliedWithTile(tmpPLLC)) {
                this.getPosition().setX(this.getPosition().getX() + this.xMove);
            } else {
                this.getPosition().setX(tmpX * TileImpl.WIDTH + TileImpl.WIDTH - hitBox.x);
            }
        }
    }

    /**
     * 
     */
    public void moveY() {
        // Moving Up
        if (this.yMove < 0) {
            // Checking collision before moving

            // Upper right corner of the hitBox
            float tmpY = (int) (this.getPosition().getY() + this.yMove + hitBox.y) / TileImpl.HEIGHT;
            float tmpXURC = (int) (this.getPosition().getX() + hitBox.x + hitBox.width) / TileImpl.WIDTH;
            Position<Number> tmpPURC = new PositionFloatImpl(tmpXURC, tmpY);

            // Upper left corner of the hitBox
            float tmpXULC = (int) (this.getPosition().getX() + hitBox.x) / TileImpl.WIDTH;
            Position<Number> tmpPLRC = new PositionFloatImpl(tmpXULC, tmpY);

            if (!isColliedWithTile(tmpPURC) && !isColliedWithTile(tmpPLRC)) {
                this.getPosition().setY(this.getPosition().getY() + this.yMove);
            } else {
                this.getPosition().setY(tmpY * TileImpl.HEIGHT + TileImpl.HEIGHT - hitBox.y);
            }

        // Moving Down
        } else if (this.yMove > 0) {
            // Lower right corner of the hitBox
            float tmpY = (int) (this.getPosition().getY() + this.yMove + hitBox.y + hitBox.height) / TileImpl.HEIGHT;
            float tmpXLRC = (int) (this.getPosition().getX() + hitBox.x + hitBox.width) / TileImpl.WIDTH;
            Position<Number> tmpPLRC = new PositionFloatImpl(tmpXLRC, tmpY);

            // Lower left corner of the hitBox
            float tmpXLLC = (int) (this.getPosition().getX() + hitBox.x) / TileImpl.WIDTH;
            Position<Number> tmpPLLC = new PositionFloatImpl(tmpXLLC, tmpY);
            if (!isColliedWithTile(tmpPLRC) && !isColliedWithTile(tmpPLLC)) {
                this.getPosition().setY(this.getPosition().getY() + this.yMove);
            } else {
                this.getPosition().setY(tmpY * TileImpl.HEIGHT - hitBox.y - hitBox.height - 1);
            }
        }

    }

    /**
     * @param p position
     * @return bool
     */
    protected boolean isColliedWithTile(final Position<Number> p) {
        return GlobalManager.getCurrentWorld()
                            .getGameMap()
                            .getTile(p)
                            .getTileType()
                            .equals(TileType.NONWALKABLE);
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
