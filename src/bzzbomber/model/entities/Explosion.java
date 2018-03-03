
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
public class Explosion extends Entity {

    private static final int DEFAULT_TIMER = 2;

    private int timer;
    private boolean dissolved;

    /**
     * @param gw game world
     * @param p position
     */
    public Explosion(final GameWorld gw, final Position<Number> p) {
        super(gw, p, Tile.WIDTH, Tile.HEIGHT, new TileImpl(TileImg.BOMB));

        this.timer = Explosion.DEFAULT_TIMER;
        this.dissolved = false;

        hitBox.x = 0;
        hitBox.y = 0;
        hitBox.width = Tile.WIDTH;
        hitBox.height = Tile.HEIGHT;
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
     * @return timer
     */
    public int getTimer() {
        return timer;
    }

    /**
     * @param timer timer
     */
    public void setTimer(final int timer) {
        this.timer = timer;
    }

    /**
     * @return dissolved
     */
    public boolean isDissolved() {
        return dissolved;
    }

    /**
     * @param dissolved dissolved
     */
    public void setDissolved(final boolean dissolved) {
        this.dissolved = dissolved;
    }

}
