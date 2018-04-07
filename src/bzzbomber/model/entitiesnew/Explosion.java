
package bzzbomber.model.entitiesnew;

import java.awt.Point;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;

/**
 *
 */
public class Explosion extends EntityImpl {

    private static final int DEFAULT_TIMER = 2;

    private int timer;
    private boolean dissolved;

    /**
     * Constructor of Explosion.
     * 
     * @param pos
     *            The position
     */
    public Explosion(final Point pos) {
        super(pos, new TileImpl(TileImg.BOMB));

        this.timer = Explosion.DEFAULT_TIMER;
        this.dissolved = false;

    }

    /**
     * @return timer
     */
    public int getTimer() {
        return timer;
    }

    /**
     * @param timer
     *            timer
     */
    public void setTimer(final int timer) {
        this.timer = timer;
    }

    /**
     * @return dissolved
     */
    public boolean isDissolved() {
        return dissolved;
    }

    /**
     * @param dissolved
     *            dissolved
     */
    public void setDissolved(final boolean dissolved) {
        this.dissolved = dissolved;
    }

}
