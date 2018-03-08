
package bzzbomber.game;

import bzzbomber.controller.Controller;
import bzzbomber.model.Model;
import bzzbomber.view.View;

/**
 *
 */
public class Game {

    private static final String GAME_TITLE = "BzzBomberman";
    private static final int WINDOW_WIDTH = 1024;
    private static final int WINDOW_HEIGHT = 640;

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
        if (this.controller != null) {
            this.controller.start();
        }
    }

}
