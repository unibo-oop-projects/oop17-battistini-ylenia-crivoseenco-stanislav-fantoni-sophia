
package bzzbomber.model.entities;

import java.awt.Graphics;

import bzzbomber.model.GameWorld;
import bzzbomber.model.utilities.Position;
import bzzbomber.view.TileImg;
import bzzbomber.view.TileImpl;

/**
 *
 */
public class HealthPoint extends Item {

    private int points;

    /**
     * @param gw game world
     * @param p position
     */
    public HealthPoint(final GameWorld gw, final Position<Number> p) {
        super(
                gw, 
                p, 
                LivingCreature.DEFAULT_CREATURE_WIDTH, 
                LivingCreature.DEFAULT_CREATURE_HEIGHT, 
                new TileImpl(TileImg.HEALTH),
                false
        );

        this.points = 1;
    }

    @Override
    public void makeImpact(final Entity e) {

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
    }

    /**
     * @return points
     */
    public int getPoints() {
        return points;
    }

    /**
     * @param points 
     */
    public void setPoints(final int points) {
        this.points = points;
    }

}
