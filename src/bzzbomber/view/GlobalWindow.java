
package bzzbomber.view;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.LayoutManager;

import javax.swing.JFrame;

/**
 *
 */
public class GlobalWindow extends JFrame {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private static final String GAME_TITLE = "BzzBomberman";
    private static final int WINDOW_WIDTH = 1024;
    private static final int WINDOW_HEIGHT = 640;
    private final LayoutManager layout = new BorderLayout();

    private Canvas mainCanvas;
    private final String title;
    private final int width;
    private final int height;
    /**
     * 
     */
    public GlobalWindow() {
        this.title = GAME_TITLE;
        this.width = WINDOW_WIDTH;
        this.height = WINDOW_HEIGHT;
        this.initWindow();
    }

    private void initWindow() {
        // Main window of the program
        setTitle(this.title);
        setSize(this.width, this.height); 
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(this.layout);
        setVisible(true);

        // Game Field
        this.mainCanvas = new Canvas();
        this.mainCanvas.setPreferredSize(new Dimension(this.width, this.height));
        this.mainCanvas.setMinimumSize(new Dimension(this.width, this.height));
        this.mainCanvas.setMaximumSize(new Dimension(this.width, this.height));
        // Remove focus from canvas in order to handle key input from JFrame
        this.mainCanvas.setFocusable(false);
        add(this.mainCanvas, BorderLayout.CENTER);

        pack();
    }
    /**
     * @return main canvas
     */
    public Canvas getMainCanvas() {
        return mainCanvas;
    }

    /**
     * @return main frame
     */
    public JFrame getFrame() {
        return this;
    }
}
