/**
 * 
 */
package bzzbomber.view;

import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.JDialog;
import javax.swing.JFrame;

/**
 * @author Sophia Fantoni
 *
 */
public class PauseMenu {
	
	private static final double WIDTH = 0.4;
    private static final double HEIGHT = 0.35;
    
    private final Dimension sizeScreen = Toolkit.getDefaultToolkit().getScreenSize();
    private final JDialog window;
    
    public PauseMenu(JFrame jf) {
    	window = new JDialog();
    	window.setTitle("Pause Menu");
    	
    }
    
    
    /**
     * devo decidere se creare una nuova finestra o usare OptionalPane
     */

}
