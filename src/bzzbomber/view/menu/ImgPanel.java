package bzzbomber.view.menu;
import java.awt.*;

import javax.swing.*;

/**
* this class set the frame background
* @author battistini ylenia 
*/

public class ImgPanel extends JPanel {

	private static final long serialVersionUID = 10020831;
	final private Image img1;
	final private int drawImageX= -44;
	final private int drawImageY= 50;
	
	public ImgPanel(final String urlimage){
		final Toolkit tk = Toolkit.getDefaultToolkit();
		img1 = tk.getImage(urlimage);
		final MediaTracker mt = new MediaTracker(this);
		mt.addImage(img1, 1);
		try { 
			mt.waitForAll(); 
		}catch (InterruptedException e){}
	}
	
	@Override
	protected void paintComponent(final Graphics g){
		super.paintComponent(g);
		g.drawImage(img1, drawImageX, drawImageY, null);
	}

}
