
package bzzbomber.model;

/**
 *
 */
public class StateManager {

    private static State currentState;

    /**
     * 
     */
    protected StateManager() {
        currentState = null;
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
