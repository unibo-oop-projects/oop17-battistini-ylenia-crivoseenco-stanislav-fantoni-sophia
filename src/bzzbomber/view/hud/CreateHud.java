/**
 * 
 */
package bzzbomber.view.hud;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import bzzbomber.model.utilities.GUI;


/**
 * @author Sophia Fantoni
 *
 */
public class CreateHud extends JPanel {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7210042592716551311L;
	private static final int NUM_SEC_INIT = 100; 
	
	private final JFrame f = new JFrame("Prova"); /*dopo non servirà*/
    private final Dimension sizeScreen = Toolkit.getDefaultToolkit().getScreenSize();

    private final ImageIcon heart1 = new ImageIcon("res/hud/heart.png");
    private final JPanel p = new JPanel();	/*dopo non servirà*/
	
    private final ImageIcon pauseIcon = new ImageIcon("res/hud/pausa.png");
    private final JButton pause = new JButton();
    private final List<JLabel> heartSquare =  new ArrayList<>();
    private final JLabel timeSquare = new JLabel();
    
    private final GUI clock = new GUI(timeSquare, CreateHud.NUM_SEC_INIT);
    
    private final JButton play = new JButton("Play");
    
	public CreateHud() {
	
		f.setSize(500, 500);
		/*aspetto estetico*/
		this.setOpaque(true);
		this.setBackground(new Color(0, 250, 0)); //50 200 50

		this.setSize((int) (this.sizeScreen.getWidth()*0.1), (int) (this.sizeScreen.getHeight()*0.2));
		
		pause.setIcon(pauseIcon);
		pause.addActionListener(e -> {
			clock.stop();
			play.setEnabled(true);
			pause.setEnabled(false);
			JOptionPane.showMessageDialog(f, "Your game is in pause, click the button to return play");
		});
		
		play.setEnabled(false);
		play.addActionListener(e -> {
			clock.returnPlay(timeSquare);
			pause.setEnabled(true);
			play.setEnabled(false);
		});
		
		
		for(int i= 0; i < 3 ; i++) {
			heartSquare.add(new JLabel());
			heartSquare.get(i).setIcon(heart1);
		}
		
		for (final JLabel l : heartSquare) {
			this.add(l, BorderLayout.WEST);
		}
		f.add(this, BorderLayout.NORTH);
		f.add(p, BorderLayout.SOUTH);/*non serve*/
		this.add(new JLabel(" "));
		this.add(timeSquare);
		this.add(pause, BorderLayout.EAST);
		this.add(play);
		f.setVisible(true);
			
	}
	
	
	
	
	public static void main(final String[] args) {
		new CreateHud();
	}
	
	
	
	
}
