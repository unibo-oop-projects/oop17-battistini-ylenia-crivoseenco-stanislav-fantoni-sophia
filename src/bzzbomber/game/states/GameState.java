
package bzzbomber.game.states;

import java.awt.Graphics;

import bzzbomber.model.GameWorld;

/**
 *
 */
public class GameState extends State {

    private final GameWorld gameWorld;

    /**
     * 
     */
    public GameState() {
        super();
        this.gameWorld = new GameWorld();

        GlobalManager.setCurrentWorld(this.gameWorld);
    }

    @Override
    public void initState() {
    }

    @Override
    public void update() {
        this.gameWorld.update();
    }

    @Override
    public void draw(final Graphics g) {
        this.gameWorld.draw(g);
    }

    @Override
    public void handleInput() {

    }
}
