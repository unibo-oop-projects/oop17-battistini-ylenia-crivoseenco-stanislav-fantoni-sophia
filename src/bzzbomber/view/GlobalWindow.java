
package bzzbomber.view;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.LayoutManager;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;

/**
 *
 */
public class GlobalWindow extends JFrame implements KeyListener {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private static final String GAME_TITLE = "BzzBomberman";
    private static final int WINDOW_WIDTH = 1024;
    private static final int WINDOW_HEIGHT = 640;
    private final LayoutManager layout = new BorderLayout();

    private JFrame frame;
    private Canvas mainCanvas;
    private String title;
    private int width;
    private int height;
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
        this.frame = new JFrame(this.title);
        this.frame.setSize(this.width, this.height); 
        this.frame.setResizable(false);
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.frame.setLocationRelativeTo(null);
        this.frame.setLayout(this.layout);
        this.frame.setVisible(true);

        // Game Field
        this.mainCanvas = new Canvas();
        this.mainCanvas.setPreferredSize(new Dimension(this.width, this.height));
        this.mainCanvas.setMinimumSize(new Dimension(this.width, this.height));
        this.mainCanvas.setMaximumSize(new Dimension(this.width, this.height));
        // Remove focus from canvas in order to handle key input from JFrame
        this.mainCanvas.setFocusable(false);
        this.frame.add(this.mainCanvas, BorderLayout.CENTER);

        this.frame.pack();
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
        return frame;
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println("hoho");
        
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // TODO Auto-generated method stub
        
    }
}
