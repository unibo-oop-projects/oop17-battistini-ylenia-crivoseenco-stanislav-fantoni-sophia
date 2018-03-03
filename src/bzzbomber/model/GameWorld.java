
package bzzbomber.model;

import java.util.HashMap;
import java.util.Map;

import bzzbomber.model.entities.BomberMan;
import bzzbomber.model.entities.Door;
import bzzbomber.model.entities.EntityManager;
import bzzbomber.model.utilities.FileLoader;
import bzzbomber.model.utilities.PositionFloatImpl;

/**
 *
 */
public class GameWorld {

    private static final String BOMBER_POSITION = "/Positions/bomber_pos.txt";

    private final EntityManager entityManager;

    private Map<String, Level> levels;
    private Level currentLevel;

    /**
     * 
     */
    public GameWorld() {
        this.levels = new HashMap<>();
        this.levels.put("level1", new Level(Level.LEVEL1_FILE));
        this.currentLevel = this.levels.get("level1");

        this.entityManager = new EntityManager(new BomberMan(this, FileLoader.loadStartPositionBomber(BOMBER_POSITION)));
        this.entityManager.addEntity(new Door(this, new PositionFloatImpl(80.0f, 100.0f)));

    }

    /**
     * 
     */
    public void update() {
        this.entityManager.update();
    }

    /**
     * @return entityManager
     */
    public EntityManager getEntityManager() {
        return entityManager;
    }

    /**
     * @return current level
     */
    public Level getCurrentLevel() {
        return currentLevel;
    }

}
