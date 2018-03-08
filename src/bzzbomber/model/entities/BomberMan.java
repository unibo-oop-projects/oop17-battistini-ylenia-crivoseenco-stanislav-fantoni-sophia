
package bzzbomber.model.entities;

import java.awt.Color;
import java.awt.Graphics;

import bzzbomber.model.utilities.Input;
import bzzbomber.model.utilities.Position;
import bzzbomber.view.Tile;
import bzzbomber.view.TileImg;
import bzzbomber.view.TileImpl;

/**
 *
 */
public class BomberMan extends LivingCreature {

    private Tile tile;

    /**
     * @param p position
     */
    public BomberMan(final Position<Number> p) {
        super(p, LivingCreature.DEFAULT_CREATURE_WIDTH, LivingCreature.DEFAULT_CREATURE_HEIGHT);
        this.tile = new TileImpl(
                TileImg.BOMBER.getVal().getSecond().getFirst(),
                TileImg.BOMBER.getVal().getSecond().getSecond()
            );
        hitBox.x = 8;
        hitBox.y = 16;
        hitBox.width = 16;
        hitBox.height = 16;
    }

    @Override
    public void update() {
        this.getInput();
        super.move();
    }

    private void getInput() {
        this.xMove = 0;
        this.yMove = 0;

        if (this.game.getInput().contains(Input.UP)) {
            this.yMove = -this.speed;
        }
        if (this.game.getInput().contains(Input.DOWN)) {
            this.yMove = this.speed;
        }
        if (this.game.getInput().contains(Input.LEFT)) {
            this.xMove = -this.speed;
        }
        if (this.game.getInput().contains(Input.RIGHT)) {
            this.xMove = this.speed;
        }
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
     * @return image
     */
    public Tile getTile() {
        return tile;
    }
}
