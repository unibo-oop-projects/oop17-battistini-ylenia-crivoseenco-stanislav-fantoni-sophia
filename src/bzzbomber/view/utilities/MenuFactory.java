package bzzbomber.view.utilities;

import java.awt.Color;
import java.awt.Dimension;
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

    @Override
    public final JFrame createBasicFrame() {
        final JFrame frame = new JFrame(NAMEFRAME);
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        frame.setLocation((screenSize.width / 4) - (frame.getWidth() / 2),
                (screenSize.height / 4) - (frame.getHeight() / 2));
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        final ImageIcon icona = new ImageIcon(NAMEIMAGE);
        frame.setIconImage(icona.getImage());
        return frame;
    }

    @Override
    public final JPanel createTitleButton(final String image, final int top, final int position, final int distance,
            final int right, final Color colore) {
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
    public final JButton createImageButton(final String image, final int width, final int height) {
        final JButton genericbutton = new JButton();
        final ImageIcon imageicon = new ImageIcon(image);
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
        return new JButton("Back to menu");
    }
}
