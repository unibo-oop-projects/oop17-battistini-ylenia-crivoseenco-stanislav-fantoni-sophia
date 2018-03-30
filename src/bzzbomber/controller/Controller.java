
package bzzbomber.controller;

import java.util.List;

import bzzbomber.model.Level;
import bzzbomber.model.Looper;
import bzzbomber.model.Model;
import bzzbomber.model.entities.BomberMan;
import bzzbomber.model.entities.Entity;
import bzzbomber.view.menu.ViewManager;

/**
 *
 */
public class Controller {

    private Model model;
    private ViewManager view;
    private final Looper looper;

    /**
     * @param v
     *            view
     * @param m
     *            model
     */
    public Controller() {
        this.looper = new Looper(this);
    }

    /**
     * 
     */
    public void startPlayingGame() {
        this.view.showGame();
        this.looper.start();
    }

    public void startFromMainView() {
        // qui e' dove si istanzia la classe menu, ma poi non sappiamo dove cambiarlo
        this.view.showMainMenu();
    }

    /**
     * 
     */
    public void updateFrame() {
        if (this.model.isTimeExpired() || !this.model.getBomber().isAlive()) {
            this.model.setGameLost(true);
            // this.view.drawYouLoose();
        } else {
            // this.handleInput();
            this.view.draw();
        }

    }

    public void secPassed() {
    }

    public void setModel(final Model m) {
        this.model = m;
    }

    public void setView(final ViewManager v) {
        this.view = v;
    }

    public Level getCurrentLevel() {
        return this.model.getCurrentLevel();
    }

    public List<Entity> getEntities() {
        return this.model.getEntities();
    }

    public BomberMan getBomber() {
        return this.model.getBomber();
    }
}