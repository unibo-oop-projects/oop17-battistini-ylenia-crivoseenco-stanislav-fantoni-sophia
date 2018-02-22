
package bzzbomber.controller;

import java.awt.event.KeyListener;

/**
 *
 */
public interface KeyObserver extends KeyListener {

    /**
     * 
     */
    void update();

    /**
     * @return boolean
     */
    boolean isStartButtonPressed();

    /**
     * @return boolean
     */
    boolean isUp();

    /**
     * @return boolean
     */
    boolean isDown();

    /**
     * @return boolean
     */
    boolean isLeft();

    /**
     * @return boolean
     */
    boolean isRight();

}
