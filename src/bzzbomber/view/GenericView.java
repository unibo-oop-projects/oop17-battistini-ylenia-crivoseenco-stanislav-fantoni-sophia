package bzzbomber.view;

import java.awt.event.KeyListener;

/**
 *
 */
public interface GenericView {

    /**
     * Needs to call every time somebody wants a view appear on the screen.
     */
    void show();

    /**
     * In case something in a view has to be drawn multiple times.
     */
    void draw();

    /**
     * @param l key listener
     */
    void addKeyListener(KeyListener l);

}
