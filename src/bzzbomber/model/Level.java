
package bzzbomber.model;

import java.awt.Point;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import bzzbomber.game.Game;
import bzzbomber.model.entities.EntityManager;
import bzzbomber.model.entities.InsectsImpl;
import bzzbomber.model.utilities.FileLoader;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.Tile;

/**
 *
 */
public class Level {

    public static final String LEVELS_FILE[] = new String[] { "/Map/level1.map", "/Map/level2.map", "/Map/level3.map" };

    private static final String INSECTS_POSITIONS_LVL1 = "/Positions/insects_pos_lvl1.txt";

    private final int[][] gameMap;
    private final EntityManager entityManager;
    private final Model model;

    private final List<Point> insectsPositions;

    /**
     * @param m
     *            model
     * @param levelNum
     *            level number path to level file
     */
    public Level(final Model m, final int levelNum) {
        this.model = m;
        this.gameMap = FileLoader.loadMap(LEVELS_FILE[levelNum]);

        this.insectsPositions = new ArrayList<>();
        this.entityManager = new EntityManager(this.model);
        this.insectsPositions.addAll(FileLoader.loadStartPositionsInsects(INSECTS_POSITIONS_LVL1, Game.WINDOW_WIDTH,
                Game.WINDOW_HEIGHT, 1, Game.GAMEFIELD_HEIGHT_PERCENTAGE, this.getRows(), this.getCols()));

        for (int i = 0; i < this.insectsPositions.size(); i++) {
            this.entityManager.addEntity(new InsectsImpl(this.insectsPositions.get(i), this.model));
        }
    }

    /**
     * 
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

    /**
     * @return insect positions of this level
     */
    public List<Point> getInsectsPositions() {
        return Collections.unmodifiableList(insectsPositions);
    }

    /**
     * @param hitbox
     *            hitbox
     * @return yes/no
     */
    public boolean intersectsWithWall(final Rectangle hitbox) {
        for (int tmpRow = 0; tmpRow < this.getRows(); tmpRow++) {
            for (int tmpCol = 0; tmpCol < this.getCols(); tmpCol++) {
                final Rectangle tmpRect = new Rectangle(tmpCol * this.model.getTileWidth(),
                        tmpRow * this.model.getTileHeight(), this.model.getTileWidth(), this.model.getTileHeight());
                if (tmpRect.intersects(hitbox) && this.gameMap[tmpRow][tmpCol] == TileImg.WALL.getVal().getFirst()) {
                    return true;
                }
            }
        }
        return false;
    }

}
