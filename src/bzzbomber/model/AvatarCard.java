package bzzbomber.model;

import java.awt.Image;
import javax.swing.ImageIcon;

public class AvatarCard {

    
    /// TODO: controllare che una assegnamento del genere ad una costante si possa
    /// fare, cioè usando toolkit.gettoolkit per adattarsi alle immagini di schermo
    private static final int HEIGHTIMAGE = 250;
    private static final int WIDTHIMAGE = 200;
    

    private final ImageIcon card;
    private final String name;

    public AvatarCard(final String image, final String name) {
        this.card = new ImageIcon(image);
        Image scaledImage = this.card.getImage().getScaledInstance(WIDTHIMAGE, HEIGHTIMAGE,
                Image.SCALE_DEFAULT);
        this.card.setImage(scaledImage);
        this.name = name;
    }

    public ImageIcon getCard() {
        return this.card;
    }

    public String getName() {
        return this.name;
    }

}
