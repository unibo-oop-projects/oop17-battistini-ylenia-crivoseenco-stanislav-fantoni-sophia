package bzzbomber.model.entities;

import java.awt.Point;
import java.util.Random;

import bzzbomber.model.Model;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;

/**
 * 
 * @author Enrico Gnagnarella
 *
 */
public final class HealthPoint extends EntityImpl {

    private static final int TIME_MIN = 20;
    private static final int TIME_MAX = 40;

    private TileImpl tile;
    private final Model model;
    private final int timeToHide;
    private boolean isTaken;
    private boolean isAppear;

    /**
     * Constructor of HealthPoint.
     * 
     * @param pos
     *            The position.
     * @param model
     *            The model.
     */
    public HealthPoint(final Point pos, final Model model) {
        super(pos);
        this.model = model;
        this.isTaken = false;
        this.isAppear = false;
        this.timeToHide = /* new Random().nextInt(TIME_MAX) + TIME_MIN; */ 96;
        this.tile = new TileImpl(TileImg.GROUND);
    }

    /**
     * Method to set visible the health point.
     */
    public void appear() {
        if (this.model.getTimer().getValue() == this.timeToHide) {
            this.tile = new TileImpl(TileImg.HEALTH);
            this.isAppear = true;
        }
    }

    @Override
    public TileImpl getTile() {
        return this.tile;
    }

    public boolean isAppear() {
        return this.isAppear;
    }

    public boolean isTaken() {
        return this.isTaken;
    }

    public void setTaken(boolean isTaken) {
        this.isTaken = isTaken;
    }

}
