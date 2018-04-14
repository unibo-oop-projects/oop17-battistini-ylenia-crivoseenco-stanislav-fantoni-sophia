
package bzzbomber.model.entities;

import java.awt.Point;

import bzzbomber.controller.collision.CollisionImpl;
import bzzbomber.model.Model;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.Tile;
import bzzbomber.view.gamefield.TileImpl;

/**
 *
 */
public class Explosion extends EntityImpl {

    private static final int DEFAULT_TIMER = 1;

    private int timeRange;
    private boolean timefinish;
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
        this.timeRange = Explosion.DEFAULT_TIMER;
        this.timefinish = false;
        this.model = model;

    }

    // questo metodo fovra essere chiamato dal timer ogni 2 secondi
    public void decrement() {
        for (Block b : this.model.getAllBlock()) {
            if (b.getCollisionBox().intersects(super.getCollisionBox())) {
                b.isDestroyed();
                this.model.getCurrentLevel().getEntityManager().removeEntity(b);
            }
        }
        this.timeRange--;
        if (this.timeRange == 0) {
            this.setTimefinish(true);
        }
    }

    public boolean isTimefinish() {
        return this.timefinish;
    }

    public void setTimefinish(boolean timefinish) {
        this.timefinish = timefinish;
    }

}
