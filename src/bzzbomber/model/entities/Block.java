package bzzbomber.model.entities;

import java.awt.Point;

import bzzbomber.model.Model;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;

/**
 * Class for model a block .
 *
 */
public class Block extends EntityImpl {

    private boolean destroyed;
    private final Model model;

    /**
     * Constructor of Block.
     * 
     * @param pos
     *            The position
     */
    public Block(final Point pos, final Model model) {
        super(pos, new TileImpl(TileImg.BOX), model);
        this.model=model;
        this.destroyed = false;
    }

    
    public void destroyed() {
    	this.model.getCurrentLevel().getEntityManager().removeEntity(this);
    	setDestroyed(true);
    }
    
    
    /**
     * Getter for destroyed.
     * 
     * @return true if it's destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return destroyed;
    }

    /**
     * Setter for destroyed.
     * 
     * @param destroyed
     *            A boolean state
     */
    public void setDestroyed(final boolean destroyed) {
        this.destroyed = destroyed;
    }

}
