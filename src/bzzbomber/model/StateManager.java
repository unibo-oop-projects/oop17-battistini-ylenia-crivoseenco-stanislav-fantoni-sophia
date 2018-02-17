
package bzzbomber.model;

/**
 *
 */
public interface StateManager {

    /**
     * @return current state
     */
    State getState();

    /**
     * @param state 
     */
    void setState(State state);

}
