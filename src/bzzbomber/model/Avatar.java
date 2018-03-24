package bzzbomber.model;

import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.ImageIcon;

/**
 * This class implements an model of object Avatar.
 * 
 * @author enricognagnarella
 *
 */
public class Avatar {

    /// TODO: controllare che una assegnamento del genere ad una costante si possa
    /// fare, cioè usando toolkit.gettoolkit per adattarsi alle immagini di schermo

    private static final int HEIGHTIMAGE = (int) (Toolkit.getDefaultToolkit().getScreenSize().getHeight() * 0.33); // in
                                                                                                                   // pixel
                                                                                                                   // 250
    private static final int WIDTHIMAGE = (int) (Toolkit.getDefaultToolkit().getScreenSize().getWidth() * 0.18); // in
                                                                                                                 // pixel
                                                                                                                 // 200

    private final ImageIcon card;
    private final String name;

    /**
     * This is the constructor of the class @Avatar .
     * 
     * @param image
     *            The path of the resources to draw in the graphic interface.
     * @param name
     *            The name of the @BzzBomber .
     */
    
    
    public Avatar(final String image, final String name) {
        this.card = new ImageIcon(image);
        Image scaledImage = this.card.getImage().getScaledInstance(WIDTHIMAGE, HEIGHTIMAGE, Image.SCALE_DEFAULT);
        this.card.setImage(scaledImage);
        this.name = name;
    }

    /**
     * The getter of Avatar's Card.
     * 
     * @return The @ImageIcon of the @Avatar .
     */

    public ImageIcon getCard() {
        return this.card;
    }

    /**
     * The getter of Avatar's name.
     * 
     * @return The @String of name of the @Avatar .
     */
    public String getName() {
        return this.name;
    }

}
