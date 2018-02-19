
package bzzbomber.controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 *
 */
public class KeyManager implements KeyListener {

    private boolean[] keys;
    public boolean up, down, left, right;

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
