
package bzzbomber.model.utilities;

/**
 *
 * @param <T>
 */
public interface Position<T extends Number> {
    /**
     * @param x
     *            coordinate
     */
    void setX(T x);

    /**
     * @param y
     *            coordinate
     */
    void setY(T y);

    /**
     * @return x coordinate
     */
    T getX();

    /**
     * @return y coordinate
     */
    T getY();
}
