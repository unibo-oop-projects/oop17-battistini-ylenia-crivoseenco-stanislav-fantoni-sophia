
package bzzbomber.model;

import java.awt.Graphics2D;

/**
 *
 */
public interface State {
    /**
     * 
     */
    void init();

    /**
     * 
     */
    void update();

    /**
     * @param g 
     */
    void draw(Graphics2D g);

    /**
     * 
     */
    void handleInput();
}
