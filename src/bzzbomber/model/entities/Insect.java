
package bzzbomber.model.entities;

import java.awt.Color;
import java.awt.Graphics;

import bzzbomber.model.GameWorld;
import bzzbomber.model.utilities.Position;
import bzzbomber.view.TileImg;
import bzzbomber.view.TileImpl;

/**
 *
 */
public class Insect extends LivingCreature {

    public static final int DEFAULT_HP = 10;
    public static final float DEFAULT_SPEED = 1.0f;
    public static final int DEFAULT_DAMAGE = 2;

    private int damage;

    /**
     * @param gw game world
     * @param p position
     */
    public Insect(final GameWorld gw, final Position<Number> p) {
        super(
                gw, 
                p, 
                LivingCreature.DEFAULT_CREATURE_WIDTH, 
                LivingCreature.DEFAULT_CREATURE_HEIGHT, 
                new TileImpl(TileImg.INSECT),
                Insect.DEFAULT_HP,
                Insect.DEFAULT_SPEED
        );

        this.damage = Insect.DEFAULT_DAMAGE;

        hitBox.x = 8;
        hitBox.y = 16;
        hitBox.width = 16;
        hitBox.height = 16;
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
     * @param damage 
     */
    public void setDamage(final int damage) {
        this.damage = damage;
    }

}
