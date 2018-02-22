
package bzzbomber.model;

import java.awt.Graphics;

import bzzbomber.controller.KeyObserver;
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
public class GameWorld {

    private static final String MAP_FILE = "/Map/level1.map";

    private final StateSwitcher stateSwitcher;
    private final KeyObserver keyObserver;
    private final Map gameMap;
    private final EntityManager entityManager;


    /**
     * @param ss state switcher
     * @param ko key observer
     */
    public GameWorld(final StateSwitcher ss, final KeyObserver ko) {
        this.stateSwitcher = ss;
        this.keyObserver = ko;
//        this.stateSwitcher.getMainCanvas().addKeyListener(this.keyObserver);
        this.gameMap = FileLoader.loadMap(MAP_FILE);
        this.entityManager = new EntityManager(new BomberMan(this, FileLoader.loadStartPositionBomber(MAP_FILE)));
        this.entityManager.addEntity(new Portal(this, new PositionFloatImpl(80.0f, 100.0f)));
    }

    /**
     * 
     */
    public void update() {
        this.keyObserver.update();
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
    public Map getGameMap() {
        return gameMap;
    }

    /**
     * @return entityManager
     */
    public EntityManager getEntityManager() {
        return entityManager;
    }

    /**
     * @return key observer
     */
    public KeyObserver getKeyObserver() {
        return keyObserver;
    }

}
