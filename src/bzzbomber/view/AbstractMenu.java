package bzzbomber.view;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import javax.swing.*;

public class AbstractMenu extends JFrame {

    /**
     * this class is used to create a generic frame for all game windows
     * 
     * @author battistini ylenia
     * 
     */
    private static final long serialVersionUID = 1001324;
    private static final String NAME = "Bomberman";
    private static final double WIDTH = 0.5;
    private static final double HEIGTH = 0.6;

    private final String nameImage = "";

    protected JFrame generic(final int widthet, final int heightet, final String string, final String title) {
        final JFrame frame = new JFrame(title);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER));
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        frame.setSize((int) (screenSize.getWidth() * WIDTH), (int) (screenSize.getHeight() * HEIGTH));
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        final ImageIcon icona = new ImageIcon(nameImage);
        frame.setIconImage(icona.getImage());
        return frame;

    }

    protected void setImageButton(final String image) {
        final JButton genericButton = new JButton();
        final ImageIcon imageIcon = new ImageIcon(image);
        genericButton.setIcon(imageIcon);
        genericButton.setBorderPainted(false);
        genericButton.setContentAreaFilled(false);
        genericButton.setOpaque(false);
    }

}