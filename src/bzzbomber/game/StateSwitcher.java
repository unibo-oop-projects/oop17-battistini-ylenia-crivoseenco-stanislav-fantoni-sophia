
package bzzbomber.game;

import java.awt.Canvas;
import java.awt.event.KeyListener;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JFrame;

import bzzbomber.game.states.GameState;
import bzzbomber.game.states.Looper;
import bzzbomber.game.states.MenuState;
import bzzbomber.game.states.State;
import bzzbomber.game.states.StateType;

/**
 *
 */
public class StateSwitcher {

    private static final StateType DEFAULT_STATE = StateType.MENU;

    private final JFrame mainFrame;
    private final Canvas mainCanvas;
    private final ConfigManager configManager;
    private final Map<StateType, State> states;
    private State currentState;
    private final Looper looper;

    /**
     * @param f main frame
     * @param c main canvas
     */
    public StateSwitcher(final JFrame f, final Canvas c) {
        this.mainFrame = f;
        this.mainCanvas = c;
        this.configManager = new ConfigManager();

        this.states = new HashMap<>();

        this.initAllStates();

        this.looper = new Looper();
    }

    private void initAllStates() {
        this.states.put(StateType.MENU, new MenuState(this));
        this.states.put(StateType.GAME, new GameState(this));
    }

    /**
     * 
     */
    public void startDefaultState() {
        this.currentState = this.states.get(DEFAULT_STATE);
        this.switchStateTo(this.currentState.getStateType());
    }

    /**
     * @param state state
     */
    public void switchStateTo(final StateType state) {
        contextChange(state);
        runLooper();
    }

    private void contextChange(final StateType state) {
        final KeyListener[] keyListeners = this.mainFrame.getKeyListeners();
        for (final KeyListener k : keyListeners) {
            this.mainFrame.removeKeyListener(k);
        }

        this.currentState = this.states.get(state);
        this.currentState.initState();
    }

    private void runLooper() {
        this.looper.setMainCanvas(this.mainCanvas);
        this.looper.setState(this.currentState);
        this.looper.start();
    }

    /**
     * @return main Frame
     */
    public JFrame getMainFrame() {
        return mainFrame;
    }

    /**
     * @return canvas
     */
    public Canvas getMainCanvas() {
        return mainCanvas;
    }

    /**
     * @return main config manager
     */
    public ConfigManager getConfigManager() {
        return configManager;
    }
}
