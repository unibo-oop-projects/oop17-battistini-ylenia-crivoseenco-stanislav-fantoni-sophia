package bzzbomber.view;
import java.awt.*;
import javax.swing.*;

/**
* this class set the frame background
* @author battistini ylenia 
*/

public class BackgroundFrame extends JPanel implements Background{

	private static final long serialVersionUID = 100779;
	private Image immagine;
	private Graphics graph;
	
	 protected BackgroundFrame() {  
	        this.immagine = null;  
	    }
	 
	protected BackgroundFrame(final String url) {
		this.immagine = Toolkit.getDefaultToolkit().createImage(url);
		 loading(immagine);

	}

	final public void loading(final Image img) {
	    try {
		      final MediaTracker media = new MediaTracker(this);
		      media.addImage(immagine, 0);
		      media.waitForID(0);   
	    } catch (InterruptedException e) {
	      e.printStackTrace();
	    }
	  }

	  final public void paintComponent(final Graphics graph) {
	    setOpaque(false);
	    graph.drawImage(immagine, 0, 0, null);
	    super.paintComponent(graph);
	  }

}
