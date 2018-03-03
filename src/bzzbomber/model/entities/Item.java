
package bzzbomber.model.entities;

import bzzbomber.model.GameWorld;
import bzzbomber.model.utilities.Position;
import bzzbomber.view.Tile;

/**
 *
 */
public abstract class Item extends Entity {

    protected boolean pickedUp;

    /**
     * @param gw game world
     * @param p position
     * @param w width
     * @param h height
     * @param t tile
     * @param pi pickup
     */
    public Item(final GameWorld gw, final Position<Number> p, final int w, final int h, final Tile t, final boolean pi) {
        super(gw, p, w, h, t);
        this.pickedUp = pi;
    }

    /**
     * @param e entity to impact
     */
    public abstract void makeImpact(Entity e);

    /**
     * @return picked up
     */
    public boolean isPickedUp() {
        return pickedUp;
    }

    /**
     * @param pickedUp 
     */
    public void setPickedUp(final boolean pickedUp) {
        this.pickedUp = pickedUp;
    }

}
