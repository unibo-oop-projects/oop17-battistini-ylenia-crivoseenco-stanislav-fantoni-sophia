/**
 * 
 */
package bzzbomber.model;

import java.util.ArrayList;

/**
 * 
 * @author Sophia Fantoni
 *
 */
public class Timer {

    private final ArrayList<TimerEventListener> listeners;
    private int seconds;

    public Timer(final int base) {
        this.seconds = base;
        this.listeners = new ArrayList<TimerEventListener>();
    }

    public void dec() {
        this.seconds--;
        System.out.println(this.seconds + "s left");
        notifyEvent(new TimerEvent(this.seconds));
    }

    public int getValue() {
        return this.seconds;
    }

    public void addListener(final TimerEventListener l) {
        listeners.add(l);
    }

    private void notifyEvent(final TimerEvent ev) {
        for (TimerEventListener l : listeners) {
            l.counterChanged(ev);
        }
        /*qui?*/
        if (this.seconds==0) {
            
        }
    }

    public void setSecond(final int seconds) {
        this.seconds = seconds;
        notifyEvent(new TimerEvent(this.seconds));
    }
}
