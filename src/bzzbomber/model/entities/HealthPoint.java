package bzzbomber.model.entities;

import java.awt.Point;
import bzzbomber.model.Model;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;

/**
 * Class to model a HealthPoint.
 *
 */
public final class HealthPoint extends EntityImpl {

<<<<<<< HEAD
    private static final int TIME_MIN = 20;
    private static final int TIME_MAX = 70;

=======
>>>>>>> master
    private TileImpl tile;
    private final Model model;
    private final int timeToHide;
    private boolean taken;
    private boolean appeared;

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
        this.taken = false;
        this.appeared = false;
<<<<<<< HEAD
        this.timeToHide = new Random().nextInt(TIME_MAX) + TIME_MIN;
=======
        this.timeToHide = 99;// new Random().nextInt(TIME_MAX) + TIME_MIN;
>>>>>>> master
        this.tile = new TileImpl(TileImg.GROUND);
    }

    /**
     * Method to set visible the health point.
     */
    public void appear() {
        if (this.model.getTimer().getValue() == this.timeToHide) {
            this.tile = new TileImpl(TileImg.HEALTH);
            this.appeared = true;
        }
    }

    @Override
    public TileImpl getTile() {
        return this.tile;
    }

    /**
     * Getter for know if the heart is appeared.
     * 
     * @return true if was appeared, false otherwise.
     */
    public boolean isAppear() {
        return this.appeared;
    }

    /**
     * Getter for know if heart was taken.
     * 
     * @return true if was taken, false otherwise.
     */
    public boolean isTaken() {
        return this.taken;
    }

    /**
     * Setter for is taken.
     * 
     * @param taken
     *            A boolean state.
     */
    public void setTaken(final boolean taken) {
        this.taken = taken;
    }

}
