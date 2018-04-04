package bzzbomber.model.entitiesnew;

import java.awt.Dimension;
import java.awt.Point;

import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;

public class Block extends EntityImpl {

    private boolean destroyed;

    public Block(final Point pos, final Dimension dim) {
        super(pos, dim, new TileImpl(TileImg.WALL));
        this.destroyed = false;
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public void setDestroyed(final boolean destroyed) {
        this.destroyed = destroyed;
    }

}
