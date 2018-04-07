package bzzbomber.controller;

import java.util.List;

import bzzbomber.model.Level;
import bzzbomber.model.Looper;
import bzzbomber.model.Model;
import bzzbomber.model.entitiesnew.Entity;
import bzzbomber.model.entitiesnew.Hero;
import bzzbomber.model.utilities.Direction;
import bzzbomber.model.utilities.Input;
import bzzbomber.view.menu.ViewManager;

/**
 *
 */
public class Controller {

    private Model model;
    private ViewManager view;
    private final Looper looper;
    private final KeyManager gamePlayKeyListener;
    private volatile boolean gamePause;

    /**
     * 
     */
    public Controller() {
        this.gamePause = false;
        this.looper = new Looper(this);
        this.gamePlayKeyListener = KeyManager.getKeyManager();
    }

    /**
     * 
     */
    public void startPlayingGame() {
        this.view.showGame();
        this.view.setKeyListenerOnCurrentView(this.gamePlayKeyListener);
        this.looper.start();
    }

    /**
     * 
     */
    public void startFromMainView() {
        // qui e' dove si istanzia la classe menu, ma poi non sappiamo dove cambiarlo
        this.view.showMainMenu();
    }

    /**
     * 
     */
    public void updateFrame() {
        if (!this.model.isTimeExpired() && this.model.getBomber().isAlive()) {
            this.handleGamePlayViewKeyInput();
            this.view.draw();
        }
    }

    private void handleGamePlayViewKeyInput() {
        this.gamePlayKeyListener.update();
        for (final Input i : this.gamePlayKeyListener.getInputList()) {
            switch (i) {
            /// TODO: il move è da usare quello con le collision come parametri
            case UP:
                this.model.getBomber().move(Direction.UP, this.model.getAllBlock(), this.model.getAllBombs(), this.model.getAllInsects());
                break;
            case DOWN:
                this.model.getBomber().move(Direction.DOWN, this.model.getAllBlock(), this.model.getAllBombs(), this.model.getAllInsects());
                break;
            case LEFT:
                this.model.getBomber().move(Direction.LEFT, this.model.getAllBlock(), this.model.getAllBombs(), this.model.getAllInsects());
                break;
            case RIGHT:
                this.model.getBomber().move(Direction.RIGHT, this.model.getAllBlock(), this.model.getAllBombs(), this.model.getAllInsects());
                break;
            default:
                break;
            }
        }
    }

    /**
     * 
     */
    public void secPassed() {
        // In theory, this has to update hud status
    }

    /**
     * @param m
     */
    public void setModel(final Model m) {
        this.model = m;
    }

    /**
     * @param v
     */
    public void setView(final ViewManager v) {
        this.view = v;
    }

    /**
     * @return current level
     */
    public Level getCurrentLevel() {
        return this.model.getCurrentLevel();
    }

    /**
     * @return defensive copy of entities
     */
    public List<Entity> getEntities() {
        return this.model.getEntities();
    }

    /**
     * @return defensive copy of bomber
     */
    public Hero getBomber() {
        return this.model.getBomber();
    }

    public boolean isGamePause() {
        return gamePause;
    }

    public void setGamePause(boolean gamePause) {
        this.gamePause = gamePause;
    }
}
