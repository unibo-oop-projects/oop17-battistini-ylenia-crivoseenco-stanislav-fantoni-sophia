
package bzzbomber.view.gamefield;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.util.List;

import javax.swing.JPanel;

import bzzbomber.controller.Controller;
import bzzbomber.model.Level;
import bzzbomber.model.entities.BomberMan;
import bzzbomber.model.entities.Entity;
import bzzbomber.model.utilities.Position;
import bzzbomber.model.utilities.PositionIntImpl;
import bzzbomber.view.Tile;
import bzzbomber.view.TileImg;
import bzzbomber.view.TileImpl;

/**
 *
 */
public class GameFieldPanel extends JPanel {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private final Controller controller;
    private final Canvas gameFieldCanvas;

    private final GameField gameField;

    /**
     * @param c controller
     * @param width tile width
     * @param height tile height
     */
    public GameFieldPanel(final Controller c, final int width, final int height) {
        super();
        this.controller = c;
        this.gameField = new GameFieldImpl(this.controller.getCurrentLevel().getRows(),
                this.controller.getCurrentLevel().getCols());

        this.gameFieldCanvas = new Canvas();
        this.gameFieldCanvas.setSize(new Dimension(width, height));
        this.gameFieldCanvas.setPreferredSize(new Dimension(width, height));
        this.gameFieldCanvas.setMinimumSize(new Dimension(width, height));
        this.gameFieldCanvas.setMaximumSize(new Dimension(width, height));
        // Remove focus from canvas in order to handle key input from JFrame
        this.gameFieldCanvas.setFocusable(false);

        this.initGameField();
    }

    private void initGameField() {
        final Level level = this.controller.getCurrentLevel();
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

    /* (non-Javadoc)
     * @see javax.swing.JComponent#paintComponent(java.awt.Graphics)
     */
    @Override
    public void paintComponent(final Graphics g) {
        super.paintComponent(g);
        g.clearRect(0, 0, this.gameFieldCanvas.getWidth(), this.gameFieldCanvas.getHeight());
        final int tileWidth = this.getWidth() / this.gameField.getColumns();
        final int tileHeigth = this.getHeight() / this.gameField.getRows();
        drawGround(g, tileWidth, tileHeigth);
        drawEntities(g, tileWidth, tileHeigth);
        drawHero(g, tileWidth, tileHeigth);
    }

    /**
     * 
     */
    public void draw() {
        this.repaint();
    }

    private void drawGround(final Graphics g, final int w, final int h) {
        for (int y = 0; y < this.gameField.getRows(); y++) {
            for (int x = 0; x < this.gameField.getColumns(); x++) {
                final Tile tile = this.gameField.getMap()[y][x];
                final Position<Number> position = new PositionIntImpl(x * w, y * h);
                g.drawImage(tile.getImage(), position.getX().intValue(), position.getY().intValue(), w, h, null);
            }
        }
    }

    private void drawEntities(final Graphics g, final int w, final int h) {
        final List<Entity> entities = this.controller.getEntities();
        entities.stream().forEach((e) -> {
            g.drawImage(e.getTile().getImage(), (int) e.getPosition().getX().floatValue(),
                    (int) e.getPosition().getY().floatValue(), w, h, null);

            // Temporary for collision purposes
            g.setColor(Color.RED);
            g.fillRect((int) e.getPosition().getX().floatValue() + e.getHitBox().x,
                    (int) e.getPosition().getY().floatValue() + e.getHitBox().y, e.getHitBox().width,
                    e.getHitBox().height);
        });
    }

    private void drawHero(final Graphics g, final int w, final int h) {
        final BomberMan bomber = this.controller.getBomber();
        g.drawImage(bomber.getTile().getImage(), (int) bomber.getPosition().getX().floatValue(),
                (int) bomber.getPosition().getY().floatValue(), w, h, null);
        // Temporary for collision purposes
        g.setColor(Color.RED);
        g.fillRect((int) bomber.getPosition().getX().floatValue() + bomber.getHitBox().x,
                (int) bomber.getPosition().getY().floatValue() + bomber.getHitBox().y, bomber.getHitBox().width,
                bomber.getHitBox().height);
    }

    /**
     * @return this panel
     */
    public JPanel getPanel() {
        return this;
    }

    /**
     * @return gamefield canvas
     */
    public Canvas getGameFieldCanvas() {
        return gameFieldCanvas;
    }

}