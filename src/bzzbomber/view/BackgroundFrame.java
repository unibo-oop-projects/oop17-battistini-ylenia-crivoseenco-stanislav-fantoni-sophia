package bzzbomber.view;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.MediaTracker;
import java.awt.Toolkit;

import javax.swing.*;

/**
* this class set the background of frame
* @author battistini ylenia 
*/

public class BackgroundFrame extends JPanel  implements Background{

	private static final long serialVersionUID = 100779;
	final String urlimage;
	private Image immagine;
	
	BackgroundFrame(final String url){
		this.urlimage=url;
	}

	
	  public void backgroundSwing(final String urlimage) {
		  
	    immagine = Toolkit.getDefaultToolkit().createImage(urlimage);
	    loading(immagine);
	  }

	  public void loading(final Image img) {
	    try {
		      final MediaTracker media = new MediaTracker(this);
		      media.addImage(img, 0);
		      media.waitForID(0);
	    } catch (InterruptedException e) {
	      e.printStackTrace();
	    }
	  }

	  public void paintComponent(final Graphics graph) {
	    setOpaque(false);
	    graph.drawImage(immagine, 0, 0, null);
	    super.paintComponent(graph);
	  }

}
