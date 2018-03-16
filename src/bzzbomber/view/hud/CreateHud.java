/**
 * 
 */
package bzzbomber.view.hud;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Point;
import java.awt.Toolkit;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.sun.xml.internal.fastinfoset.algorithm.HexadecimalEncodingAlgorithm;

import bzzbomber.model.Timer;


/**
 * @author Sophia Fantoni
 *
 */
public class CreateHud extends JPanel {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7210042592716551311L;

	JFrame f = new JFrame("Prova"); /*dopo non servirà*/
    private final Dimension sizeScreen = Toolkit.getDefaultToolkit().getScreenSize();

    ImageIcon heart1 = new ImageIcon("res/hud/heart.png");
    ImageIcon heart = new ImageIcon("res/hud/cuore3.png");
    JPanel p = new JPanel();	/*dopo non servirà*/
	
    ImageIcon pauseIcon = new ImageIcon("res/hud/pausa.png");
    Image scaledIcon = pauseIcon.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
    JButton pause = new JButton();
    List<JLabel> heartSquare =  new ArrayList<>();
    JLabel timeSquare = new JLabel();
    Timer time = new Timer(1, 01);
    
	public CreateHud() {
	
		f.setSize(500, 500);

		this.setOpaque(true);
		this.setBackground(new Color(0, 250, 0)); //50 200 50

		this.setSize((int) (this.sizeScreen.getWidth()*0.1), (int) (this.sizeScreen.getHeight()*0.2));
		
		pauseIcon.setImage(scaledIcon);
		pause.setIcon(pauseIcon);
		
		timeSquare.setText(Integer.valueOf(time.getMinutes()) + ": " + Integer.valueOf(time.getSeconds()));
		
		for(int i= 0; i < 3 ; i++) {
			heartSquare.add(new JLabel());
			heartSquare.get(i).setIcon(heart1);
		}
		
		for (JLabel l : heartSquare) {
			this.add(l, BorderLayout.WEST);
		}
		f.add(this, BorderLayout.NORTH);
		f.add(p, BorderLayout.SOUTH);/*non serve*/
		this.add(new JLabel(" "));
		this.add(timeSquare);
		this.add(pause, BorderLayout.EAST);
		
		f.setVisible(true);
			
	}
	
	
	
	
	public static void main(String[] args) {
		new CreateHud();
	}
	
	
	
	
}
