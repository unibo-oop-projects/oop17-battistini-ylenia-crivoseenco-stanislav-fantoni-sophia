
package bzzbomber.model.entities;

import java.awt.Point;

import bzzbomber.model.Model;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.Tile;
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
     */
    public Explosion(final Point pos, final Model model) { // SECONDO ME ALL'ESPLOSIONE NON SERVE IL MODEL
        super(pos, new TileImpl(TileImg.EXPLOSION), model);
        super.getCollisionBox().setSize(Tile.WIDTH * 3, Tile.HEIGHT * 3);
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
            removeExplosion();
        }
    }

    /// **
    // * @return timer
    // */
    // public int getTimer() {
    // return timer;
    // }
    //
    /// **
    // * @param timer
    // * timer
    // */
    // public void setTimer(final int timer) {
    // this.timer = timer;
    // }

    // /**
    // * @return dissolved
    // */
    // public boolean isDissolved() {
    // return dissolved;
    // }
    //
    //
    // /**
    // * @param dissolved
    // * dissolved
    // */
    // public void setDissolved(final boolean dissolved) {
    // this.dissolved = dissolved;
    // }

}
