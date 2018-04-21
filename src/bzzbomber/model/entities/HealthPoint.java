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

    private static final int TIME_MIN = 1;
    private static final int TIME_MAX = 70;

    private TileImpl tile;
    private int timeToHide;

    /**
     * 
     * @param pos
     */
    public HealthPoint(final Point pos) {
        super(pos);
        this.tile = new TileImpl(TileImg.HEALTH);
        this.timeToHide = new Random().nextInt(TIME_MAX) + TIME_MIN;
    }

    @Override
    public TileImpl getTile() {
        return this.tile;
    }

}
