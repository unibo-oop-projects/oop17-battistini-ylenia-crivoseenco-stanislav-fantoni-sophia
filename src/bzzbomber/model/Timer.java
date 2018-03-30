/**
 * 
 */
package bzzbomber.model;

import java.util.ArrayList;

import bzzbomber.controller.TimerAgent;
import bzzbomber.view.hud.TimerGUI;

/**
 * 
 * @author Sophia Fantoni
 *
 */
public class Timer {

    private final ArrayList<TimerEventListener> listeners;
    private int seconds;
        
    public Timer(int base) {
        this.seconds = base;
        this.listeners = new ArrayList<TimerEventListener>();
        }
        
    public void dec() {
                this.seconds--;
                System.out.println(this.seconds + "s left");
                notifyEvent(new TimerEvent(this.seconds));
                if(this.seconds==0) {
                        new TimerAgent(this).interrupt();
                        new TimerGUI(this).timeFinish();
                }
        }
        
        
        public int getValue(){
                return this.seconds;
        }
        
        public void addListener(TimerEventListener l) {
                listeners.add(l);
        }
        
        private void notifyEvent(TimerEvent ev) {
                for (TimerEventListener l: listeners) {
                        l.counterChanged(ev);
                }
        }
}
