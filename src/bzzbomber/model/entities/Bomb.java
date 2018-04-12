
package bzzbomber.model.entities;

import java.awt.Point;

import bzzbomber.model.Model;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;

/**
 * Model Bomb's entity.
 */
public class Bomb extends EntityImpl {

    private static final int INITIAL_TIMER = 3;

    private int bombRange;
    private boolean exploded;

    /**
     * Constructor of @Bomb .
     * 
     * @param pos
     *            The position of bomb.
     * @param model
     *            The model.
     */
    public Bomb(final Point pos, final Model model) {
        super(pos, new TileImpl(TileImg.BOMB), model);
        this.exploded = false;
        this.bombRange = INITIAL_TIMER;
    }

    /**
     * Method to decrement range of the explosion.
     */
    public void decrement() {
        if (this.bombRange >= 0) {
            this.bombRange--;
            if (this.bombRange == 0) {
                this.exploded = true;
            }
        }

    }

    /**
     * Getter of exploded.
     * 
     * @return true if is exploded, false otherwise
     */
    public boolean isExploded() {
        return this.exploded;
    }

}
