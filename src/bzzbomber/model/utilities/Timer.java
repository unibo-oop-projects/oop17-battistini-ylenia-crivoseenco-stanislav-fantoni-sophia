/**
 * 
 */
package bzzbomber.model.utilities;


import javax.swing.JLabel;
import javax.swing.SwingUtilities;

import bzzbomber.view.utilities.Clock;

/**
 * @author Sophia Fantoni
 *
 *
 */

public class GUI {
    
    private Clock clocks;
    /***
     * 
     * @param timerSquare
     * @param numSeconds
     */
    public GUI(final JLabel timerSquare, final int numSeconds) {
        clocks = new Clock(timerSquare, numSeconds);        
        clocks.start();
        new AgentLimit().start();
     }
    
    /***
     * 
     */
    public void stop() {
  	
    	clocks.stopped();
    	System.out.println("Game in pause...");
    	
    	SwingUtilities.invokeLater(new Runnable() {
		
			@Override
			public void run() {
				/*chiamo la classe menu' looser*/
			}
		});
    	
    	
    }
    
    /***
     * 
     * @param ts
     */
    public void returnPlay(JLabel ts) { 
    	clocks = new Clock(ts, clocks.getSeconds()); /*perdo il collegamento al vecchio OK*/
    	clocks.start();
    }
    
  
	public class AgentLimit extends Thread{
        
        public void run() {
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }  

            GUI.this.stop();
        }
    }
    
}