
package bzzbomber.model;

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

    private Game game;

    /**
     * @param game current game
     * @param p position
     */
    public BomberMan(final Game game, final Position p) {
        super(p, LivingCreature.DEFAULT_CREATURE_WIDTH, LivingCreature.DEFAULT_CREATURE_HEIGHT);
        this.tile = new TileImpl(
                TileImg.DOOR.getVal().getSecond().getFirst(),
                TileImg.DOOR.getVal().getSecond().getSecond()
            );
        this.game = game;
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
    }

    /**
     * @return image
     */
    public Tile getTile() {
        return tile;
    }
}
