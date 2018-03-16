
package bzzbomber.view.hud;


/**
 * @author Sophia Fantoni
 *
 */


public class Hud {

	private static final int NUM_HEART_INIT = 3;
	private int numHeart=NUM_HEART_INIT;
	
	
	
	public Hud() {
		this.numHeart = Hud.NUM_HEART_INIT;
	}

	public int getHeart() {
		return numHeart;
	}

	public void addHeart() {
		this.numHeart ++;
	}
	
	public void subHeart() {
		this.numHeart --;
	}
	
	public boolean mustDie() {
		return this.numHeart==0;
	}
	
}
