
package bzzbomber.model;

import bzzbomber.model.entities.Box;
import bzzbomber.model.entities.Door;
import bzzbomber.model.entities.EntityManager;
import bzzbomber.model.entities.Bomb;
import bzzbomber.model.utilities.FileLoader;
import bzzbomber.model.utilities.PositionFloatImpl;

/**
 *
 */
public class Level {

    public static final String LEVEL1_FILE = "/Map/level1.map";
    public static final String LEVEL2_FILE = "/Map/level2.map";
    public static final String LEVEL3_FILE = "/Map/level3.map";

    private final int[][] gameMap;
    private final EntityManager entityManager;
    private final Model model;

    /**
     * @param m
     *            model
     * @param path
     *            path to level file
     */
    public Level(final Model m, final String path) {
        this.model = m;
        this.gameMap = FileLoader.loadMap(path);
        this.entityManager = new EntityManager(this.model);
        this.entityManager.addEntity(new Door(this.model, new PositionFloatImpl(80.0f, 100.0f)));
        this.entityManager.addEntity(new Box(this.model, new PositionFloatImpl(180.0f, 100.0f)));
        this.entityManager.addEntity(new Bomb(this.model, new PositionFloatImpl(280.0f, 100.0f)));
    }

    /**
     * 
     */
    public void update() {
        this.entityManager.update();
    }

    /**
     * @return gameMap
     */
    public int[][] getGameMap() {
        return gameMap;
    }

    /**
     * @return entity manager
     */
    public EntityManager getEntityManager() {
        return entityManager;
    }

    /**
     * @return num of rows
     */
    public int getRows() {
        return gameMap.length;
    }

    /**
     * @return num of cols
     */
    public int getCols() {
        if (this.getRows() > 0) {
            return gameMap[0].length;
        }
        return 0;
    }

}
