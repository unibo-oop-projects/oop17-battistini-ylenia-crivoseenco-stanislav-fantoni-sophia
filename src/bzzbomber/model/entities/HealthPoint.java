
package bzzbomber.model.entities;

import java.awt.geom.Point2D;

import bzzbomber.model.Model;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;

/**
 *
 */
public class HealthPoint extends Item {

    private int points;

    /**
     * @param m
     *            game world
     * @param p
     *            position
     */
    public HealthPoint(final Model m, final Point2D p) {
        super(m, p, LivingCreature.DEFAULT_CREATURE_WIDTH, LivingCreature.DEFAULT_CREATURE_HEIGHT,
                new TileImpl(TileImg.HEALTH), false);

        this.points = 1;
    }

    @Override
    public void makeImpact(final Entity e) {

    }

    @Override
    public void update() {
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
