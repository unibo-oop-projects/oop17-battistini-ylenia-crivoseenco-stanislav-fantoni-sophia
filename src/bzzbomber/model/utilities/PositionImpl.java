
package bzzbomber.model.utilities;

/**
 *
 */
public class PositionImpl implements Position {

    private int x;
    private int y;

    /**
     * @param x coordinate
     * @param y coordinate
     */
    public PositionImpl(final int x, final int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void setX(final int x) {
        this.x = x;
    }

    @Override
    public void setY(final int y) {
        this.y = y;
    }

    @Override
    public int getX() {
        return this.x;
    }

    @Override
    public int getY() {
        return this.y;
    }

}
