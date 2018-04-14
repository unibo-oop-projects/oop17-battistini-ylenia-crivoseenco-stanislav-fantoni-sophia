
package bzzbomber.model.entities;

import java.awt.Point;

import bzzbomber.model.Model;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;

/**
 *
 */
public class Door extends EntityImpl {

    /**
     * Constructor of Door.
     * 
     * @param pos
     *            The position.
     * @param model
     *            The model.
     */
    public Door(final Point pos, final Model model) {
        super(pos, new TileImpl(TileImg.DOOR), model);
    }


}
