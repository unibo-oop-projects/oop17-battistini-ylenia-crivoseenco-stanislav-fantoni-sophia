
package bzzbomber.view;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.LayoutManager;
import java.awt.image.BufferStrategy;
import java.util.List;

import javax.swing.JFrame;

import bzzbomber.model.Level;
import bzzbomber.model.Model;
import bzzbomber.model.entities.BomberMan;
import bzzbomber.model.entities.Entity;
import bzzbomber.model.utilities.Position;
import bzzbomber.model.utilities.PositionIntImpl;

/**
 *
 */
public class View extends JFrame {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private static final int HUD_HEIGHT = 100;
    private static final int BUFFERS_FOR_DOUBLE_BUFFERING_STRATEGY = 2;

    private final LayoutManager layout = new BorderLayout();

    private Canvas gameFieldCanvas;
    private Canvas gameHUDCanvas;
    private BufferStrategy gameFieldBS;
    private BufferStrategy gameHUDBS;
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
            this.model.getCurrentLevel().getRows(),
            this.model.getCurrentLevel().getCols()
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
        // Buffer strategy to prevent flickering on the screen
        this.gameHUDBS = this.gameHUDCanvas.getBufferStrategy();
        if (this.gameHUDBS == null) {
            this.gameHUDCanvas.createBufferStrategy(BUFFERS_FOR_DOUBLE_BUFFERING_STRATEGY);
            this.gameHUDBS = this.gameHUDCanvas.getBufferStrategy();
        }

        // Game Field
        this.gameFieldCanvas = new Canvas();
        this.gameFieldCanvas.setPreferredSize(new Dimension(this.width, this.height - View.HUD_HEIGHT));
        this.gameFieldCanvas.setMinimumSize(new Dimension(this.width, this.height - View.HUD_HEIGHT));
        this.gameFieldCanvas.setMaximumSize(new Dimension(this.width, this.height - View.HUD_HEIGHT));
        // Remove focus from canvas in order to handle key input from JFrame
        this.gameFieldCanvas.setFocusable(false);
        this.add(this.gameFieldCanvas, BorderLayout.CENTER);
        // Buffer strategy to prevent flickering on the screen
        this.gameFieldBS = this.gameFieldCanvas.getBufferStrategy();
        if (this.gameFieldBS == null) {
            this.gameFieldCanvas.createBufferStrategy(BUFFERS_FOR_DOUBLE_BUFFERING_STRATEGY);
            this.gameFieldBS = this.gameFieldCanvas.getBufferStrategy();
        }

        this.pack();
    }

    private void initGameField() {
        final Level level = this.model.getCurrentLevel();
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

    /**
     * All the view's drawing logic.
     */
    public void drawEverything() {
        drawHUD();
        drawGameField();
    }

    /**
     * 
     */
    public void drawYouLoose() {
        // Grab the context to draw onto with our "brush"
        final Graphics g = gameFieldBS.getDrawGraphics();

        // Clear up our screen before drawing something new
        g.clearRect(0, 0, this.gameFieldCanvas.getWidth(), this.gameFieldCanvas.getHeight());

        // Actual drawing procedure
        g.drawString(
                        "YOU LOOSE!",
                        400,
                        300
                    );

        // Very important to show and clean resources
        gameFieldBS.show();
        g.dispose();
    }

    private void drawHUD() {
        // Grab the context to draw onto with our "brush"
        final Graphics g = gameHUDBS.getDrawGraphics();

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
        gameHUDBS.show();
        g.dispose();
    }

    private void drawGameField() {
        // Grab the context to draw onto with our "brush"
        final Graphics g = this.gameFieldBS.getDrawGraphics();

        // Clear up our screen before drawing something new
        g.clearRect(0, 0, this.gameFieldCanvas.getWidth(), this.gameFieldCanvas.getHeight());

        // Actual drawing procedure
        drawGround(g);
        drawEntities(g);
        drawHero(g);

        // Very important to show and clean resources
        this.gameFieldBS.show();
        g.dispose();
    }

    private void drawGround(final Graphics g) {
        for (int y = 0; y < this.gameField.getRows(); y++) {
            for (int x = 0; x < this.gameField.getColumns(); x++) {
                final Tile tile = this.gameField.getMap()[y][x];
                final Position<Number> position = new PositionIntImpl(x * Tile.WIDTH, y * Tile.HEIGHT);
                g.drawImage(
                        tile.getImage(),
                        position.getX().intValue(),
                        position.getY().intValue(),
                        Tile.WIDTH,
                        Tile.HEIGHT,
                        null
                );
            }
        }
    }

    private void drawEntities(final Graphics g) {
        final List<Entity> entities = this.model.getEntities();
        entities.stream().forEach((e) -> {
            g.drawImage(
                    e.getTile().getImage(),
                    (int) e.getPosition().getX().floatValue(),
                    (int) e.getPosition().getY().floatValue(),
                    e.getWidth(),
                    e.getHeight(),
                    null
                    );

            // Temporary for collision purposes
            g.setColor(Color.RED);
            g.fillRect(
                    (int) e.getPosition().getX().floatValue() + e.getHitBox().x,
                    (int) e.getPosition().getY().floatValue() + e.getHitBox().y,
                    e.getHitBox().width,
                    e.getHitBox().height
                    );
        });
    }

    private void drawHero(final Graphics g) {
        final BomberMan bomber = this.model.getBomber();
        g.drawImage(
                bomber.getTile().getImage(), 
                (int) bomber.getPosition().getX().floatValue(),
                (int) bomber.getPosition().getY().floatValue(),
                bomber.getWidth(),
                bomber.getHeight(),
                null
        );
        // Temporary for collision purposes
        g.setColor(Color.RED);
        g.fillRect(
                (int) bomber.getPosition().getX().floatValue() + bomber.getHitBox().x,
                (int) bomber.getPosition().getY().floatValue() + bomber.getHitBox().y,
                bomber.getHitBox().width,
                bomber.getHitBox().height
        );
    }
}
