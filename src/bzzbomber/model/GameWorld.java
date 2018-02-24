
package bzzbomber.model;

import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import bzzbomber.game.StateSwitcher;
import bzzbomber.model.entities.BomberMan;
import bzzbomber.model.entities.EntityManager;
import bzzbomber.model.entities.Portal;
import bzzbomber.model.utilities.FileLoader;
import bzzbomber.model.utilities.Position;
import bzzbomber.model.utilities.PositionFloatImpl;
import bzzbomber.model.utilities.PositionIntImpl;
import bzzbomber.view.Tile;

/**
 *
 */
public class GameWorld implements KeyListener {

    private static final String MAP_FILE = "/Map/level1.map";

    private static final int RANGE_KEYS = 256;
    private boolean[] keys;
    private boolean up;
    private boolean down;
    private boolean left;
    private boolean right;

    private final StateSwitcher stateSwitcher;
    private final GameField gameMap;
    private final EntityManager entityManager;

    /**
     * @param ss state switcher
     */
    public GameWorld(final StateSwitcher ss) {
        this.stateSwitcher = ss;
        this.gameMap = FileLoader.loadMap(MAP_FILE);
        this.entityManager = new EntityManager(new BomberMan(this, FileLoader.loadStartPositionBomber(MAP_FILE)));
        this.entityManager.addEntity(new Portal(this, new PositionFloatImpl(80.0f, 100.0f)));

        this.keys = new boolean[RANGE_KEYS];
    }

    /**
     * 
     */
    public void initGameWorld() {
        this.stateSwitcher.getMainFrame().addKeyListener(this);
    }

    /**
     * 
     */
    public void update() {
        this.up = keys[KeyEvent.VK_W];
        this.down = keys[KeyEvent.VK_S];
        this.left = keys[KeyEvent.VK_A];
        this.right = keys[KeyEvent.VK_D];

        this.entityManager.update();
    }

    /**
     * @param g "brush"
     */
    public void draw(final Graphics g) {
        // Drawing map first
        for (int y = 0; y < this.gameMap.getRows(); y++) {
            for (int x = 0; x < this.gameMap.getColumns(); x++) {
                final Tile tile = gameMap.getMap()[y][x];
                final Position<Number> position = new PositionIntImpl(x * Tile.WIDTH, y * Tile.HEIGHT);
                tile.draw(g, position);
            }
        }

        // Then everything else on top of the map
        this.entityManager.draw(g);
    }

    /**
     * @return gameMap
     */
    public GameField getGameMap() {
        return gameMap;
    }

    /**
     * @return entityManager
     */
    public EntityManager getEntityManager() {
        return entityManager;
    }

    /**
     * @return W pressed
     */
    public boolean isUp() {
        return up;
    }

    /**
     * @return S pressed
     */
    public boolean isDown() {
        return down;
    }

    /**
     * @return A pressed
     */
    public boolean isLeft() {
        return left;
    }

    /**
     * @return D pressed
     */
    public boolean isRight() {
        return right;
    }

    @Override
    public void keyTyped(final KeyEvent e) { }

    @Override
    public void keyPressed(final KeyEvent e) {
        keys[e.getKeyCode()] = true;
        System.out.println("Key " + KeyEvent.getKeyText(e.getKeyCode()) + " has been pressed");
    }

    @Override
    public void keyReleased(final KeyEvent e) {
        keys[e.getKeyCode()] = false;
    }

}
