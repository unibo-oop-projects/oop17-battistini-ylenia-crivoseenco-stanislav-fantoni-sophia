
package bzzbomber.controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import bzzbomber.model.Looper;
import bzzbomber.model.Model;
import bzzbomber.view.View;

/**
 *
 */
public class Controller implements KeyListener {

    private static final int RANGE_KEYS = 256;

    private final View view;
    private final Model model;
    private final Looper looper;

    private boolean[] keys;
    private boolean up;
    private boolean down;
    private boolean left;
    private boolean right;

    /**
     * @param v view
     * @param m model
     */
    public Controller(final View v, final Model m) {
        this.view = v;
        this.model = m;
        this.model.addObserver(view);
        this.looper = new Looper(this);

        this.keys = new boolean[RANGE_KEYS];
    }

    /**
     * 
     */
    public void start() {
        this.looper.start();
        this.view.addKeyListener(this);
    }

    /**
     * 
     */
    public void updateFrame() {
        this.up = keys[KeyEvent.VK_W];
        this.down = keys[KeyEvent.VK_S];
        this.left = keys[KeyEvent.VK_A];
        this.right = keys[KeyEvent.VK_D];

        if (this.up) {
            this.model.moveUp();
        }
        if (this.down) {
            this.model.moveDown();
        }
        if (this.left) {
            this.model.moveLeft();
        }
        if (this.right) {
            this.model.moveRight();
        }
    }

    /**
     * 
     */
    public void secPassed() {
        this.model.secPassed();
    }

    @Override
    public void keyTyped(final KeyEvent e) { }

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
