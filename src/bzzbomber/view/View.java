
package bzzbomber.view;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.LayoutManager;

import javax.swing.JFrame;

/**
 *
 */
public class View {

    private static final int HUD_HEIGHT = 100;

    private final LayoutManager layout = new BorderLayout();

    private JFrame frame;
    private Canvas gameFieldCanvas;
    private Canvas gameHUDCanvas;
    private final String title;
    private final int width;
    private final int height;

    /**
     * @param title 
     * @param w 
     * @param h 
     */
    public View(final String title, final int w, final int h) {
        this.title = title;
        this.width = w;
        this.height = h;

        this.initView();
    }

    private void initView() {
        // Main window of the game
        this.frame = new JFrame(this.title);
        this.frame.setSize(this.width, this.height); 
        this.frame.setResizable(false);
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.frame.setLocationRelativeTo(null);
        this.frame.setLayout(this.layout);
        this.frame.setVisible(true);

        // HUD
        this.gameHUDCanvas = new Canvas();
        this.gameHUDCanvas.setPreferredSize(new Dimension(this.width, View.HUD_HEIGHT));
        this.gameHUDCanvas.setMinimumSize(new Dimension(this.width, View.HUD_HEIGHT));
        this.gameHUDCanvas.setMaximumSize(new Dimension(this.width, View.HUD_HEIGHT));
        this.gameHUDCanvas.setBackground(Color.WHITE);
        // Remove focus from canvas in order to handle key input from JFrame
        this.gameHUDCanvas.setFocusable(false);
        this.frame.add(this.gameHUDCanvas, BorderLayout.NORTH);

        // Game Field
        this.gameFieldCanvas = new Canvas();
        this.gameFieldCanvas.setPreferredSize(new Dimension(this.width, this.height - View.HUD_HEIGHT));
        this.gameFieldCanvas.setMinimumSize(new Dimension(this.width, this.height - View.HUD_HEIGHT));
        this.gameFieldCanvas.setMaximumSize(new Dimension(this.width, this.height - View.HUD_HEIGHT));
        // Remove focus from canvas in order to handle key input from JFrame
        this.gameFieldCanvas.setFocusable(false);
        this.frame.add(this.gameFieldCanvas, BorderLayout.CENTER);

        this.frame.pack();
    }

    /**
     * @return frame
     */
    public JFrame getFrame() {
        return frame;
    }

    /**
     * @return gameField
     */
    public Canvas getGameField() {
        return gameFieldCanvas;
    }

    /**
     * @return getGameHUD
     */
    public Canvas getGameHUD() {
        return gameHUDCanvas;
    }

    /**
     * @return window width
     */
    public int getWidth() {
        return width;
    }

    /**
     * @return window height
     */
    public int getHeight() {
        return height;
    }

}
