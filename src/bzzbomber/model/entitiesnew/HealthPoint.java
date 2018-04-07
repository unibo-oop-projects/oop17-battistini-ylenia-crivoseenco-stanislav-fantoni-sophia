
package bzzbomber.model.entitiesnew;

import java.awt.Point;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;

/**
 *
 */
public class HealthPoint extends EntityImpl {

    private int points;

    /**
     * Constructor of HealthPoint.
     * 
     * @param pos
     *            The position
     */
    public HealthPoint(final Point pos) {
        super(pos, new TileImpl(TileImg.HEALTH));

        this.points = 1;
    }

    public void makeImpact(final Entity e) {

    }

    /**
     * @return points
     */
    public int getPoints() {
        return points;
    }

    /**
     * @param points
     */
    public void setPoints(final int points) {
        this.points = points;
    }

}
