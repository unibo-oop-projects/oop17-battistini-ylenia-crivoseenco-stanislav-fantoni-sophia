package bzzbomber.view;

import java.awt.FlowLayout;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

/**
 * This class is used to create a generic frame for all game windows.
 * We use this class such as a superclass for every window, that he should create.
 * 
 * @author battistini ylenia
 * 
 */

public class GenericWindows extends JFrame {

	private static final long serialVersionUID = 1001324;

	/**
	 * This function create a JFrame from the specifications established.
	 * 
	 * @param widthet
	 * The width of the window.
	 * 
	 * @param heightet
	 * The height of the window.
	 * 
	 * @param iconPath
	 *The path of the image that used to the icon in window.
	 *
	 * @param title 
	 *The title of the window.
	 * 
	 * @return a Frame, with the parameters established.
	 */
	
	protected JFrame generic(final int widthet, final int heightet, final String iconPath, final String title) {	
		final JFrame frame = new JFrame(title);
		frame.setLayout(new FlowLayout(FlowLayout.CENTER));
		frame.setSize(widthet, heightet);
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		final ImageIcon icona = new ImageIcon(iconPath);
		frame.setIconImage(icona.getImage());
		return frame;
	}
	
}
