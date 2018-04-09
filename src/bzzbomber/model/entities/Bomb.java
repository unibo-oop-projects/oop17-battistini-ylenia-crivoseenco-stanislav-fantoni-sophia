
package bzzbomber.model.entities;

import java.awt.Point;

import bzzbomber.model.Model;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;

/**
 * Model Bomb's entity.
 */
public class Bomb extends EntityImpl {

    private static final int INITIAL_DAMAGE = 1;
    private static final int INITIAL_TIMER = 3;

    private Model model;
    private int damage;
    private int explosionrange;
    private boolean exploded;

    /**
     * Constructor of @Bomb .
     * 
     * @param pos
     *            The position of bomb.
     */
    public Bomb(final Point pos, final Model model) {
        super(pos, new TileImpl(TileImg.BOMB), model);
        this.exploded = false;
        this.damage = INITIAL_DAMAGE;
        this.explosionrange = INITIAL_TIMER;
    }

    /**
     * Getter of damage.
     * 
     * @return damage
     */
    public int getDamage() {
        return this.damage;
    }

    /**
     * Setter of damage.
     * 
     * @param damage
     *            the damage
     */
    public void setDamage(final int damage) {
        this.damage = damage;
    }

    public void decrement() {
    	this.explosionrange--;
    	if (this.explosionrange==0) {
    		this.model.getCurrentLevel().getEntityManager().removeEntity(this);
    		// Explosion explosion = new Explosion(this.getPosition()); SECONDO ME ALL'ESPLOSIONE NON SERVE IL MODEL 
    	}
    	
    }
   
    /**
     * Getter of timer.
     * 
     * @return timer
     */
   /* public int getTimer() {
        return this.timer;
    }

    /**
     * Setter of timer.
     * 
     * @param timer
     *            timer
     */
    /*
    public void setTimer(final int timer) {
        this.timer = timer;
    }
*/
    /**
     * Getter of exploded.
     * 
     * @return true if is exploded, false otherwise
     */
    public boolean isExploded() {
        return this.exploded;
    }

    /**
     * Setter of explosion.
     * 
     * @param exploded
     *            true if is exploded, false otherwise
     */
    public void setExploded(final boolean exploded) {
        this.exploded = exploded;
    }

}
