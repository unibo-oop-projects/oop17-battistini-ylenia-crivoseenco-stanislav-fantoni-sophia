/**
 * 
 */
package bzzbomber.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

/**
 * @author Sophia Fantoni
 *
 */

/*
 * 
 * per creare i vari Menu WIN LOSE PAUSE
 */
public class Menu {

    private static final double WIDTH = 0.1;
    private static final double HEIGHT = 0.15;

    private final Dimension sizeScreen = Toolkit.getDefaultToolkit().getScreenSize();
    private final JDialog window;

    public Menu(final JFrame jf, final String title) {
        window = new JDialog(jf, title, true);
        window.setLayout(new FlowLayout());
        window.setSize((int) (this.sizeScreen.getWidth() * WIDTH), (int) (this.sizeScreen.getHeight() * HEIGHT));

        addButton();

        window.setVisible(true);
        window.setSize(100, 100);
        window.setResizable(true);
        window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(WindowConstants.HIDE_ON_CLOSE); /* così chiude solo finestra, non il gioco */
    }

    public void addButton() {
        final JPanel buttonPanel = new JPanel();
        final List<JButton> buttonList = new ArrayList<>();

        final JButton exit = new JButton("Exit");
        buttonList.add(exit);

        for (final JButton b : buttonList) {
            buttonPanel.add(b, BorderLayout.SOUTH);
        }
        window.add(buttonPanel, BorderLayout.SOUTH);
    }

    public void addText(final String text) {
        window.add(new JLabel(text));
    }

    // public abstract void showText();

}
