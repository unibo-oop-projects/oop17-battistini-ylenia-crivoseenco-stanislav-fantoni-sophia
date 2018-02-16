package bzzbomber.view;
import java.awt.*;
import javax.swing.*;
import bzzbomber.view.*;

 
public final class Menu {

	public Menu()  {
		
		
		final int HEIGHT = 200;
		final int WIDTH = 5;
		
		
		final JFrame frame= new JFrame("BzzzBomber");
		ImageIcon icona= new ImageIcon("C:/Users/utente/Documents/oop17-bomberman/bomba.png");
		frame.setIconImage(icona.getImage());
		frame.setLayout(new FlowLayout(FlowLayout.CENTER, WIDTH, HEIGHT));
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	    final JPanel pannello= new JPanel();
	    pannello.setBackground(Color.cyan);
	    
	    
	    final JButton start = new JButton("Start game");
	    final JButton besttenranking = new JButton("Best Scores");
	    final JButton preferences = new JButton("Preferences");
	    final JButton selectavatar = new JButton("Select your Avatar");
	    final JButton information = new JButton("Information");
	    final JButton exit = new JButton("Exit");
		   
	 
	    
	    pannello.add(start);
	    pannello.add(besttenranking); 
	    pannello.add(preferences); 
	    pannello.add(selectavatar);
	    pannello.add(information);
	    pannello.add(exit);
	    
	   
	    frame.getContentPane().add(pannello);
	    frame.pack();
	    frame.setVisible(true);
    
  } 



	public static void main(String[] args) throws Exception {
	    new Menu(); //da togliere mi serve solo per provare se funziona
	}
}

