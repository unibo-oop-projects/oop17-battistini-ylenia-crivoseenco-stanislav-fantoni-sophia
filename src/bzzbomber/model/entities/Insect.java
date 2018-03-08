
package bzzbomber.model.entities;

import bzzbomber.model.Model;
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
     * @param m game world
     * @param p position
     */
    public Insect(final Model m, final Position<Number> p) {
        super(
                m, 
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
