
package bzzbomber.model.entities;

import java.awt.Color;
import java.awt.Graphics;

import bzzbomber.model.GameWorld;
import bzzbomber.model.utilities.Position;
import bzzbomber.view.Tile;
import bzzbomber.view.TileImg;
import bzzbomber.view.TileImpl;

/**
 *
 */
public class Box extends NonLivingEntity {

    private boolean destroyed;

    /**
     * @param gw game world
     * @param p position
     */
    public Box(final GameWorld gw, final Position<Number> p) {
        super(gw, p, Tile.WIDTH, Tile.HEIGHT, new TileImpl(TileImg.STONE));
        this.destroyed = false;
    }

    @Override
    public void update() {
    }

    @Override
    public void draw(final Graphics g) {
        g.drawImage(
                this.tile.getImage(),
                (int) this.getPosition().getX().floatValue(),
                (int) this.getPosition().getY().floatValue(),
                this.width,
                this.height,
                null
        );

        // Temporary for collision purposes
        g.setColor(Color.RED);
        g.fillRect(
                (int) this.getPosition().getX().floatValue() + hitBox.x,
                (int) this.getPosition().getY().floatValue() + hitBox.y,
                hitBox.width,
                hitBox.height
        );
    }

    /**
     * @return is destroyed
     */
    public boolean isDestroyed() {
        return destroyed;
    }

    /**
     * @param destroyed destroyed
     */
    public void setDestroyed(final boolean destroyed) {
        this.destroyed = destroyed;
    }

}
