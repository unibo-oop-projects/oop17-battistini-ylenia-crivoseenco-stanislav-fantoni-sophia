
package bzzbomber.controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 *
 */
public class KeyManager implements KeyListener {

    // This is an alpha version of the keyManager
    private boolean[] keys;
    public boolean up;
    public boolean down;
    public boolean left;
    public boolean right;
    public boolean start;

    /**
     * 
     */
    public KeyManager() {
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
        start = keys[KeyEvent.VK_P];
    }

    /**
     * @return tab tab is pressed
     */
    public boolean isStartButtonPressed() {
        return this.start;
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

}
