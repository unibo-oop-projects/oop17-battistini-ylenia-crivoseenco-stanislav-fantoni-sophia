
package bzzbomber.game.states;

import java.awt.Graphics;

import bzzbomber.game.StateSwitcher;

/**
 *
 */
public abstract class State {

    protected final StateSwitcher stateSwitcher;
    protected final StateType stateType;

    /**
     * @param t state type
     * @param ss state switcher
     */
    public State(final StateType t, final StateSwitcher ss) {
        this.stateType = t;
        this.stateSwitcher = ss;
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
    public StateType getStateType() {
        return this.stateType;
    }

}
