/**
 * 
 */
package bzzbomber.view.model;

/**
 * @author Sophia Fantoni
 *
 */
public class TimerEvent {

    private final int value;
    
    /**
     *  The costructor takes the init value.
     * @param valu
     */
    public TimerEvent(final int val) {
        this.value = val;
    }
	
    /**
     * 
     * @return
     */
    public int getValue() {
        return this.value;
    }

}
