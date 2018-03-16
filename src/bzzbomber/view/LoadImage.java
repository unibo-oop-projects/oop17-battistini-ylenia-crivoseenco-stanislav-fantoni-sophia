/**
 * 
 */
package bzzbomber.view;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.event.WindowAdapter;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;

import com.sun.glass.events.WindowEvent;
import com.sun.prism.Graphics;

import sun.font.CreatedFontTracker;


/**
 * @author Sophia Fantoni
 *
 */
public class LoadImage extends Component {
	
	public static JButton createButt() {
		final ImageIcon image = new ImageIcon("res/hud/cuore3.png");
	    final JButton butt = new JButton();
	    butt.setIcon(image);
	    butt.setBorderPainted(false);
	    
	    return butt;
	}
    
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -4583202822493781533L;
	private static BufferedImage img;
	Graphics2D g = img.createGraphics();
	

	/* Draw the image, applying the filter */

	public void paint(Graphics2D g1) {
    	g1.drawImage(img, 0, 0, null);
    }

    public LoadImage() {
       try {
           img = ImageIO.read(new File("res/hud/cuore3.png"));
       } catch (IOException e) {
    	   System.out.println("Eccezione!");
       }
       

    }

    public Dimension getPreferredSize() {
        if (img == null) {
             return new Dimension(100,100);
        } else {
           return new Dimension(img.getWidth(null), img.getHeight(null));
       }
    }

    public static void main(String[] args) {

        JFrame f = new JFrame("Load Image Sample");
            
       /* f.addWindowListener(new WindowAdapter(){
                public void windowClosing(WindowEvent e) {
                    System.exit(0);
                }
            });
        */
        
     //   f.add(new LoadImage());
        JButton b = createButt();
        f.add(b);
        f.pack();
        f.setVisible(true);

    }
    
}
