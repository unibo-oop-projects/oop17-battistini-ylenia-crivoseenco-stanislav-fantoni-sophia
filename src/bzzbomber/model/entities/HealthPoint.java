package bzzbomber.model.entities;

import java.awt.Point;
import java.util.Random;

import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;

/**
 * 
 * @author enricognagnarella
 *
 */
public final class HealthPoint extends EntityImpl {

    private static final int TIME_MIN = 20;
    private static final int TIME_MAX = 40;

    private TileImpl tile;

    /**
     * Constructor of HealthPoint.
     * 
     * @param pos
     *            The position.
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
