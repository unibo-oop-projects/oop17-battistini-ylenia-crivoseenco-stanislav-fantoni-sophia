
package bzzbomber.game.states;

import bzzbomber.game.Game;
import bzzbomber.model.GameWorld;

/**
 *
 */
public class GlobalManager {

    private static Game currentGame;
    private static GameWorld currentWorld;
    private static State currentState;

    /**
     * 
     */
    protected GlobalManager() {
    }

    /**
     * @return current game instance
     */
    public static Game getCurrentGame() {
        return currentGame;
    }

    /**
     * @param game to reference
     */
    public static void setGame(final Game game) {
        currentGame = game;
    }

    /**
     * @return world
     */
    public static GameWorld getCurrentWorld() {
        return currentWorld;
    }

    /**
     * @param currentWorld world
     */
    public static void setCurrentWorld(final GameWorld currentWorld) {
        GlobalManager.currentWorld = currentWorld;
    }

    /**
     * @return current state
     */
    public static State getState() {
        return currentState;
    }

    /**
     * @param state new state
     */
    public static void setState(final State state) {
        currentState = state;
    }

}
