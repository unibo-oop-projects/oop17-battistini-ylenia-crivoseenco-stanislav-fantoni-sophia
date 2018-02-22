
package bzzbomber.controller;

import java.awt.event.KeyEvent;

/**
 *
 */
public class MenuKeyObserver implements KeyObserver {

    private boolean start;
    /**
     * 
     */
    public MenuKeyObserver() {
        this.start = false;
    }

    /**
     * 
     */
    public void update() {

    }

    @Override
    public void keyTyped(final KeyEvent e) {
        // Nothing to do here
    }

    @Override
    public void keyPressed(final KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_P) {
            this.start = true;
        }
    }

    @Override
    public void keyReleased(final KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_P) {
            this.start = false;
        }
    }

    @Override
    public boolean isStartButtonPressed() {
        return this.start;
    }

    @Override
    public boolean isUp() {
        return false;
    }

    @Override
    public boolean isDown() {
        return false;
    }

    @Override
    public boolean isLeft() {
        return false;
    }

    @Override
    public boolean isRight() {
        return false;
    }
}
