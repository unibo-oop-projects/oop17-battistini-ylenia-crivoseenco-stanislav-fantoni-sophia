
package bzzbomber.model.entities;

import java.awt.Color;
import java.awt.Graphics;

import bzzbomber.game.Game;
import bzzbomber.model.utilities.Position;
import bzzbomber.view.Tile;
import bzzbomber.view.TileImg;
import bzzbomber.view.TileImpl;
import bzzbomber.view.TileType;

/**
 *
 */
public class BomberMan extends LivingCreature {

    private Tile tile;
    private int keyInput;

    /**
     * @param p position
     */
    public BomberMan(final Position p) {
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

        if (this.game.getKeyManager().up) {
            this.yMove = -this.speed;
        }
        if (this.game.getKeyManager().down) {
            this.yMove = this.speed;
        }
        if (this.game.getKeyManager().left) {
            this.xMove = -this.speed;
        }
        if (this.game.getKeyManager().right) {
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
