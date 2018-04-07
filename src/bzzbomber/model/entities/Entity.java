
package bzzbomber.model.entities;

import java.awt.Rectangle;
import java.awt.geom.Point2D;

import bzzbomber.model.Model;
import bzzbomber.view.gamefield.Tile;

/**
 *
 */
public abstract class Entity {

    protected Point2D position;
    protected int width;
    protected int height;
    protected Rectangle hitBox;
    protected Tile tile;
    protected Model gameWorld;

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
     */
    public Entity(final Model m, final Point2D p, final int w, final int h, final Tile t) {
        this.gameWorld = m;
        this.position = p;
        this.width = w;
        this.height = h;
        this.tile = t;

        this.hitBox = new Rectangle(0, 0, this.width, this.height);
    }

    /**
     * 
     */
    public abstract void update();

    /**
     * @return position
     */
    public Point2D getPosition() {
        return position;
    }

    /**
     * @param pOffset
     *            position offset
     * @return whether the entities in the world are colliding with the given
     *         position
     */
    public boolean isCollidedWithEntity(final Point2D pOffset) {
        // This collision logic part has to be done in a functional way which isn't
        // working below this code
//        for (final Entity e : this.gameWorld.getEntities()) {
//            if (e.equals(this)) {
//                continue;
//            }
//            if (e.getHitboxBounds(new Point2D.Float(0f, 0f)).intersects(this.getHitboxBounds(pOffset))) {
//                return true;
//            }
//        }
        return false;
        // return this.gameWorld.
        // .getEntityManager()
        // .getWorldEntities()
        // .stream()
        // .filter(isNotThisEntity(this))
        // .filter(isIntersected(pOffset))
        // .collect(Collectors.<Entity>toList())
        // .isEmpty();
    }

    // private Predicate<Entity> isNotThisEntity(final Object obj) {
    // return e -> e.equals(obj);
    // }
    //
    // private Predicate<Entity> isIntersected(final Position<Number> pOffset) {
    // return e -> e.getHitboxBounds(new PositionFloatImpl(0f,
    // 0f)).intersects(this.getHitboxBounds(pOffset));
    // }

    /**
     * @param pOffset
     *            position offset
     * @return area of the hitBox
     */
    public Rectangle getHitboxBounds(final Point2D pOffset) {
        return new Rectangle((int) (this.position.getX() + hitBox.x + pOffset.getX()),
                (int) (this.position.getY() + hitBox.y + pOffset.getY()), hitBox.width,
                hitBox.height);
    }

    /**
     * @param position
     *            position
     */
    public void setPosition(final Point2D position) {
        this.position = position;
    }

    /**
     * @return hitbox
     */
    public Rectangle getHitBox() {
        return hitBox;
    }

    /**
     * @return tile
     */
    public Tile getTile() {
        return tile;
    }

    /**
     * @return width
     */
    public int getWidth() {
        return width;
    }

    /**
     * @param width
     *            width
     */
    public void setWidth(final int width) {
        this.width = width;
    }

    /**
     * @return height
     */
    public int getHeight() {
        return height;
    }

    /**
     * @param height
     *            height
     */
    public void setHeight(final int height) {
        this.height = height;
    }

}