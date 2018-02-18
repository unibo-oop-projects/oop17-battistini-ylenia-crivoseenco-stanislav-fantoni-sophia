
package bzzbomber.model;

import java.awt.Graphics;

import bzzbomber.model.utilities.PositionFloatImpl;
import bzzbomber.model.utilities.PositionIntImpl;
import bzzbomber.view.Tile;

/**
 *
 */
public class GameState extends State {

    private BomberMan bomber;
    /**
     * 
     */
    public GameState() {
        super();
        this.bomber = new BomberMan(StateManager.getCurrentGame(), new PositionFloatImpl(3.0f, 4.0f));
    }

    @Override
    public void initState() {
    }

    @Override
    public void update() {
        this.bomber.update();
    }

    @Override
    public void draw(final Graphics g) {
        // Prepare images to draw
        final Map gameMap = StateManager.getCurrentGame().getModel().getGameMap();

        for (int y = 0; y < gameMap.getRows(); y++) {
            for (int x = 0; x < gameMap.getColumns(); x++) {
                Tile tile = gameMap.getMap()[y][x];
                tile.draw(g, new PositionIntImpl(x, y));
            }
        }

        this.bomber.draw(g);
    }

    @Override
    public void handleInput() {

    }

}
