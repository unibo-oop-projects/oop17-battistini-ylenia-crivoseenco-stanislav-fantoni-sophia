
package bzzbomber.model.entities;

import bzzbomber.model.GameWorld;
import bzzbomber.model.utilities.Position;
import bzzbomber.model.utilities.PositionFloatImpl;
import bzzbomber.view.Tile;

/**
 *
 */
public abstract class LivingCreature extends Entity {

    public static final int DEFAULT_CREATURE_WIDTH = Tile.WIDTH;
    public static final int DEFAULT_CREATURE_HEIGHT = Tile.HEIGHT;

    protected int health;
    protected float speed;
    protected boolean alive;
    protected float xMove;
    protected float yMove;

    /**
     * @param gw game world
     * @param p position
     * @param w width
     * @param h height
     * @param t tile
     * @param hp healt point
     * @param speed speed
     */
    public LivingCreature(
                            final GameWorld gw, 
                            final Position<Number> p, 
                            final int w, 
                            final int h, 
                            final Tile t,
                            final int hp,
                            final float speed
            ) {
        super(gw, p, w, h, t);
        this.health = hp;
        this.speed = speed;
        this.alive = true;
        this.xMove = 0;
        this.yMove = 0;
    }

    /**
     * 
     */
    public void move() {
        if (!isCollidedWithEntity(new PositionFloatImpl(this.xMove, 0f))) {
            this.moveX();
        }
        if (!isCollidedWithEntity(new PositionFloatImpl(0f, this.yMove))) {
            this.moveY();
        }

    }

    /**
     * 
     */
    public void moveX() {
        // Moving Right
        if (this.xMove > 0) {
            // Checking collision before moving

            // Upper right corner of the hitBox
            final float tmpX = (int) (this.getPosition().getX().floatValue() + this.xMove + hitBox.x + hitBox.width) / Tile.WIDTH;
            final float tmpYURC = (int) (this.getPosition().getY().floatValue() + hitBox.y) / Tile.HEIGHT;
            final Position<Number> tmpPURC = new PositionFloatImpl(tmpX, tmpYURC);

            // Lower right corner of the hitBox
            final float tmpYLRC = (int) (this.getPosition().getY().floatValue() + hitBox.y + hitBox.height) / Tile.HEIGHT;
            final Position<Number> tmpPLRC = new PositionFloatImpl(tmpX, tmpYLRC);

            if (!isColliedWithTile(tmpPURC) && !isColliedWithTile(tmpPLRC)) {
                this.getPosition().setX(this.getPosition().getX().floatValue() + this.xMove);
            } else {
                this.getPosition().setX(tmpX * Tile.WIDTH - hitBox.x - hitBox.width - 1);
            }

        // Moving Left
        } else if (this.xMove < 0) {
            // Upper left corner of the hitBox
            final float tmpX = (int) (this.getPosition().getX().floatValue() + this.xMove + hitBox.x) / Tile.WIDTH;
            final float tmpYULC = (int) (this.getPosition().getY().floatValue() + hitBox.y) / Tile.HEIGHT;
            final Position<Number> tmpPULC = new PositionFloatImpl(tmpX, tmpYULC);

            // Lower left corner of the hitBox
            final float tmpYLLC = (int) (this.getPosition().getY().floatValue() + hitBox.y + hitBox.height) / Tile.HEIGHT;
            final Position<Number> tmpPLLC = new PositionFloatImpl(tmpX, tmpYLLC);

            if (!isColliedWithTile(tmpPULC) && !isColliedWithTile(tmpPLLC)) {
                this.getPosition().setX(this.getPosition().getX().floatValue() + this.xMove);
            } else {
                this.getPosition().setX(tmpX * Tile.WIDTH + Tile.WIDTH - hitBox.x);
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
            final float tmpY = (int) (this.getPosition().getY().floatValue() + this.yMove + hitBox.y) / Tile.HEIGHT;
            final float tmpXURC = (int) (this.getPosition().getX().floatValue() + hitBox.x + hitBox.width) / Tile.WIDTH;
            final Position<Number> tmpPURC = new PositionFloatImpl(tmpXURC, tmpY);

            // Upper left corner of the hitBox
            final float tmpXULC = (int) (this.getPosition().getX().floatValue() + hitBox.x) / Tile.WIDTH;
            final Position<Number> tmpPLRC = new PositionFloatImpl(tmpXULC, tmpY);

            if (!isColliedWithTile(tmpPURC) && !isColliedWithTile(tmpPLRC)) {
                this.getPosition().setY(this.getPosition().getY().floatValue() + this.yMove);
            } else {
                this.getPosition().setY(tmpY * Tile.HEIGHT + Tile.HEIGHT - hitBox.y);
            }

        // Moving Down
        } else if (this.yMove > 0) {
            // Lower right corner of the hitBox
            final float tmpY = (int) (this.getPosition().getY().floatValue() + this.yMove + hitBox.y + hitBox.height) / Tile.HEIGHT;
            final float tmpXLRC = (int) (this.getPosition().getX().floatValue() + hitBox.x + hitBox.width) / Tile.WIDTH;
            final Position<Number> tmpPLRC = new PositionFloatImpl(tmpXLRC, tmpY);

            // Lower left corner of the hitBox
            final float tmpXLLC = (int) (this.getPosition().getX().floatValue() + hitBox.x) / Tile.WIDTH;
            final Position<Number> tmpPLLC = new PositionFloatImpl(tmpXLLC, tmpY);
            if (!isColliedWithTile(tmpPLRC) && !isColliedWithTile(tmpPLLC)) {
                this.getPosition().setY(this.getPosition().getY().floatValue() + this.yMove);
            } else {
                this.getPosition().setY(tmpY * Tile.HEIGHT - hitBox.y - hitBox.height - 1);
            }
        }

    }

    /**
     * @param p position
     * @return bool
     */
    protected boolean isColliedWithTile(final Position<Number> p) {
        return false;
//        return this.gameWorld.getGameMap()
//                            .getTile(p)
//                            .getTileType()
//                            .equals(TileType.NONWALKABLE);
    }

    /**
     * @return health
     */
    public int getHealth() {
        return health;
    }

    /**
     * @param health health
     */
    public void setHealth(final int health) {
        this.health = health;
    }

    /**
     * @return speed
     */
    public float getSpeed() {
        return speed;
    }

    /**
     * @param speed speed
     */
    public void setSpeed(final float speed) {
        this.speed = speed;
    }

    /**
     * @return alive
     */
    public boolean isAlive() {
        return alive;
    }

    /**
     * @param alive 
     */
    public void setAlive(final boolean alive) {
        this.alive = alive;
    }

    /**
     * @return xMove
     */
    public float getxMove() {
        return xMove;
    }

    /**
     * @param xMove xMove
     */
    public void setxMove(final float xMove) {
        this.xMove = xMove;
    }

    /**
     * @return yMove
     */
    public float getyMove() {
        return yMove;
    }

    /**
     * @param yMove yMove
     */
    public void setyMove(final float yMove) {
        this.yMove = yMove;
    }

}
