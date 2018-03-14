package bzzbomber.view.utilities;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;

/**
 * This class uses Factory pattern to define some common aspects of
 * the GUI and to facilitate their change.
 * 
 * 
 * @author battistini ylenia
 * 
 */

public class MenuFactory implements GUIFactory {

    private static final String NAMEFRAME = "Bomberman";
    private static final String NAMEIMAGE = "res/Images/bomba.png";
    private static final int WIDTHIMAGEMAINMENU = 560;
    private static final int HEIGHTIMAGEMAINMENU = 140;

    // TODO: METTERE IL FRAME APOSTO AL CENTRO DELLO SCHERMO
    @Override
    public JFrame createBasicFrame() {
        final JFrame frame= new JFrame(NAMEFRAME);
        final Dimension screenSize = Toolkit.getDefaultToolkit ( ).getScreenSize ( );
        frame.setLocation ( ( screenSize.width /4) - ( frame.getWidth ( )/2  ), (screenSize.height /4) - ( frame.getHeight ( ) /2) );
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        final ImageIcon icona= new ImageIcon(NAMEIMAGE);
        frame.setIconImage(icona.getImage());
        return frame;
    }

    @Override
    /// YLE te li ho lasciati colori e dimensioni, ma converebbe metterli fuori
    public JButton createColoredNameImageButton(final String image, final String namebutton, final Color foreground, final Color background) {
        final JButton genericbutton = createImageButton(image, WIDTHIMAGEMAINMENU, HEIGHTIMAGEMAINMENU);
        genericbutton.setText(namebutton);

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
    public JButton createBackButton() {
        return new JButton("Back to menu");
    }

}
