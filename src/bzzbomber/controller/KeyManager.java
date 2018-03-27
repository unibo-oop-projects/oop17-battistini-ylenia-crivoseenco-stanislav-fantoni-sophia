package bzzbomber.controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import bzzbomber.model.utilities.Input;

/**
 * This class is responsible for manage the inputs of the user. This class use
 * the pattern SINGLETON, for create only one instance of this class.
 * 
 * @author enricognagnarella
 */

public final class KeyManager implements KeyListener {

    private static final KeyManager KEYMANAGER = new KeyManager();

    private boolean up;
    private boolean down;
    private boolean left;
    private boolean right;
    private boolean space;
    private List<Input> inputList;

    /**
     * At the moment when this class is instanced, the list of command was set such
     * as an empty list.
     */
    private KeyManager() {
        this.inputList = new LinkedList<>();

    }

    /**
     * Getter of the singleton.
     * 
     * @return The singleton instance of this class.
     */
    public static KeyManager getKeyManager() {
        return KeyManager.KEYMANAGER;
    }

    /**
     * This method is used in a game looper in the class @Game, for update the list
     * of input.
     * 
     */
    public void update() {
        if (this.up) {
            this.inputList.add(Input.UP);
        }
        if (this.down) {
            this.inputList.add(Input.DOWN);
        }
        if (this.left) {
            this.inputList.add(Input.LEFT);
        }
        if (this.right) {
            this.inputList.add(Input.RIGHT);
        }
        if (this.space) {
            this.inputList.add(Input.SPACE);
        }
    }

    /**
     * This method is not used in my case, so it's not implemented.
     * 
     * @param e
     *            The KeyEvent of the pressed key
     */
    @Override
    public void keyTyped(final KeyEvent e) {
    }

    /**
     * This method is called when a key is pressed.
     * 
     * @param e
     *            The KeyEvent of the pressed key
     */
    @Override
    public void keyPressed(final KeyEvent e) {
        this.process(e, true);
        System.out.println("Key " + KeyEvent.getKeyText(e.getKeyCode()) + " has been pressed");
    }

    /**
     * This method is called when a key is released.
     * 
     * @param e
     *            The KeyEvent of the released key.
     */
    @Override
    public void keyReleased(final KeyEvent e) {
        this.process(e, false);
    }

    /**
     * Getter of the current inputs. This method must be called every frame.
     * 
     * @return A list of the current inputs (a defensive copy).
     * 
     */
    public List<Input> getList() {
        return Collections.unmodifiableList(this.inputList);
    }

    /**
     * This method empties the list of the input. It must be called every time a new
     * game is started to be sure that there are no inputs in memory from the
     * previous game.
     * 
     */
    void emptyList() {
        this.up = false;
        this.down = false;
        this.left = false;
        this.right = false;
        this.space = false;
        this.inputList = new LinkedList<>();
    }

    /**
     * Private method. It can change the status of a key.
     * 
     * @param code
     *            The KeyCode of the key pressed by the user.
     * @param action
     *            The current status of the key
     */
    private void process(final KeyEvent code, final boolean action) {
        if (code.getKeyCode() == KeyEvent.VK_W || code.getKeyCode() == KeyEvent.VK_UP) {
            this.up = action;
        } else if (code.getKeyCode() == KeyEvent.VK_A || code.getKeyCode() == KeyEvent.VK_LEFT) {
            this.left = action;
        } else if (code.getKeyCode() == KeyEvent.VK_S || code.getKeyCode() == KeyEvent.VK_DOWN) {
            this.down = action;
        } else if (code.getKeyCode() == KeyEvent.VK_D || code.getKeyCode() == KeyEvent.VK_RIGHT) {
            this.right = action;
        } else if (code.getKeyCode() == KeyEvent.VK_SPACE) {
            this.space = action;
        }
    }

}
