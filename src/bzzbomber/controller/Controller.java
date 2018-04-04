package bzzbomber.controller;

import java.util.List;

import bzzbomber.model.Level;
import bzzbomber.model.Looper;
import bzzbomber.model.Model;
import bzzbomber.model.entities.BomberMan;
import bzzbomber.model.entities.Entity;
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
        System.out.println("current number of keys in list:" + this.gamePlayKeyListener.getInputList().size());
        for (final Input i : this.gamePlayKeyListener.getInputList()) {
            switch (i) {
            case UP: this.model.moveUp(); break;
            case DOWN: this.model.moveDown(); break;
            case LEFT: this.model.moveLeft(); break;
            case RIGHT: this.model.moveRight(); break;
            default:
                break;
            }
        }
    }

    /**
     * 
     */
    public void secPassed() {
//        In theory, this has to update hud status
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
    public BomberMan getBomber() {
        return this.model.getBomber();
    }

	public boolean isGamePause() {
		return gamePause;
	}

	public void setGamePause(boolean gamePause) {
		this.gamePause = gamePause;
	}
}
