
package bzzbomber.game;

import java.awt.Toolkit;

import bzzbomber.controller.Controller;
import bzzbomber.model.Model;
import bzzbomber.view.View;

/**
 *
 */
public class Game {

    public static final String GAME_TITLE = "BzzBomber";
    public static final int WINDOW_WIDTH = (int) (Toolkit.getDefaultToolkit().getScreenSize().getWidth() * 0.7);
    public static final int WINDOW_HEIGHT = (int) (Toolkit.getDefaultToolkit().getScreenSize().getHeight() * 0.7);

    private final Controller controller;

    /**
     * 
     */
    public Game() {
        final Model model = new Model();
        final View view = new View(model, Game.GAME_TITLE, Game.WINDOW_WIDTH, Game.WINDOW_HEIGHT);
        this.controller = new Controller(view, model);
    }

    /**
     * 
     */
    public void start() {
        //if (this.controller != null) {
          //  this.controller.start();
        //}
        this.controller.startGame();
    }

}
