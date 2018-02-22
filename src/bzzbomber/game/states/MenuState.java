
package bzzbomber.game.states;

import java.awt.Graphics;

import bzzbomber.controller.KeyObserver;
import bzzbomber.game.StateSwitcher;

/**
 *
 */
public class MenuState extends State {

    private final StateType type;

    /**
     * @param ss state switcher
     * @param ko key observer
     */
    public MenuState(final StateSwitcher ss, final KeyObserver ko) {
        super(ss, ko);
        this.type = StateType.MENU;
    }

    @Override
    public void initState() {

    }

    @Override
    public void update() {
        if (this.keyObserver.isStartButtonPressed()) {
            this.stateSwitcher.switchStateTo(StateType.GAME);
        }
    }

    @Override
    public void draw(final Graphics g) {
        g.drawString("Press the P button to start game", 400, 200);
    }

    @Override
    public void handleInput() {

    }

    @Override
    public StateType getStateType() {
        return this.type;
    }

}
