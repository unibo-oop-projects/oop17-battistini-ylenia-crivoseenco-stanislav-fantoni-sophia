
package bzzbomber.view;

/**
 *
 */
public interface MapLoader {

    /**
     * @param path string path to load a file with map matrix
     */
    void loadMap(String path);

    /**
     * @return map structure containing all tiles initialized from file
     */
    GameField getMap();
}
