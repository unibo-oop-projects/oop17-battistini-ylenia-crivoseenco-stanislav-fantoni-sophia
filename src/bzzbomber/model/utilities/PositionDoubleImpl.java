
package bzzbomber.model.utilities;

/**
 *
 */
public class PositionDoubleImpl implements Position<Number> {

    private Double x;
    private Double y;

    /**
     * @param x
     *            coordinate
     * @param y
     *            coordinate
     */
    public PositionDoubleImpl(final Double x, final Double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void setX(final Number x) {
        this.x = (Double) x;
    }

    @Override
    public void setY(final Number y) {
        this.y = (Double) y;
    }

    @Override
    public Number getX() {
        return this.x;
    }

    @Override
    public Number getY() {
        return this.y;
    }

}
