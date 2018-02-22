
package bzzbomber.game.states;

import java.awt.Graphics;

import bzzbomber.controller.KeyObserver;
import bzzbomber.game.StateSwitcher;
import bzzbomber.model.GameWorld;

/**
 *
 */
public class GameState extends State {

    private final GameWorld gameWorld;
    private final StateType type;

    /**
     * @param ss state switcher
     * @param ko key observer
     */
    public GameState(final StateSwitcher ss, final KeyObserver ko) {
        super(ss, ko);
        this.gameWorld = new GameWorld(stateSwitcher, keyObserver);
        this.type = StateType.MENU;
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

    @Override
    public StateType getStateType() {
        return this.type;
    }
}
