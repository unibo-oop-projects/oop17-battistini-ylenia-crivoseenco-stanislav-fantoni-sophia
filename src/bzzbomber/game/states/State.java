
package bzzbomber.game.states;

import java.awt.Graphics;

/**
 *
 */
public abstract class State {

    /**
     * 
     */
    protected GlobalManager stateMng;

    /**
     * 
     */
    public abstract void initState();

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
