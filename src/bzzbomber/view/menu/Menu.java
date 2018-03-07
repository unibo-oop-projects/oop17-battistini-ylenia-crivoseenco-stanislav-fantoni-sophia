package bzzbomber.view.menu;

import java.awt.*;
import javax.swing.*;

public final class Menu extends AbstractMenu {

	/**
	 * this class implements a welcome menu
	 * this class extends a generic windows to create a frame
	 * 
	 * @author battistini ylenia
	 */
	
	private static final long serialVersionUID = 10002122;
	private static final int WIDHTIMAGEBOTTON = 90;
	private static final int HEIGHTIMAGEBOTTON = 70;

	protected Menu() {
		
		
		final int TOP=5;
		final int LEFT=30;
		final int BOTTOM=5;
		final int RIGHT=230;
		
		JFrame frame= new JFrame();
		frame= create();
		frame.setLayout(new BorderLayout());
		 
		
	    JButton start = new JButton();
	    start=setImageButton("res/Images/startfinal.png", "START GAME",  WIDHTIMAGEBOTTON , HEIGHTIMAGEBOTTON );
	    JButton besttenranking = new JButton();
	    besttenranking=setImageButton("res/Images/stella.png", "BEST SCORES",  WIDHTIMAGEBOTTON , HEIGHTIMAGEBOTTON );
	    JButton preferences = new JButton(); 
	    preferences=setImageButton("res/Images/preferencesfinal.png", "PREFERENCES",  WIDHTIMAGEBOTTON, HEIGHTIMAGEBOTTON );
	    JButton selectavatar = new JButton();
	    selectavatar=setImageButton("res/Images/avatar.png", "SELECT AVATAR",  WIDHTIMAGEBOTTON , HEIGHTIMAGEBOTTON);
	    JButton information = new JButton();
	    information=setImageButton("res/Images/infofinal.png", "INFORMATIONS",  WIDHTIMAGEBOTTON , HEIGHTIMAGEBOTTON);
	  
	    
	    final JPanel pannello= new JPanel(new GridBagLayout());
	    pannello.setBackground(Color.lightGray);
	    final  GridBagConstraints constant = new GridBagConstraints();
	    constant.gridy=0;
	    constant.insets= new Insets(TOP,LEFT,BOTTOM,RIGHT);
	    constant.fill= GridBagConstraints.HORIZONTAL;
	    pannello.add(start, constant);
	    constant.gridy++;
	    pannello.add(besttenranking, constant); 
	    constant.gridy++;
	    pannello.add(preferences, constant); 
	    constant.gridy++;
	    pannello.add(selectavatar, constant);
	    constant.gridy++;
	    pannello.add(information, constant);
	    
	    final JPanel pane=new JPanel(new FlowLayout());
	    pane.add(pannello, FlowLayout.LEFT);
	    pane.setBackground(Color.lightGray);
	    
	    
	    JPanel panel = new JPanel(new GridBagLayout());
	    panel=setTitleButton("res/Images/BzzBomberman.png");
	   
	    final ImgPanel imagepane = new ImgPanel("res/Images/Bomberman.png"); 
	    imagepane.setBackground(Color.lightGray);
	  
	
	    frame.getContentPane().add(panel, BorderLayout.NORTH);
	    frame.getContentPane().add(pane, BorderLayout.WEST);
	    frame.getContentPane().add(imagepane, BorderLayout.CENTER);
	    frame.pack();
	    
		frame.setVisible(true);
		
  } 


	public static void main(final String[] args) {
	    new Menu(); //da togliere mi serve solo per provare se funziona
	}
}
