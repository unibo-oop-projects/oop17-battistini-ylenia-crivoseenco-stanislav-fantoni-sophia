
package bzzbomber.model;

import java.awt.Graphics;

import bzzbomber.model.utilities.FileLoader;
import bzzbomber.model.utilities.Position;
import bzzbomber.model.utilities.PositionIntImpl;
import bzzbomber.view.Tile;
import bzzbomber.view.TileImpl;

/**
 *
 */
public class GameWorld {

    private final Map gameMap;

    /**
     * @param path to the map file
     */
    public GameWorld(final String path) {
        this.gameMap = FileLoader.loadMap(path);
    }

    /**
     * 
     */
    public void update() {

    }

    /**
     * @param g "brush"
     */
    public void draw(final Graphics g) {
        for (int y = 0; y < this.gameMap.getRows(); y++) {
            for (int x = 0; x < this.gameMap.getColumns(); x++) {
                final Tile tile = gameMap.getMap()[y][x];
                final Position<Number> position = new PositionIntImpl(x * TileImpl.WIDTH, y * TileImpl.HEIGHT);
                tile.draw(g, position);
            }
        }
    }

    /**
     * @return gameMap
     */
    public Map getGameMap() {
        return gameMap;
    }

}
