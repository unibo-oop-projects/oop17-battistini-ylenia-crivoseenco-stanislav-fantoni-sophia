
package bzzbomber.model;

import bzzbomber.game.Game;

/**
 *
 */
public class StateManager {

    private static Game currentGame;
    private static State currentState;

    /**
     * 
     */
    protected StateManager() {
    }

    /**
     * @return current game instance
     */
    public static Game getCurrentGame() {
        return currentGame;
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

    /**
     * @param game to reference
     */
    public static void setGame(final Game game) {
         currentGame = game;
    }

}
