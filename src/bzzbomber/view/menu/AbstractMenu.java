package bzzbomber.view.menu;

import java.awt.Color;
import java.awt.Image;

import javax.swing.*;

abstract class AbstractMenu extends JFrame{
    
	
	/**
	 * this class is used to create a generic frame for all game windows
	 * @author battistini ylenia
	 * 
	 */
	
	private static final long serialVersionUID = 1001324;
	private static final String NAME = "Bomberman";
	private static final String NAMEIMAGE = "res/Images/bomba.png";
	private static final int WIDHTIMAGEBOTTON = 80;
	private static final int HEIGHTIMAGEBOTTON = 70 ;
	private static final int WIDTHTITLEIMAGE = 560;
	private static final int HEIGHTITLEIMAGE = 140;
    

	protected JFrame create()// METTERE IL FRAME APOSTO AL CENTRO DELLO SCHERMO 
	{
		final JFrame frame= new JFrame(NAME);
		frame.setResizable(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		final ImageIcon icona= new ImageIcon(NAMEIMAGE);
		frame.setIconImage(icona.getImage());
		return frame;

	}
	
	
	protected JButton setImageButton(final String image, final String namebutton) 
	{
		final JButton genericbutton= new JButton();
		final ImageIcon imageicon=new ImageIcon(image);
		final Image scaledImage = imageicon.getImage().getScaledInstance(WIDHTIMAGEBOTTON , HEIGHTIMAGEBOTTON, Image.SCALE_DEFAULT);
		imageicon.setImage(scaledImage);
		genericbutton.setIcon(imageicon);
	    genericbutton.setBorderPainted(false);
	    genericbutton.setContentAreaFilled(false);
	    genericbutton.setOpaque(true);
	    genericbutton.setText(namebutton);
	    genericbutton.setForeground(Color.BLUE);
	    genericbutton.setBackground(Color.WHITE);
	   
	    return genericbutton;
	}
	
	
	protected JButton setTitleButton(final String image) // non bisogna dare la possibilita di cliccare sopra al bottone
	{
		final JButton genericbutton= new JButton();
		final ImageIcon imageicon=new ImageIcon(image);
		final Image scaledImage = imageicon.getImage().getScaledInstance(WIDTHTITLEIMAGE , HEIGHTITLEIMAGE, Image.SCALE_DEFAULT);
		imageicon.setImage(scaledImage);
		genericbutton.setIcon(imageicon);
	    genericbutton.setBorderPainted(false);
	    genericbutton.setContentAreaFilled(false);
	    genericbutton.setOpaque(false);
	   
	    return genericbutton;
	}
	
	
	protected JButton createBackButton()
	{
		 return  new JButton("Back to menu");
		 
	}
	
}
