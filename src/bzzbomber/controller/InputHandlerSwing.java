package bzzbomber.controller;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import bzzbomber.utilities.Input;
import java.awt.event.KeyEvent;

/**
 * This class is responsible for manage the inputs of the user.
 * 
 * @author enricognagnarella
 */
public final class InputHandlerSwing {

    private static final InputHandlerSwing INPUTHANDLER = new InputHandlerSwing();

    private boolean w = false;
    private boolean s = false;
    private boolean a = false;
    private boolean d = false;
    private boolean space = false;

    private InputHandlerSwing() {
    };

    /**
     * Getter of the singleton.
     * 
     * @return The singleton instance of this class.
     */
    public static InputHandlerSwing getInputHandler() {
        return InputHandlerSwing.INPUTHANDLER;
    }

    /**
     * Getter of the current inputs. This method must be called every frame.
     * 
     * @return A list of the current inputs (an immutable copy of internal list of input).
     * 
     *TODO: CONTROLLARE CHE LA COPIA IMMUTABILE NON RALLENTI TROPPO L'ESECUZIONE
     */
    List<Input> getList() {
        final List<Input> defensiveList = new LinkedList<>();
        if (this.w) {
            defensiveList.add(Input.W);
        }
        if (this.s) {
            defensiveList.add(Input.S);
        }
        if (this.a) {
            defensiveList.add(Input.A);
        }
        if (this.d) {
            defensiveList.add(Input.D);
        }
        if (this.space) {
            defensiveList.add(Input.SPACE);
        }
        return Collections.unmodifiableList(defensiveList);
    }

    /**
     * This method empties the list of the input. It must be called every time a
     * new game is started to be sure that there are no inputs in memory from the
     * previous game.
     * 
     */
    void emptyList() {
        this.w = false;
        this.s = false;
        this.a = false;
        this.d = false;
        this.space = false;
    }

    /**
     * This method is called when a key is pressed.
     * 
     * @param code
     *            The KeyEvent of the pressed key
     */
    void press(final KeyEvent code) {
        this.process(code, true);
    }

    /**
     * This method is called when a key is released.
     * 
     * @param code
     *            The KeyEvent of the released key.
     */
    void release(final KeyEvent code) {
        this.process(code, false);
    }

    /**
     * Private method. It can change the status of a key.
     * 
     * @param code
     *            The KeyEvent of the key pressed by the user.
     * @param action
     *            The current status of the key
     */
    private void process(final KeyEvent code, final boolean action) {
        if (code.getKeyCode() == KeyEvent.VK_W || code.getKeyCode() == KeyEvent.VK_UP) {
            this.w = action;
        } else if (code.getKeyCode() == KeyEvent.VK_A || code.getKeyCode() == KeyEvent.VK_LEFT) {
            this.a = action;
        } else if (code.getKeyCode() == KeyEvent.VK_S || code.getKeyCode() == KeyEvent.VK_DOWN) {
            this.s = action;
        } else if (code.getKeyCode() == KeyEvent.VK_D || code.getKeyCode() == KeyEvent.VK_RIGHT) {
            this.d = action;
        } else if (code.getKeyCode() == KeyEvent.VK_SPACE) {
            this.space = action;
        }

    }

}
