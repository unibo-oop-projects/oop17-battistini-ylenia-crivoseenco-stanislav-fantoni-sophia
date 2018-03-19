/**
 * 
 */
package bzzbomber.view.utilities;

import java.lang.reflect.InvocationTargetException;

import javax.swing.JLabel;
import javax.swing.SwingUtilities;


/**
 * @author Sophia Fantoni
 *
 */
public class Clock extends Thread{
	private int seconds;
	private boolean stop;	
	private final JLabel timerSquare;

	public Clock(final JLabel timerSquare, final int numSeconds) {
		this.seconds = numSeconds;
		this.stop = false;
		this.timerSquare = timerSquare;
	}
	
	@Override
	public void run() {
		while(!stop) {
			try {
				SwingUtilities.invokeAndWait(new Runnable() {
					public void run() {
						timerSquare.setText(" " + Integer.toString(Clock.this.seconds) + "s  left   ");
					}
				});	
			} catch(InvocationTargetException e) {
				e.printStackTrace();
			} catch (InterruptedException e1) {
				e1.printStackTrace();
			}
		
			seconds -= 1;
		
			if(seconds== -1 ) {
				stopped();
			/*manderà un segnale all'osservatore per dire LOOSER*/
			}
		
			try {
				Thread.sleep(1000);
			} catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
	/**
	 * 
	 */
	public void stopped() {
		this.stop = true;
	}
	
	/**
	 * 
	 * @return
	 */
	public int getSeconds() {
		return this.seconds;
	}
		
	/**
	 * 
	 */
	public void rePlay() {
		setSeconds(getSeconds());
		this.stop = false;
	}
	
	
	private void setSeconds(int seconds) {
		this.seconds = seconds;
	}

}
