package bzzbomber.view.utilities;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Toolkit;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import bzzbomber.game.Game;

/**
 * This class uses an Abstract Factory pattern to define some common aspects of
 * the GUI and to facilitate their change.
 * 
 * 
 * @author Battistini Ylenia
 * 
 */

public class MenuFactory implements GUIFactory {

    private static final String NAMEIMAGE = "res/Images/bomba.png";
    /*per me meglio private SOPHI*/
    public static final Color COLOR_BACKGROUND = Color.lightGray;
    public static final Color COLOR_FOREGROUND = Color.BLUE;
    public static final Color COLOR_BUTTON = Color.WHITE;
    
   // private static final Dimension dimensionButton = new Dimension(100, 80);  //PER ME E' MEGLIO COSI TUTTI I BOTTONI SONO UGUALI

    public static final Font BUTTON_FONT = new Font("Candy Round BTN Lt", Font.BOLD, 30);

    @Override
    public final JFrame createBasicFrame() {
        final JFrame frame = new JFrame(Game.GAME_TITLE);
        frame.setSize(new Dimension(Game.WINDOW_WIDTH, Game.WINDOW_HEIGHT));
        // Gestione posizione iniziale gioco
      /*  frame.setLocation((Toolkit.getDefaultToolkit().getScreenSize().width / 4) - (Game.WINDOW_WIDTH / 2),
                (Toolkit.getDefaultToolkit().getScreenSize().height / 4) - (Game.WINDOW_HEIGHT / 2));*/
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        final ImageIcon icona = new ImageIcon(NAMEIMAGE);
        frame.setIconImage(icona.getImage());
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        return frame;
    }

    @Override
    public final JButton createButton(final String name, final String pathImage, final int width, final int height) { ////farei i bottoni tutti della stessa altezza e larghezza per bellezza
        JButton generic = new JButton();
        generic = this.createImageButton(pathImage, width, height);
        generic.setText(name);
        generic.setForeground(COLOR_FOREGROUND);
        generic.setBackground(COLOR_BUTTON);
        generic.setFont(BUTTON_FONT);
        return generic;
    }

    @Override
    public final JPanel createTitleButton(final String image, final int top, final int position, final int distance,
            final int right, final Color colore) {				////serve?
        final JPanel panel = new JPanel(new GridBagLayout());
        final GridBagConstraints constant = new GridBagConstraints();
        constant.insets = new Insets(top, position, distance, right);
        final JLabel lblTitle = new JLabel();
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setIcon(new ImageIcon(image));
        constant.gridwidth = 0;
        panel.add(lblTitle, constant);
        constant.gridy++;
        panel.setBackground(colore);
        return panel;
    }

    @Override
    public final JButton createImageButton(final String pathImage, final int width, final int height) {
        final JButton genericbutton = new JButton();
        final ImageIcon imageicon = new ImageIcon(pathImage);
        final Image scaledImage = imageicon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT);
        imageicon.setImage(scaledImage);
        genericbutton.setIcon(imageicon);
        genericbutton.setBorderPainted(false);
        genericbutton.setContentAreaFilled(false);
        genericbutton.setOpaque(true);

        return genericbutton;
    }

    @Override
    public final JButton createBackButton() {
    	////per me è meglio:
    	JButton jb = createButton("Return", "res/return.png", 80, 60);
    	return jb;
      //  return new JButton("Back to menu");
    }

}
