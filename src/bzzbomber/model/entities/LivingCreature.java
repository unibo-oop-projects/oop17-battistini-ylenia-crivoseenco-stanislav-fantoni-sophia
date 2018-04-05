
package bzzbomber.model.entities;

import java.awt.Point;
import java.awt.geom.Point2D;

import bzzbomber.model.Model;
import bzzbomber.view.TileType;
import bzzbomber.view.gamefield.Tile;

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
     * @param m
     *            game world
     * @param p
     *            position
     * @param w
     *            width
     * @param h
     *            height
     * @param t
     *            tile
     * @param hp
     *            healt point
     * @param speed
     *            speed
     */
    public LivingCreature(final Model m, final Point2D p, final int w, final int h, final Tile t, final int hp,
            final float speed) {
        super(m, p, w, h, t);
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
        if (!isCollidedWithEntity(new Point2D.Float(this.xMove, 0f))) {
            this.moveX();
        }
        if (!isCollidedWithEntity(new Point2D.Float(0f, this.yMove))) {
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
            final float tmpX = (int) (this.getPosition().getX() + this.xMove + hitBox.x + hitBox.width) / Tile.WIDTH;
            final float tmpYURC = (int) (this.getPosition().getY() + hitBox.y) / Tile.HEIGHT;
            final Point tmpPURC = new Point((int) tmpX, (int) tmpYURC);

            // Lower right corner of the hitBox
            final float tmpYLRC = (int) (this.getPosition().getY() + hitBox.y + hitBox.height) / Tile.HEIGHT;
            final Point tmpPLRC = new Point((int) tmpX, (int) tmpYLRC);

            if (!isColliedWithTile(tmpPURC) && !isColliedWithTile(tmpPLRC)) {
                this.getPosition().setLocation(
                        new Point2D.Double(this.getPosition().getX() + this.xMove, this.getPosition().getY()));
            } else {
                this.getPosition().setLocation(
                        new Point2D.Double(tmpX * Tile.WIDTH - hitBox.x - hitBox.width - 1, this.getPosition().getY()));
            }

            // Moving Left
        } else if (this.xMove < 0) {
            // Upper left corner of the hitBox
            final float tmpX = (int) (this.getPosition().getX() + this.xMove + hitBox.x) / Tile.WIDTH;
            final float tmpYULC = (int) (this.getPosition().getY() + hitBox.y) / Tile.HEIGHT;
            final Point tmpPULC = new Point((int) tmpX, (int) tmpYULC);

            // Lower left corner of the hitBox
            final float tmpYLLC = (int) (this.getPosition().getY() + hitBox.y + hitBox.height) / Tile.HEIGHT;
            final Point tmpPLLC = new Point((int) tmpX, (int) tmpYLLC);

            if (!isColliedWithTile(tmpPULC) && !isColliedWithTile(tmpPLLC)) {
                this.getPosition().setLocation(
                        new Point2D.Double(this.getPosition().getX() + this.xMove, this.getPosition().getY()));
            } else {
                this.getPosition().setLocation(
                        new Point2D.Double(tmpX * Tile.WIDTH + Tile.WIDTH - hitBox.x, this.getPosition().getY()));
            }
        }
        this.xMove = 0;
    }

    /**
     * 
     */
    public void moveY() {
        // Moving Up
        if (this.yMove < 0) {
            // Checking collision before moving

            // Upper right corner of the hitBox
            final float tmpY = (int) (this.getPosition().getY() + this.yMove + hitBox.y) / Tile.HEIGHT;
            final float tmpXURC = (int) (this.getPosition().getX() + hitBox.x + hitBox.width) / Tile.WIDTH;
            final Point tmpPURC = new Point((int) tmpXURC, (int) tmpY);

            // Upper left corner of the hitBox
            final float tmpXULC = (int) (this.getPosition().getX() + hitBox.x) / Tile.WIDTH;
            final Point tmpPLRC = new Point((int) tmpXULC, (int) tmpY);

            if (!isColliedWithTile(tmpPURC) && !isColliedWithTile(tmpPLRC)) {
                this.getPosition().setLocation(
                        new Point2D.Double(this.getPosition().getX(), this.getPosition().getY() + this.yMove));
            } else {
                this.getPosition().setLocation(
                        new Point2D.Double(this.getPosition().getX(), tmpY * Tile.HEIGHT + Tile.HEIGHT - hitBox.y));
            }

            // Moving Down
        } else if (this.yMove > 0) {
            // Lower right corner of the hitBox
            final float tmpY = (int) (this.getPosition().getY() + this.yMove + hitBox.y + hitBox.height) / Tile.HEIGHT;
            final float tmpXLRC = (int) (this.getPosition().getX() + hitBox.x + hitBox.width) / Tile.WIDTH;
            final Point tmpPLRC = new Point((int) tmpXLRC, (int) tmpY);

            // Lower left corner of the hitBox
            final float tmpXLLC = (int) (this.getPosition().getX() + hitBox.x) / Tile.WIDTH;
            final Point tmpPLLC = new Point((int) tmpXLLC, (int) tmpY);
            if (!isColliedWithTile(tmpPLRC) && !isColliedWithTile(tmpPLLC)) {
                this.getPosition().setLocation(
                        new Point2D.Double(this.getPosition().getX(), this.getPosition().getY() + this.yMove));
            } else {
                this.getPosition().setLocation(new Point2D.Double(this.getPosition().getX(),
                        tmpY * Tile.HEIGHT - hitBox.y - hitBox.height - 1));
            }
        }

        this.yMove = 0;

    }

    /**
     * @param p
     *            position
     * @return bool
     */
    protected boolean isColliedWithTile(final Point2D p) {
        final int cell = this.gameWorld.getGameMap().getCurrentLevel().getGameMap()[(int) p.getY()][(int) p.getX()];
        return cell == TileType.NONWALKABLE.getNumVal();
    }

    /**
     * @return health
     */
    public int getHealth() {
        return health;
    }

    /**
     * @param health
     *            health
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
     * @param speed
     *            speed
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
     * @param xMove
     *            xMove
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
     * @param yMove
     *            yMove
     */
    public void setyMove(final float yMove) {
        this.yMove = yMove;
    }

}