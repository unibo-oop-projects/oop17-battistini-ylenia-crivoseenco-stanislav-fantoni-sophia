/**
 * 
 */
package bzzbomber.view.hud;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

/**
 * @author Sophia Fantoni
 *
 */

import java.util.ArrayList; //da usare come vettore di vite
import bzzbomber.view.ImageOn;


public class Hud {

	private BufferedImage heart;
	
	private Color textColor;

	
	
	public Hud() {
		heart = ImageOn.HEART[0][0];
		textColor = new Color(250, 10, 10);
	}
	
}
