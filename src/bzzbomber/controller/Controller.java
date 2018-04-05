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
    private Thread thLooper;
    private Looper looper;
    private final KeyManager gamePlayKeyListener;
    private volatile GameState gameState;

    /**
     * 
     */
    public Controller() {
        this.gameState = GameState.PLAY;
        this.gamePlayKeyListener = KeyManager.getKeyManager();
        this.looper = null;
    }

    /**
     * 
     */
    public void startPlayingGame() {
        this.view.showGame();
        this.view.setKeyListenerOnCurrentView(this.gamePlayKeyListener);

        this.setGamePause(false);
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
        } else {
            this.setGameLose(true);
        }
    }

    private void handleGamePlayViewKeyInput() {
        this.gamePlayKeyListener.update();
        for (final Input i : this.gamePlayKeyListener.getInputList()) {
            switch (i) {
            case UP:
                this.model.moveUp();
                break;
            case DOWN:
                this.model.moveDown();
                break;
            case LEFT:
                this.model.moveLeft();
                break;
            case RIGHT:
                this.model.moveRight();
                break;
            default:
                break;
            }
        }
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

    /**
     * @return game in pause
     */
    public boolean isGamePause() {
        return gameState.equals(GameState.PAUSE);
    }

    /**
     * @param gamePause 
     */
    public void setGamePause(final boolean gamePause) {
        if (gamePause) {
            this.gameState = GameState.PAUSE;
        } else {
            this.gameState = GameState.PLAY;
        }
        this.handleGameState();
    }

    /**
     * @param gameLose 
     */
    public void setGameLose(final boolean gameLose) {
        if (gameLose) {
            this.gameState = GameState.LOST;
        }
        this.handleGameState();
    }

    private void handleGameState() {
        switch (this.gameState) {
        case PLAY:
            this.terminateThread();
            this.looper = new Looper(this, true);
            this.thLooper = new Thread(this.looper);
            this.thLooper.start();
            System.out.println("GAME IS RUNNING");
            break;
        case PAUSE:
            this.terminateThread();
            System.out.println("GAME PAUSED");
            break;
        case LOST:
            this.terminateThread();
            System.out.println("GAME FINISHED");
            break;
        case WON:
            this.terminateThread();
            System.out.println("YOU WON THE GAME");
            break;
        default:
            break;
        }
    }

    private void terminateThread() {
        if (this.thLooper != null) {
            this.looper.stop();
            try {
                this.thLooper.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
