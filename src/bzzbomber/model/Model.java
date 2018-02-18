
package bzzbomber.model;

import java.util.List;

/**
 *
 */
public class Model {

    private static final String MAP_FILE = "/Map/level1.map";
    private int rows;
    private int columns;
    private Map gameMap;
    private List<Entity> entities;

    /**
     * 
     */
    public Model() {
        this.initModel();
    }

    private void initModel() {
        this.gameMap = MapLoader.loadMap(MAP_FILE);
    }

    /**
     * 
     */
    public void update() {
        
    }

    /**
     * 
     */
    public void draw() {
        
    }

    /**
     * @return entities
     */
    public Map getGameMap() {
        return gameMap;
    }
}
