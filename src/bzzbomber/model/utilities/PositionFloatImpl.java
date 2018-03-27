
package bzzbomber.model.utilities;

/**
 *
 */
public class PositionFloatImpl implements Position<Number> {

    private Float x;
    private Float y;

    /**
     * @param x
     *            coordinate
     * @param y
     *            coordinate
     */
    public PositionFloatImpl(final Float x, final Float y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void setX(final Number x) {
        this.x = (Float) x;
    }

    @Override
    public void setY(final Number y) {
        this.y = (Float) y;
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
