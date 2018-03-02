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

	protected Menu() {
		
		
		final int TOP=5;
		final int LEFT=30;
		final int BOTTOM=5;
		final int RIGHT=200;
		
		JFrame frame= new JFrame();
		frame= create();
		frame.setLayout(new BorderLayout());
		JButton titlebutton = new JButton();
	    titlebutton=setTitleButton("res/Images/super_bomberman.png");
	    JButton start = new JButton();
	    start=setImageButton("res/Images/startfinal.png", "START GAME");
	    JButton besttenranking = new JButton();
	    besttenranking=setImageButton("res/Images/stella.png", "BEST SCORES");
	    JButton preferences = new JButton(); 
	    preferences=setImageButton("res/Images/preferencesfinal.png", "PREFERENCES");
	    JButton selectavatar = new JButton();
	    selectavatar=setImageButton("res/Images/avatar.png", "SELECT AVATAR");
	    JButton information = new JButton();
	    information=setImageButton("res/Images/infofinal.png", "INFORMATIONS");
	  
	    
	    final JPanel pannello= new JPanel(new GridBagLayout());
	    pannello.setBackground(Color.lightGray);
	  
	    final  GridBagConstraints constant = new GridBagConstraints();
	    constant.gridy=0;
	    constant.insets= new Insets(TOP,LEFT,BOTTOM,RIGHT);
	    constant.fill= GridBagConstraints.HORIZONTAL;
	    pannello.add(titlebutton);
	    constant.gridy+=8;
	    pannello.add(start, constant);
	    constant.gridy++;
	    pannello.add(besttenranking, constant); 
	    constant.gridy++;
	    pannello.add(preferences, constant); 
	    constant.gridy++;
	    pannello.add(selectavatar, constant);
	    constant.gridy++;
	    pannello.add(information, constant);
	    
	    final ImgPanel imagepane = new ImgPanel("res/Images/bombermanbackground.png");
	    imagepane.setBackground(Color.lightGray);
	  
	    final JPanel pane=new JPanel(new FlowLayout());
	    pane.add(pannello, FlowLayout.LEFT);
	    pane.setBackground(Color.lightGray);
	
	    frame.getContentPane().add(pane, BorderLayout.WEST);
	    frame.getContentPane().add(imagepane, BorderLayout.CENTER);
	    frame.setResizable(true);
	    frame.pack();
	    
		frame.setVisible(true);
		
		
  } 


	public static void main(final String[] args) {
	    new Menu(); //da togliere mi serve solo per provare se funziona
	}
}

