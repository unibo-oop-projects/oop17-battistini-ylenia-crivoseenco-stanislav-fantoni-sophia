package bzzbomber.model.entitiesNew;

import java.awt.Dimension;
import java.awt.Point;

public class Block extends EntityImpl {

    private boolean destroyed;
    
    public Block(Point pos, Dimension dim) {
        super(pos, dim);
        this.destroyed = false;
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public void setDestroyed(boolean destroyed) {
        this.destroyed = destroyed;
    }

}
