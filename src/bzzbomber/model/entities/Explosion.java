
package bzzbomber.model.entities;

import java.awt.Point;

import bzzbomber.model.Model;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;

/**
 *
 */
public class Explosion extends EntityImpl {

    private static final int DEFAULT_TIMER = 2;

    private int timer;
    // private boolean dissolved;
    private Model model;

    /**
     * Constructor of Explosion.
     * 
     * @param pos
     *            The position
     * @param model
     *            The model.
     */
    public Explosion(final Point pos, final Model model) { // SECONDO ME ALL'ESPLOSIONE NON SERVE IL MODEL
        super(pos, new TileImpl(TileImg.BOMB), model);

        this.timer = Explosion.DEFAULT_TIMER;
        // this.dissolved = false;

    }

    public void removeExplosion() {
        this.model.getCurrentLevel().getEntityManager().removeEntity(this);
    }

    // questo metodo fovra essere chiamato dal timer ogni 2 secondi
    public void decrement() {
        this.timer--;
        if (this.timer == 0) {
            this.model.getCurrentLevel().getEntityManager().removeEntity(this);
        }
    }


}
