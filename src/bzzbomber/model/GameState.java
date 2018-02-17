
package bzzbomber.model;

import java.awt.Color;
import java.awt.Graphics;

import bzzbomber.game.Game;
import bzzbomber.view.Tile;
import bzzbomber.view.TileImpl;

/**
 *
 */
public class GameState extends State {

    /**
     * 
     */
    public GameState() {
        super();
    }

    @Override
    public void init() {
        
    }

    @Override
    public void update() {
        
    }

    @Override
    public void draw(final Graphics g) {
        // Prepare images to draw
        final Map gameMap = Game.getModel().getGameMap();

        g.setColor(Color.BLACK);
        for (int y = 0; y < gameMap.getRows(); y++) {
            for (int x = 0; x < gameMap.getColumns(); x++) {
                Entity en = gameMap.getMap()[y][x];
                Tile tile = en.getTile();
                g.drawImage(tile.getImage(), x * TileImpl.WIDTH, y * TileImpl.HEIGHT, TileImpl.WIDTH, TileImpl.HEIGHT, null);
            }
        }
    }

    @Override
    public void handleInput() {
        
    }

}
