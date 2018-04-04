
package bzzbomber.model.entities;

import java.awt.geom.Point2D;

import bzzbomber.model.Model;
import bzzbomber.view.gamefield.Tile;

/**
 *
 */
public abstract class NonLivingEntity extends Entity {
    /**
     * @param m
     *            game world
     * @param p
     *            position
     * @param w
     *            width
     * @param h
     *            height
     * @param t
     *            tile
     */
    public NonLivingEntity(final Model m, final Point2D p, final int w, final int h, final Tile t) {
        super(m, p, w, h, t);
    }

}