
package bzzbomber.controller;

import java.awt.event.KeyEvent;

/**
 *
 */
public class GameKeyObserver implements KeyObserver {

 // This is an alpha version of the keyManager
    private boolean[] keys;
    private boolean up;
    private boolean down;
    private boolean left;
    private boolean right;
    private boolean p;

    /**
     * 
     */
    public GameKeyObserver() {
        this.keys = new boolean[256];
    }

    /**
     * 
     */
    public void update() {
        up = keys[KeyEvent.VK_W];
        down = keys[KeyEvent.VK_S];
        left = keys[KeyEvent.VK_A];
        right = keys[KeyEvent.VK_D];
        p = keys[KeyEvent.VK_P];
    }

    /**
     * @return tab tab is pressed
     */
    public boolean isStartButtonPressed() {
        return this.p;
    }

    @Override
    public void keyTyped(final KeyEvent e) {
        // Nothing to do here
    }

    @Override
    public void keyPressed(final KeyEvent e) {
        keys[e.getKeyCode()] = true;
        System.out.println("Key " + KeyEvent.getKeyText(e.getKeyCode()) + " has been pressed");
    }

    @Override
    public void keyReleased(final KeyEvent e) {
        keys[e.getKeyCode()] = false;
    }

    @Override
    public boolean isUp() {
        return this.up;
    }

    @Override
    public boolean isDown() {
        return this.down;
    }

    @Override
    public boolean isLeft() {
        return this.left;
    }

    @Override
    public boolean isRight() {
        return this.right;
    }
}
