package bzzbomber.view.utilities;

import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JFrame;

/**
 * Interface of Factory for the useful element in view part of game.
 * 
 * @author ylenia battistini enrico gnagnarella
 *
 */
public interface GUIFactory {

    /**
     * Create a basic frame with our setting.
     * 
     * @return The frame.
     */
    JFrame createBasicFrame();

    /**
     * Create a @JButton with an @Icon and text.
     * 
     * @param image
     *            The path of the resources to load.
     * @param namebutton
     *            The @String of text.
     * @return The button.
     */

    JButton createColoredNameImageButton(String image, String namebutton, Color foreground, Color background);

    /**
     * Create a @JButton with an @Icon .
     * 
     * @param image
     *            The path of the resources to load.
     * @param width
     *            The width of the button.
     * @param height
     *            The height of the button.
     * @return The button.
     */
    JButton createImageButton(String image, int width, int height);

    /**
     * Create a @JButton with "back to menu" text.
     * 
     * @return The button.
     */
    JButton createBackButton();

}
