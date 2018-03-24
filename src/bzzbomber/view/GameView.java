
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
import javax.swing.JPanel;

import bzzbomber.controller.Controller;
import bzzbomber.model.Level;
import bzzbomber.model.Model;
import bzzbomber.model.entities.BomberMan;
import bzzbomber.model.entities.Entity;
import bzzbomber.model.utilities.Position;
import bzzbomber.model.utilities.PositionIntImpl;
import bzzbomber.view.hud.CreateHud;
import bzzbomber.view.utilities.MenuFactory;
import bzzbomber.view.utilities.MenuFactoryImpl;

import bzzbomber.view.menu.Menu;
/**
 *
 */
public class GameView implements Menu{

    /**
     * 
     */
	
	private Controller controller;
    private static final int HUD_HEIGHT = 100;
    private static final int BUFFERS_FOR_DOUBLE_BUFFERING_STRATEGY = 2;
    private final JFrame frame;
    private final MenuFactory menu;
    private final CreateHud hud;

    private final LayoutManager layout = new BorderLayout();

    private Canvas gameFieldCanvas;
    private BufferStrategy gameFieldBS;

//    private final GameField gameField;

    /**
     * @param m  model
     * @param title 
     * @param w 
     * @param h 
     */
    public GameView() {
    	this.menu = new MenuFactoryImpl();
    	this.frame = this.menu.createBasicFrame();
    	this.hud = new CreateHud();
    	
//        this.gameField = new GameFieldImpl(
//            this.model.getCurrentLevel().getRows(),
//            this.model.getCurrentLevel().getCols()
//        );

        this.initView();
        this.initGameField();
    }

    private void initView() {
        // HUD
    	final JPanel panelHud = this.hud.getPanel();
    	panelHud.setSize(this.frame.getWidth(), (int) (this.frame.getHeight()* 0.2));
    	this.frame.add(panelHud, BorderLayout.NORTH);
    	
    	
        // Game Field
        this.gameFieldCanvas = new Canvas();
        this.gameFieldCanvas.setPreferredSize(new Dimension(this.frame.getWidth(), this.frame.getHeight() - GameView.HUD_HEIGHT));
        this.gameFieldCanvas.setMinimumSize(new Dimension(this.frame.getWidth(), this.frame.getHeight() - GameView.HUD_HEIGHT));
        this.gameFieldCanvas.setMaximumSize(new Dimension(this.frame.getWidth(), this.frame.getHeight() - GameView.HUD_HEIGHT));
        // Remove focus from canvas in order to handle key input from JFrame
        this.gameFieldCanvas.setFocusable(false);
        this.frame.add(this.gameFieldCanvas, BorderLayout.CENTER);
        // Buffer strategy to prevent flickering on the screen
        this.gameFieldBS = this.gameFieldCanvas.getBufferStrategy();
//        if (this.gameFieldBS == null) {
//            this.gameFieldCanvas.createBufferStrategy(BUFFERS_FOR_DOUBLE_BUFFERING_STRATEGY);
//            this.gameFieldBS = this.gameFieldCanvas.getBufferStrategy();
//        }

    }

    private void initGameField() {
//        final Level level = this.model.getCurrentLevel();
//        final int[][] map = level.getGameMap();
//        for (int y = 0; y < level.getRows(); y++) {
//            for (int x = 0; x < level.getCols(); x++) {
//
//                final int tileToDecode = map[y][x]; 
//                TileImg tileToInsert = null;
//                for (final TileImg tmpTile : TileImg.values()) {
//                    if (tmpTile.getVal().getFirst() == tileToDecode) {
//                        tileToInsert = tmpTile; 
//                    }
//                }
//
//                final Position<Number> p = new PositionIntImpl(x, y);
//                this.gameField.addTile(p, new TileImpl(tileToInsert));
//            }
//        }
    }


    /**
     * @return gameField
     */
    public Canvas getGameField() {
        return gameFieldCanvas;
    }

    /**
     * All the view's drawing logic.
     */
    public void drawEverything() {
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
//        for (int y = 0; y < this.gameField.getRows(); y++) {
//            for (int x = 0; x < this.gameField.getColumns(); x++) {
//                final Tile tile = this.gameField.getMap()[y][x];
//                final Position<Number> position = new PositionIntImpl(x * Tile.WIDTH, y * Tile.HEIGHT);
//                g.drawImage(
//                        tile.getImage(),
//                        position.getX().intValue(),
//                        position.getY().intValue(),
//                        Tile.WIDTH,
//                        Tile.HEIGHT,
//                        null
//                );
//            }
//        }
    }

    private void drawEntities(final Graphics g) {
//        final List<Entity> entities = this.model.getEntities();
//        entities.stream().forEach((e) -> {
//            g.drawImage(
//                    e.getTile().getImage(),
//                    (int) e.getPosition().getX().floatValue(),
//                    (int) e.getPosition().getY().floatValue(),
//                    e.getWidth(),
//                    e.getHeight(),
//                    null
//                    );
//
//            // Temporary for collision purposes
//            g.setColor(Color.RED);
//            g.fillRect(
//                    (int) e.getPosition().getX().floatValue() + e.getHitBox().x,
//                    (int) e.getPosition().getY().floatValue() + e.getHitBox().y,
//                    e.getHitBox().width,
//                    e.getHitBox().height
//                    );
//        });
    }

    private void drawHero(final Graphics g) {
//        final BomberMan bomber = this.model.getBomber();
//        g.drawImage(
//                bomber.getTile().getImage(), 
//                (int) bomber.getPosition().getX().floatValue(),
//                (int) bomber.getPosition().getY().floatValue(),
//                bomber.getWidth(),
//                bomber.getHeight(),
//                null
//        );
//        // Temporary for collision purposes
//        g.setColor(Color.RED);
//        g.fillRect(
//                (int) bomber.getPosition().getX().floatValue() + bomber.getHitBox().x,
//                (int) bomber.getPosition().getY().floatValue() + bomber.getHitBox().y,
//                bomber.getHitBox().width,
//                bomber.getHitBox().height
//        );
    }

	@Override
	public void show() {
		this.frame.setVisible(true);
	}
	
	public void setController(final Controller c) {
		this.controller = c;
	}
}