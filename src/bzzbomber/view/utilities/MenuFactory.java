package bzzbomber.view.utilities;

import java.awt.Color;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;

/**
 * This class uses an Abstract Factory pattern to define some common aspects of
 * the GUI and to facilitate their change.
 * 
 * 
 * @author battistini ylenia
 * 
 */

public class MenuFactory implements GUIFactory {

    private static final String NAMEFRAME = "Bomberman";
    private static final String NAMEIMAGE = "res/Images/bomba.png";
    private static final long serialVersionUID = 1001324;
    private static final int WIDHTIMAGEBOTTON = 80;
    private static final int HEIGHTIMAGEBOTTON = 70;
    private static final int WIDTHTITLEIMAGE = 560;
    private static final int HEIGHTITLEIMAGE = 140;

    // TODO: METTERE IL FRAME APOSTO AL CENTRO DELLO SCHERMO
    @Override
    public JFrame createBasicFrame() {
        final JFrame frame = new JFrame(NAMEFRAME);
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        final ImageIcon icona = new ImageIcon(NAMEIMAGE);
        frame.setIconImage(icona.getImage());
        return frame;
    }

    @Override
    public JButton createNameImageButton(final String image, final String namebutton) {
        final JButton genericbutton = createImageButton(image, WIDTHTITLEIMAGE, HEIGHTITLEIMAGE);
        genericbutton.setText(namebutton);
        genericbutton.setForeground(Color.BLUE);
        genericbutton.setBackground(Color.WHITE);

        return genericbutton;
    }

    @Override
    public JButton createImageButton(final String image, final int width, final int height) {
        final JButton genericbutton = new JButton();
        final ImageIcon imageicon = new ImageIcon(image);
        final Image scaledImage = imageicon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT);
        imageicon.setImage(scaledImage);
        genericbutton.setIcon(imageicon);
        genericbutton.setBorderPainted(false);
        genericbutton.setContentAreaFilled(false);
        genericbutton.setOpaque(false);

        return genericbutton;
    }

    @Override
    public  JButton createBackButton() {
        return new JButton("Back to menu");
    }

}