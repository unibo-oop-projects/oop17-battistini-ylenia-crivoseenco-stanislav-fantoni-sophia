
package bzzbomber.game.states;

import java.awt.Graphics;

import bzzbomber.controller.KeyObserver;
import bzzbomber.game.StateSwitcher;

/**
 *
 */
public abstract class State {

    protected final StateSwitcher stateSwitcher;
    protected final KeyObserver keyObserver;

    /**
     * @param ss state switcher
     * @param ko key listener
     */
    public State(final StateSwitcher ss, final KeyObserver ko) {
        this.stateSwitcher = ss;
        this.keyObserver = ko;
    }
    /**
     * 
     */
    public abstract void initState();

    /**
     * 
     */
    public abstract void update();

    /**
     * @param g 
     */
    public abstract void draw(Graphics g);

    /**
     * 
     */
    public abstract void handleInput();

    /**
     * @return state
     */
    public abstract StateType getStateType();

    /**
     * @return key observer of this state
     */
    public KeyObserver getKeyObserver() {
        return keyObserver;
    }
}
