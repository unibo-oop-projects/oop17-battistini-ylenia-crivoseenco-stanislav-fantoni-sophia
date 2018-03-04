
package bzzbomber.model.entities;

import bzzbomber.model.Model;
import bzzbomber.model.utilities.Position;
import bzzbomber.view.Tile;
import bzzbomber.view.TileImg;
import bzzbomber.view.TileImpl;

/**
 *
 */
public class Door extends NonLivingEntity {

    private boolean closed;

    /**
     * @param m game world
     * @param p position
     */
    public Door(final Model m, final Position<Number> p) {
        super(m, p, Tile.WIDTH, Tile.HEIGHT, new TileImpl(TileImg.DOOR));
        this.closed = true;

        hitBox.x = 8;
        hitBox.y = 8;
        hitBox.width = 16;
        hitBox.height = 16;
    }

    @Override
    public void update() {

    }

    /**
     * @return is closed
     */
    public boolean isClosed() {
        return closed;
    }

    /**
     * @param closed closed
     */
    public void setClosed(final boolean closed) {
        this.closed = closed;
    }

}
