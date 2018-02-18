
package bzzbomber.model;

import java.awt.Graphics;

import bzzbomber.model.utilities.Position;

/**
 *
 */
public abstract class Entity {

    /**
     * 
     */
    protected Position position;
    protected int width, height;

    /**
     * @param p position
     * @param w width
     * @param h height
     */
    public Entity(final Position p, final int w, final int h) {
        this.position = p;
        this.width = w;
        this.height = h;
    }

    /**
     * 
     */
    public abstract void update();

    /**
     * @param g the "brush"
     */
    public abstract void draw(Graphics g);

    public Position<Float> getPosition() {
        return position;
    }

    public void setPosition(Position<Float> position) {
        this.position = position;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }


}
