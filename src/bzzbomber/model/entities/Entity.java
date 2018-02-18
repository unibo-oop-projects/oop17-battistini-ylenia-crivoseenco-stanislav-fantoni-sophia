
package bzzbomber.model.entities;

import java.awt.Graphics;
import java.awt.Rectangle;

import bzzbomber.game.Game;
import bzzbomber.game.states.GlobalManager;
import bzzbomber.model.utilities.Position;

/**
 *
 */
public abstract class Entity {

    /**
     * 
     */
    protected Position<Float> position;
    protected int width, height;
    protected Rectangle hitBox;
    protected Game game;

    /**
     * @param p position
     * @param w width
     * @param h height
     */
    public Entity(final Position<Float> p, final int w, final int h) {
        this.position = p;
        this.width = w;
        this.height = h;
        this.game = GlobalManager.getCurrentGame();

        this.hitBox = new Rectangle(0, 0, this.width, this.height);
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
