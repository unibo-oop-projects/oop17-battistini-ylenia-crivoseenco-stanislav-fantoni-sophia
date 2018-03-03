
package bzzbomber.model;

import bzzbomber.model.utilities.FileLoader;

/**
 *
 */
public class Level {

    public static final String LEVEL1_FILE = "/Map/level1.map";

    private final int[][] gameMap;

    /**
     * @param path path to level file
     */
    public Level(final String path) {
        this.gameMap = FileLoader.loadMap(path);
    }

    /**
     * @return gameMap
     */
    public int[][] getGameMap() {
        return gameMap;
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
