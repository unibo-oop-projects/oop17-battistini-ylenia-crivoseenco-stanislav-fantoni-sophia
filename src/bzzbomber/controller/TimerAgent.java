/**
 * 
 */
package bzzbomber.controller;

import bzzbomber.model.Timer;

/**NON SERVE PIU' (?)
 * 
 * @author Sophia Fantoni
 *
 */
public class TimerAgent extends Thread {

    private final Timer counter;
    private volatile boolean stopped;

    /**
	 * 
	 * @param c
	 */
	public TimerAgent(final Timer c) {
		super();
		counter = c;
	}
	/**
	 * 
	 */
	public void run() {
		stopped = false;
		while (!stopped) {
			counter.dec();
			try {
				Thread.sleep(1000);
			} catch (Exception ex) {
			}
		}
	}
	
	/**
	 * 
	 */
	public void interrupt() {
		super.interrupt();
		stopped = true;
	}
	
}
