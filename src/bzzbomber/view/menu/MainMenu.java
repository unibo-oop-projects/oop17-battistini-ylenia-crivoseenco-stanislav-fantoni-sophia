package bzzbomber.view.menu;

import bzzbomber.controller.Controller;
import bzzbomber.view.utilities.MenuFactory;
import bzzbomber.view.utilities.MenuObserver;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.xml.stream.events.StartDocument;


public final class MainMenu extends JFrame {

  /**
     * this class implements a welcome menu this class extends MenuFactory.
     * 
     * @author Ylenia Battistini
     */

  private static final long serialVersionUID = 127333912;
  private static final int WIDHTIMAGEBOTTON = 90;
  private static final int HEIGHTIMAGEBOTTON = 70;
  private static final int TOP = 5;
  private static final int POSITION = 290;
  private static final int DISTANCE = 25;
  private static final int RIGHT = 250;
  private static final int LEFT = 30;
  private static final int BOTTOM = 5;
  private static final int RIGHTPANE = 230;
  
  private MenuObserver observer;
   
  private final Color color = Color.lightGray;
  private JFrame frame = new JFrame();

  /**
   * This class create a MainMenu.
   * This class used MenuFactory's method.
   */
  
  public MainMenu() {

  super();
    final MenuFactory menufactory = new MenuFactory();
    /**
    * Using a MenuFactory method create a new basic frame.
    */
    this.frame = menufactory.createBasicFrame();
    this.setLayout(new BorderLayout());

    /**
    * Create a button with MenuFactory method and set our property.
    */
    final JButton start = menufactory.createButton("START GAME", "res/Images/Start.png",
        WIDHTIMAGEBOTTON, HEIGHTIMAGEBOTTON);
    start.addActionListener(new ActionListener () {

		@Override
		public void actionPerformed(ActionEvent arg0) {
			observer.start();
			
		}
    	
    });
    
    final JButton besttenranking = menufactory.createButton("BEST SCORES", "res/Images/Stella.png",
        WIDHTIMAGEBOTTON, HEIGHTIMAGEBOTTON);
    
    start.addActionListener(new ActionListener () {

		@Override
		public void actionPerformed(ActionEvent arg0) {
			observer.bestScores();
			
		}
    	
    });
    final JButton preferences = menufactory.createButton("PREFERENCES",
        "res/Images/Preferences.png",WIDHTIMAGEBOTTON, HEIGHTIMAGEBOTTON);
    
    start.addActionListener(new ActionListener () {

		@Override
		public void actionPerformed(ActionEvent arg0) {
			observer.preferences();
			
		}
    	
    });
    final JButton selectavatar = menufactory.createButton("SELECT AVATAR", "res/Images/Avatar.png",
        WIDHTIMAGEBOTTON, HEIGHTIMAGEBOTTON);  
    
    start.addActionListener(new ActionListener () {

		@Override
		public void actionPerformed(ActionEvent arg0) {
			observer.selectAvatar();
			
		}
    	
    });
    final JButton information = menufactory.createButton("INFORMATIONS","res/Images/Info.png",
        WIDHTIMAGEBOTTON, HEIGHTIMAGEBOTTON);
    
    start.addActionListener(new ActionListener () {

		@Override
		public void actionPerformed(ActionEvent arg0) {
			observer.informations();
			
		}
    	
    });

    /**
    * Create a new JPanel and set panel's background. 
    * Add to Panel all create
    * button.
    */
    final JPanel pannello = new JPanel(new GridBagLayout());
    pannello.setBackground(Color.lightGray);
    final GridBagConstraints constant = new GridBagConstraints();
    constant.gridy = 0;
    constant.insets = new Insets(TOP, LEFT, BOTTOM, RIGHTPANE);
    constant.fill = GridBagConstraints.HORIZONTAL;
    pannello.add(start, constant);
    constant.gridy++;
    pannello.add(besttenranking, constant);
    constant.gridy++;
    pannello.add(preferences, constant);
    constant.gridy++;
    pannello.add(selectavatar, constant);
    constant.gridy++;
    pannello.add(information, constant);

    /**
    * Create a new Jpanel and add it the Panel create before.
    */
    final JPanel pane = new JPanel(new FlowLayout());
    pane.add(pannello, FlowLayout.LEFT);
    pane.setBackground(Color.lightGray);

    /**
    * Create another panel for the title.
    */
    
    JPanel panel = new JPanel(new GridBagLayout());
    panel = menufactory.createTitleButton("res/Images/BzzBomberman.png",
        TOP, POSITION, DISTANCE, RIGHT, color);

    final ImgPanel imagepane = new ImgPanel("res/Images/Bomberman.png");
    imagepane.setBackground(Color.lightGray);
        
    /**
    * Add to frame all components created. Also set frame's property.
    */
    
    this.frame.getContentPane().add(panel, BorderLayout.NORTH);
    this.frame.getContentPane().add(pane, BorderLayout.WEST);
    this.frame.getContentPane().add(imagepane, BorderLayout.CENTER);
    this.frame.pack();

    this.frame.setVisible(true);

  }

}
