package bzzbomber.view;
import java.awt.*;
import javax.swing.*;

public final class Menu extends BackgroundFrame {

	/**
	 * this class implements a welcome menu
	 * this class extends a generic windows to create a frame
	 * 
	 * @author battistini ylenia
	 */
	
	private static final long serialVersionUID = 10002122;

	public Menu() {
		
		final int HEIGHT = 2000;
		final int WIDTH = 1000;
		final int TOP=5;
		final int LEFT=30;
		final int BOTTOM=5;
		final int RIGHT=200;
		
		//JFrame frame= new JFrame();
		
		//frame= generic(WIDTH, HEIGHT, "C:/Users/utente/Documents/oop17-bomberman/res/Images/bomba.png", "BzzBomber");
		final JFrame frame= new JFrame("BzzBomber");
		frame.setLayout(new FlowLayout(FlowLayout.CENTER));
		frame.setSize(WIDTH, HEIGHT);
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		final ImageIcon icona= new ImageIcon("C:/Users/utente/Documents/oop17-bomberman/res/Images/bomba.png");
		frame.setIconImage(icona.getImage());
		frame.setLayout(new BorderLayout());
	    final JButton start = new JButton("Start game");
	    final JButton besttenranking = new JButton("Best Scores");
	    final JButton preferences = new JButton("Preferences"); 
	    final JButton selectavatar = new JButton("Select your Avatar");
	    final JButton information = new JButton("Information");
	    final JButton exit = new JButton("Exit");
	    
	    final JPanel pannello= new JPanel(new GridBagLayout());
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
	    constant.gridy++;
	    pannello.add(exit, constant);
	    
	    final JPanel pane=new JPanel(new FlowLayout());
	    pane.add(pannello);
	   
	    final BackgroundFrame background= new BackgroundFrame("file:///C:/Users/utente/Documents/oop17-bomberman/res/Images/Bombermanbackground.png");
	    frame.getContentPane().add(background);
	    frame.getContentPane().add(pane, BorderLayout.CENTER);
	    frame.pack();
		frame.setVisible(true);
		
		
  } 


	public static void main(final String[] args) {
	    new Menu(); //da togliere mi serve solo per provare se funziona
	}
}

