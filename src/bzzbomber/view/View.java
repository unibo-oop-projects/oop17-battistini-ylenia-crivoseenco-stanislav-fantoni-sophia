
package bzzbomber.view;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.LayoutManager;
import java.awt.image.BufferStrategy;
import java.util.Observable;
import java.util.Observer;

import javax.swing.JFrame;

import bzzbomber.model.Level;
import bzzbomber.model.Model;
import bzzbomber.model.utilities.Position;
import bzzbomber.model.utilities.PositionIntImpl;

/**
 *
 */
public class View extends JFrame implements Observer {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private static final int HUD_HEIGHT = 100;
    private static final int BUFFERS_FOR_DOUBLE_BUFFERING_STRATEGY = 2;

    private final LayoutManager layout = new BorderLayout();

    private Canvas gameFieldCanvas;
    private Canvas gameHUDCanvas;
    private final String title;
    private final int width;
    private final int height;

    private final Model model;
    private final GameField gameField;

    /**
     * @param m  model
     * @param title 
     * @param w 
     * @param h 
     */
    public View(final Model m, final String title, final int w, final int h) {
        this.model = m;
        this.title = title;
        this.width = w;
        this.height = h;

        this.gameField = new GameFieldImpl(
            this.model.getGameMap().getCurrentLevel().getRows(),
            this.model.getGameMap().getCurrentLevel().getCols()
        );

        this.initView();
        this.initGameField();
    }

    private void initView() {
        // Main window of the game
        this.setTitle(this.title);
        this.setSize(this.width, this.height); 
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(this.layout);
        this.setVisible(true);

        // HUD
        this.gameHUDCanvas = new Canvas();
        this.gameHUDCanvas.setPreferredSize(new Dimension(this.width, View.HUD_HEIGHT));
        this.gameHUDCanvas.setMinimumSize(new Dimension(this.width, View.HUD_HEIGHT));
        this.gameHUDCanvas.setMaximumSize(new Dimension(this.width, View.HUD_HEIGHT));
        this.gameHUDCanvas.setBackground(Color.WHITE);
        // Remove focus from canvas in order to handle key input from JFrame
        this.gameHUDCanvas.setFocusable(false);
        this.add(this.gameHUDCanvas, BorderLayout.NORTH);

        // Game Field
        this.gameFieldCanvas = new Canvas();
        this.gameFieldCanvas.setPreferredSize(new Dimension(this.width, this.height - View.HUD_HEIGHT));
        this.gameFieldCanvas.setMinimumSize(new Dimension(this.width, this.height - View.HUD_HEIGHT));
        this.gameFieldCanvas.setMaximumSize(new Dimension(this.width, this.height - View.HUD_HEIGHT));
        // Remove focus from canvas in order to handle key input from JFrame
        this.gameFieldCanvas.setFocusable(false);
        this.add(this.gameFieldCanvas, BorderLayout.CENTER);

        this.pack();
    }

    private void initGameField() {
        final Level level = this.model.getGameMap().getCurrentLevel();
        final int[][] map = level.getGameMap();
        for (int y = 0; y < level.getRows(); y++) {
            for (int x = 0; x < level.getCols(); x++) {

                final int tileToDecode = map[y][x]; 
                TileImg tileToInsert = null;
                for (final TileImg tmpTile : TileImg.values()) {
                    if (tmpTile.getVal().getFirst() == tileToDecode) {
                        tileToInsert = tmpTile; 
                    }
                }

                final Position<Number> p = new PositionIntImpl(x, y);
                this.gameField.addTile(p, new TileImpl(tileToInsert));
            }
        }
    }
    /**
     * @return frame
     */
    public JFrame getFrame() {
        return this;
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

    @Override
    public void update(final Observable o, final Object arg) {
        System.out.println("View has been updated");
        this.draw();
    }

    /**
     * All the view's drawing logic.
     */
    private void draw() {
        drawHUD();
        drawGameField();
    }

    private void drawHUD() {
        // Buffer strategy to prevent flickering on the screen
        final BufferStrategy bs = this.gameHUDCanvas.getBufferStrategy();

        if (bs == null) {
            this.gameHUDCanvas.createBufferStrategy(BUFFERS_FOR_DOUBLE_BUFFERING_STRATEGY);
            return;
        }

        // Grab the context to draw onto with our "brush"
        final Graphics g = bs.getDrawGraphics();

        // Clear up our screen before drawing something new
        g.clearRect(0, 0, this.gameHUDCanvas.getWidth(), this.gameHUDCanvas.getHeight());

        // Actual drawing procedure
        g.drawString(
                        "Minutes: "
                        + this.model.getTimer().getMinutes()
                        + ", Seconds: "
                        + this.model.getTimer().getSeconds()
                        + ", Health: "
                        + this.model.getBomber().getHealth()
                        + ", Points: "
                        + this.model.getBomber().getPoints()
                        + ", Enemy killed: "
                        + this.model.getBomber().getKilledEnemies(),
                        10,
                        20
                    );

        // Very important to show and clean resources
        bs.show();
        g.dispose();
    }

    private void drawGameField() {
        // Buffer strategy to prevent flickering on the screen
        final BufferStrategy bs = this.gameFieldCanvas.getBufferStrategy();

        if (bs == null) {
            this.gameFieldCanvas.createBufferStrategy(BUFFERS_FOR_DOUBLE_BUFFERING_STRATEGY);
            return;
        }

        // Grab the context to draw onto with our "brush"
        final Graphics g = bs.getDrawGraphics();

        // Clear up our screen before drawing something new
        g.clearRect(0, 0, this.gameFieldCanvas.getWidth(), this.gameFieldCanvas.getHeight());

        // Actual drawing procedure
        for (int y = 0; y < this.gameField.getRows(); y++) {
            for (int x = 0; x < this.gameField.getColumns(); x++) {
                final Tile tile = this.gameField.getMap()[y][x];
                final Position<Number> position = new PositionIntImpl(x * Tile.WIDTH, y * Tile.HEIGHT);
                tile.draw(g, position);
            }
        }

        this.model.getGameMap().getEntityManager().draw(g);

        // Very important to show and clean resources
        bs.show();
        g.dispose();
    }
}
