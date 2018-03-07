package bzzbomber.view.menu;
import java.awt.*;

import javax.swing.*;

/**
* this class set the frame background
* @author battistini ylenia 
*/

public class ImgPanel extends JPanel {

	private static final long serialVersionUID = 10020831;
	private final int drawImageX= -3;
	private final int drawImageY= 45; 
	final private Image img1;
	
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
