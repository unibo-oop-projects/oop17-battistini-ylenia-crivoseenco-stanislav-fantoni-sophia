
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

    private Model model;
    private View view;
    private Controller controller;

    /**
     * 
     */
    public Game() {
        this.initGame();
    }

    /**
     * 
     */
    private void initGame() {
        this.model = new Model();
        this.view = new View(GAME_TITLE, WINDOW_WIDTH, WINDOW_HEIGHT);
        this.controller = new Controller(this.model, this.view);
    }

    /**
     * 
     */
    public void start() {

    }

    /**
     * @return model
     */
    public Model getModel() {
        return model;
    }
    /**
     * @return view
     */
    public View getView() {
        return view;
    }
    /**
     * @return controller
     */
    public Controller getController() {
        return controller;
    }
}
