

package bzzbomber.controller;

import bzzbomber.model.Looper;
import bzzbomber.model.Model;
import bzzbomber.view.menu.ViewManager;
/**
 *
 */
public class Controller{

    private static final int RANGE_KEYS = 256;

    private Model model;
    private ViewManager view;
    private final Looper looper;

    private boolean[] keys;

    /**
     * @param v view
     * @param m model
     */
    public Controller() {
        this.looper = new Looper(this);

        this.keys = new boolean[RANGE_KEYS];
    }

    /**
     * 
     */
    public void start() {
    	this.view.showGame();
    	this.looper.start();
    }
    
    public void startGame() {
       //qui e' dove si istanzia la classe menu, ma poi non sappiamo dove cambiarlo
        this.view.showMainMenu();
    }
    /**
     * 
     */
    public void updateFrame() {
//        if (this.model.isTimeExpired() || !this.model.getBomber().isAlive()) {
//            this.model.setGameLost(true);
//            this.view.drawYouLoose();
//        } else {
//            this.handleInput();
//            this.view.drawEverything();
//        }

    }
    
    public void setModel(final Model m) {
    	this.model = m;
    }
    
    public void setView(final ViewManager v) {
    	this.view = v;
    }
}