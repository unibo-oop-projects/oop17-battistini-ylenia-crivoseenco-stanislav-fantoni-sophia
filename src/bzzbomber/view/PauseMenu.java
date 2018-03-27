/**
 * 
 */
package bzzbomber.view;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.WindowConstants;

/**
 * @author Sophia Fantoni
 *
 */
public class PauseMenu {

    private static final double WIDTH = 0.4;
    private static final double HEIGHT = 0.35;

    private final Dimension sizeScreen = Toolkit.getDefaultToolkit().getScreenSize();
    private final JDialog window;

    public PauseMenu(final JFrame jf) {
        window = new JDialog(jf, "Pause Menu", true);
        window.setLayout(new FlowLayout());

        final JButton play = new JButton("Play");

        play.addActionListener(e -> {
            window.setVisible(false);
        });

        window.add(new JLabel("click "));
        window.add(play);
        window.setVisible(true);
        window.setSize(100, 100);
        window.setResizable(true);
        window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(WindowConstants.HIDE_ON_CLOSE); /* così chiude solo finestra, non il gioco */

    }

    public static void main(final String[] args) {
        new PauseMenu(new JFrame());
    }
    /**
     * devo decidere se creare una nuova finestra o usare OptionalPane
     */

}
