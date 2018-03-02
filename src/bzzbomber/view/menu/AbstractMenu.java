package bzzbomber.view;

import java.awt.FlowLayout;
import javax.swing.*;

abstract class GenericWindows extends JFrame{
    
	
	/**
	 * this class is used to create a generic frame for all game windows
	 * @author battistini ylenia
	 * 
	 */
	
	private static final long serialVersionUID = 1001324;

	protected JFrame generic(final int widthet, final int heightet, final String string , final String title)
	{
		final JFrame frame= new JFrame(title);
		frame.setLayout(new FlowLayout(FlowLayout.CENTER));
		frame.setSize(widthet, heightet);
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		final ImageIcon icona= new ImageIcon(string);
		frame.setIconImage(icona.getImage());
		return frame;

	}
	
}
