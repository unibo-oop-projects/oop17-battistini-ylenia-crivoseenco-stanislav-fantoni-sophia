
package bzzbomber.model;

import java.awt.Graphics;

import bzzbomber.model.entities.BomberMan;
import bzzbomber.model.entities.EntityManager;
import bzzbomber.model.entities.Portal;
import bzzbomber.model.utilities.FileLoader;
import bzzbomber.model.utilities.Position;
import bzzbomber.model.utilities.PositionFloatImpl;
import bzzbomber.model.utilities.PositionIntImpl;
import bzzbomber.view.Tile;
import bzzbomber.view.TileImpl;

/**
 *
 */
public class GameWorld {

    private static final String MAP_FILE = "/Map/level1.map";

    private final Map gameMap;
    private final EntityManager entityManager;


    /**
     * 
     */
    public GameWorld() {
        this.gameMap = FileLoader.loadMap(MAP_FILE);
        this.entityManager = new EntityManager(new BomberMan(FileLoader.loadStartPositionBomber(MAP_FILE)));
        this.entityManager.addEntity(new Portal(new PositionFloatImpl(80.0f, 100.0f)));
    }

    /**
     * 
     */
    public void update() {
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

}
