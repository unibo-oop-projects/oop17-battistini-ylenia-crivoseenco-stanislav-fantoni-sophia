
package bzzbomber.game.states;

import java.awt.Graphics;

import bzzbomber.model.GameWorld;
import bzzbomber.model.entities.BomberMan;
import bzzbomber.model.utilities.FileLoader;

/**
 *
 */
public class GameState extends State {

    private static final String MAP_FILE = "/Map/level1.map";
    private final BomberMan bomber;
    private final GameWorld gameWorld;

    /**
     * 
     */
    public GameState() {
        super();
        this.bomber = new BomberMan(FileLoader.loadStartPositionBomber(MAP_FILE));
        this.gameWorld = new GameWorld(MAP_FILE);

        GlobalManager.setCurrentWorld(this.gameWorld);
    }

    @Override
    public void initState() {
    }

    @Override
    public void update() {
        this.gameWorld.update();
        this.bomber.update();
    }

    @Override
    public void draw(final Graphics g) {
        this.gameWorld.draw(g);
        this.bomber.draw(g);
    }

    @Override
    public void handleInput() {

    }
}
