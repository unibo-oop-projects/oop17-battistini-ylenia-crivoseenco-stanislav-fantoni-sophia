/**
 * 
 */
package bzzbomber.view;

import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;


/**
 * @author Sophia Fantoni
 *
 */
public class ImageOn {
	
	public static BufferedImage[][] HEART = load("/HUD/cuoreOK.jpg", 15, 15);
			
	public static BufferedImage[][] load(String s, int w, int h) {
		BufferedImage[][] image;
		try {
			BufferedImage spritesheet = ImageIO.read(ImageOn.class.getResourceAsStream(s));
			int width = spritesheet.getWidth() / w;
			int height = spritesheet.getHeight() / h;
			image = new BufferedImage[height][width];
			for(int i = 0; i < height; i++) {
				for(int j = 0; j < width; j++) {
					image[i][j] = spritesheet.getSubimage(j * w, i * h, w, h);
				}
			}
			return image;
		}
		catch(Exception e) {
			e.printStackTrace();
			System.out.println("Error loading graphics.");
			System.exit(0);
		}
		return null;
	}
}
