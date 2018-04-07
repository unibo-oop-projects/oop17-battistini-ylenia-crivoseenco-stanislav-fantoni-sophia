
package bzzbomber.model;

import java.awt.Point;
import java.awt.geom.Point2D;

import bzzbomber.model.entitiesnew.Bomb;
import bzzbomber.model.entitiesnew.Block;
import bzzbomber.model.entitiesnew.Door;
import bzzbomber.model.entitiesnew.EntityManager;
import bzzbomber.model.entitiesnew.InsectsImpl;
import bzzbomber.model.utilities.FileLoader;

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
        // this.entityManager.addEntity(new Door(this.model, new Point2D.Float(80.0f,
        // 100.0f)));
        // this.entityManager.addEntity(new Box(this.model, new Point2D.Float(180.0f,
        // 100.0f)));
        // this.entityManager.addEntity(new Bomb(this.model, new Point2D.Float(280.0f,
        // 100.0f)));
        this.entityManager.addEntity(new Door(new Point(80, 100)));
        this.entityManager.addEntity(new Block(new Point(180, 100)));
        this.entityManager.addEntity(new Bomb(new Point(280, 100)));
        this.entityManager.addEntity(new InsectsImpl(new Point(300, 300)));
        this.entityManager.addEntity(new InsectsImpl(new Point(250, 250)));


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
