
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
public class Bomb extends Entity {

    private static final int DEFAULT_DAMAGE = 1;
    private static final int DEFAULT_TIMER = 3;

    private int damage;
    private int timer;
    private boolean exploded;

    /**
     * @param gw game world
     * @param p position
     */
    public Bomb(final GameWorld gw, final Position<Number> p) {
        super(gw, p, Tile.WIDTH, Tile.HEIGHT, new TileImpl(TileImg.BOMB));
        this.damage = Bomb.DEFAULT_DAMAGE;
        this.timer = Bomb.DEFAULT_TIMER;
        this.exploded = false;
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
     * @return damage
     */
    public int getDamage() {
        return damage;
    }

    /**
     * @param damage damage
     */
    public void setDamage(final int damage) {
        this.damage = damage;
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
     * @return exploded
     */
    public boolean isExploded() {
        return exploded;
    }

    /**
     * @param exploded exploded
     */
    public void setExploded(final boolean exploded) {
        this.exploded = exploded;
    }

}
