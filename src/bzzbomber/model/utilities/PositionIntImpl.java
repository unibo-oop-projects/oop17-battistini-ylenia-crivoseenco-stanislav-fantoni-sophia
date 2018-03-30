
package bzzbomber.model.utilities;

/**
 *
 */
public class PositionIntImpl implements Position<Number> {

    private Integer x;
    private Integer y;

    /**
     * @param x
     *            coordinate
     * @param y
     *            coordinate
     */
    public PositionIntImpl(final Integer x, final Integer y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void setX(final Number x) {
        this.x = (Integer) x;
    }

    @Override
    public void setY(final Number y) {
        this.y = (Integer) y;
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
