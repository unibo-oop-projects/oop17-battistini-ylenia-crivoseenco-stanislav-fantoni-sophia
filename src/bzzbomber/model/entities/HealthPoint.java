package bzzbomber.model.entities;

import java.awt.Point;
import java.util.Random;

import bzzbomber.model.Model;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;

/**
 * Class to model a HealthPoint.
 * 
 * 
 */
public final class HealthPoint extends EntityImpl {

    private TileImpl tile;

    /**
     * Constructor of HealthPoint.
     * 
     * @param pos
     *            The position.
     * @param model
     *            The model.
     */
    public HealthPoint(final Point pos) {
        super(pos);
        this.tile = new TileImpl(TileImg.HEALTH);
    }

    @Override
    public TileImpl getTile() {
        return this.tile;
    }

}
