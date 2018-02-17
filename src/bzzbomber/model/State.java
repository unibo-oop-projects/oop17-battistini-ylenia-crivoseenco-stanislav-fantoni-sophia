
package bzzbomber.model;

import java.awt.Graphics;

/**
 *
 */
public abstract class State {

    /**
     * 
     */
    protected StateManager stateMng = new StateManager();

    /**
     * 
     */
    public abstract void init();

    /**
     * 
     */
    public abstract void update();

    /**
     * @param g 
     */
    public abstract void draw(Graphics g);

    /**
     * 
     */
    public abstract void handleInput();
}
