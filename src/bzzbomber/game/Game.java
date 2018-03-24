
package bzzbomber.game;

import java.awt.Toolkit;

import bzzbomber.controller.Controller;
import bzzbomber.model.Model;
import bzzbomber.view.GameView;
import bzzbomber.view.menu.ViewManager;
import bzzbomber.view.menu.ViewManagerImpl;

/**
 *
 */
public class Game {

    public static final String GAME_TITLE = "BzzBomber";
    public static final int WINDOW_WIDTH = (int) (Toolkit.getDefaultToolkit().getScreenSize().getWidth() * 0.7);
    public static final int WINDOW_HEIGHT = (int) (Toolkit.getDefaultToolkit().getScreenSize().getHeight() * 0.7);
    
    private final Model model;
    private final Controller controller;
    private final ViewManager view;

    /**
     * 
     */
    public Game() {
        this.model = new Model();
        this.view = new ViewManagerImpl();
        this.controller = new Controller();
        
        this.model.setController(this.controller);
        this.view.setController(this.controller);
        this.controller.setModel(this.model);
        this.controller.setView(this.view);
    }

    /**
     * 
     */
    public void start() {
        this.controller.startGame();
    }

}
