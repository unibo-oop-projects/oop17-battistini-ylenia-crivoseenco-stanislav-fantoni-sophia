package bzzbomber.view.menu;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Toolkit;

import javax.swing.*;

abstract class AbstractMenu extends JFrame{
    
	
	/**
	 * this class is used to create a generic frame for all game windows
	 * @author battistini ylenia
	 * 
	 */
	
	private static final long serialVersionUID = 1001324;
	private static final String NAME = " Bzz Bomberman";
	private static final String NAMEIMAGE = "res/Images/bomba.png";
	private static final int TOP=5;
	private static final int POSITION=290;
	private static final int DISTANCE=25;
	private static final int RIGHT=250;
    

	protected JFrame create()
	{
		final JFrame frame= new JFrame(NAME);
		final Dimension screenSize = Toolkit.getDefaultToolkit ( ).getScreenSize ( );
		frame.setLocation ( ( screenSize.width /4) - ( frame.getWidth ( )/2  ), (screenSize.height /4) - ( frame.getHeight ( ) /2) );
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		final ImageIcon icona= new ImageIcon(NAMEIMAGE);
		frame.setIconImage(icona.getImage());
		return frame;

	}
	
	
	protected JButton setImageButton(final String image, final String namebutton, final int widhtimage, final int heightimage) 
	{
		final JButton genericbutton= new JButton();
		final Font buttonfont=new Font("Candy Round BTN Lt", Font.BOLD,30) ;
		final ImageIcon imageicon=new ImageIcon(image);
		final Image scaledImage = imageicon.getImage().getScaledInstance(widhtimage , heightimage, Image.SCALE_DEFAULT);
		imageicon.setImage(scaledImage);
		genericbutton.setIcon(imageicon);
	    genericbutton.setBorderPainted(false);
	    genericbutton.setContentAreaFilled(false);
	    genericbutton.setOpaque(true);
	    genericbutton.setText(namebutton);
	    genericbutton.setFont(buttonfont);
	    genericbutton.setForeground(Color.BLUE);
	    genericbutton.setBackground(Color.WHITE);
	   
	    return genericbutton;
	}
	
	
	protected JPanel setTitleButton(final String image, final int top, final int position, final int distance, final int right ) 
	{
		 final JPanel panel = new JPanel(new GridBagLayout());
		 final GridBagConstraints constant = new GridBagConstraints();
		 constant.insets= new Insets(top,position,distance,right);
		 final JLabel lblTitle = new JLabel();
		        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
		        lblTitle.setIcon(new ImageIcon(image));
		        constant.gridwidth = 0;
		        panel.add(lblTitle, constant);
		        constant.gridy++;
		        panel.setBackground(Color.lightGray);
		  return panel;
	}
	
	
	protected JButton createBackButton()
	{
		 return  new JButton("Back to menu");
		 
	}
	
}
