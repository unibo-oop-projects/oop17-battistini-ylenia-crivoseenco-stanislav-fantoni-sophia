
package bzzbomber.model.entities;

import java.awt.Rectangle;

import bzzbomber.model.Model;
import bzzbomber.model.utilities.Position;
import bzzbomber.model.utilities.PositionFloatImpl;
import bzzbomber.view.gamefield.Tile;

/**
 *
 */
public abstract class Entity {

    protected Position<Number> position;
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
    public Entity(final Model m, final Position<Number> p, final int w, final int h, final Tile t) {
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
    public Position<Number> getPosition() {
        return position;
    }

    /**
     * @param pOffset
     *            position offset
     * @return whether the entities in the world are colliding with the given
     *         position
     */
    public boolean isCollidedWithEntity(final Position<Number> pOffset) {
        // This collision logic part has to be done in a functional way which isn't
        // working below this code
        for (final Entity e : this.gameWorld.getEntities()) {
            if (e.equals(this)) {
                continue;
            }
            if (e.getHitboxBounds(new PositionFloatImpl(0f, 0f)).intersects(this.getHitboxBounds(pOffset))) {
                return true;
            }
        }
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
    public Rectangle getHitboxBounds(final Position<Number> pOffset) {
        return new Rectangle((int) (this.position.getX().floatValue() + hitBox.x + pOffset.getX().floatValue()),
                (int) (this.position.getY().floatValue() + hitBox.y + pOffset.getY().floatValue()), hitBox.width,
                hitBox.height);
    }

    /**
     * @param position
     *            position
     */
    public void setPosition(final Position<Number> position) {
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
