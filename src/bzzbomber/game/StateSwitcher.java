
package bzzbomber.game;

import java.awt.Canvas;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JFrame;

import bzzbomber.controller.GameKeyObserver;
import bzzbomber.controller.KeyObserver;
import bzzbomber.controller.KeyObserverType;
import bzzbomber.controller.MenuKeyObserver;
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
    private static final KeyObserverType DEFAULT_KEY_OBSERVER = KeyObserverType.MENU;

    private JFrame mainFrame;
    private Canvas mainCanvas;
    private ConfigManager configManager;
    private Map<StateType, State> states;
    private Map<KeyObserverType, KeyObserver> keyObservers;
    private State currentState;
    private KeyObserver currentKeyObserver;
    private Looper looper;

    /**
     * @param f main frame
     * @param c main canvas
     */
    public StateSwitcher(final JFrame f, final Canvas c) {
        this.mainFrame = f;
        this.mainCanvas = c;
        this.configManager = new ConfigManager();
        this.states = new HashMap<>();
        this.keyObservers = new HashMap<>();
        this.initAllKeyObservers();
        this.initAllStates();
        this.looper = new Looper();
    }

    private void initAllKeyObservers() {
        this.keyObservers.put(KeyObserverType.MENU, new MenuKeyObserver());
        this.keyObservers.put(KeyObserverType.GAME, new GameKeyObserver());
    }

    private void initAllStates() {
        this.states.put(StateType.MENU, new MenuState(this, this.keyObservers.get(KeyObserverType.MENU)));
        this.states.put(StateType.GAME, new GameState(this, this.keyObservers.get(KeyObserverType.GAME)));
    }

    /**
     * 
     */
    public void startDefaultState() {
        this.currentState = this.states.get(DEFAULT_STATE);
        this.currentKeyObserver = this.keyObservers.get(DEFAULT_KEY_OBSERVER);

        this.switchStateTo(this.currentState.getStateType());
    }

    /**
     * @param state state
     */
    public void switchStateTo(final StateType state) {
        this.mainCanvas.removeKeyListener(this.currentKeyObserver);
        this.currentState = this.states.get(state);
        this.currentKeyObserver = this.currentState.getKeyObserver();
        this.mainCanvas.addKeyListener(this.currentKeyObserver);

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
