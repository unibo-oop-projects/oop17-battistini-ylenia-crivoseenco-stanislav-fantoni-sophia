package bzzbomber.controller;

import java.util.List;
import bzzbomber.model.Level;
import bzzbomber.model.Looper;
import bzzbomber.model.Model;
import bzzbomber.model.Timer;
import bzzbomber.model.entities.Door;
import bzzbomber.model.entities.Entity;
import bzzbomber.model.entities.Hero;
import bzzbomber.model.entities.Insects;
import bzzbomber.model.utilities.Direction;
import bzzbomber.model.utilities.Input;
import bzzbomber.view.menu.ViewManager;

/**
 *
 */
public class Controller {

    /**
     * Number of second to play game.
     */
    public static final int NUM_SEC_INIT = 100;
    /**
     * Number of total life.
     */
    public static final int NUM_LIFE_TOT = 3;
    /**
     * Number of total insect in this level.
     */
    public static final int NUM_INSECT_TOT = 5;

    private Model model;
    private ViewManager view;
    private Looper looper;
    private Thread thLooper;
    private final KeyManager gamePlayKeyListener;
    private volatile GameState gameState;

    /**
     * 
     */
    public Controller() {
        this.gameState = GameState.PLAY;
        this.gamePlayKeyListener = KeyManager.getKeyManager();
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
            //this.manageInsects();
            this.model.getBomber().contactWithEntity(this.model.getAllInsects());
            this.view.draw();
        } else {
            this.setGameLose(true);
        }
    }

    private void manageInsects() {
        for (final Insects i : this.model.getAllInsects()) {
            i.move(this.model.getAllBlock(), this.model.getAllBombs(), this.getBomber());
            if (!i.isAlive()) {
                this.model.getBomber().addEnemyKilled();
                this.model.getCurrentLevel().getEntityManager().removeEntity(i);
            }
        }
    }

    private void handleGamePlayViewKeyInput() {
        this.gamePlayKeyListener.update();
        for (final Input i : this.gamePlayKeyListener.getInputList()) {
            switch (i) {
            case UP:

                this.model.getBomber().move(Direction.UP, this.model.getAllBlock(), this.model.getAllBombs(),
                        this.model.getAllInsects());
                break;
            case DOWN:
                this.model.getBomber().move(Direction.DOWN, this.model.getAllBlock(), this.model.getAllBombs(),
                        this.model.getAllInsects());
                break;
            case LEFT:
                this.model.getBomber().move(Direction.LEFT, this.model.getAllBlock(), this.model.getAllBombs(),
                        this.model.getAllInsects());
                break;
            case RIGHT:
                this.model.getBomber().move(Direction.RIGHT, this.model.getAllBlock(), this.model.getAllBombs(),
                        this.model.getAllInsects());
                break;
            case SPACE:
                this.model.getBomber().plantBomb(this.model.getAllBombs());
            default:
                break;
            }
        }
    }

    /**
     * 
     */
    public void secPassed() {
        this.model.getTimer().dec();
        this.model.manageBombExplosion();
        this.model.getBomber().decrementImmunity();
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

    public void setGameRelaunch(final boolean gameRelaunch) {
        if (gameRelaunch) {
            this.gameState = GameState.RELAUNCH;
        }
        this.handleGameState();
    }

    private void handleGameState() {
        switch (this.gameState) {
        case PLAY:
            this.turnOnLooper();
            System.out.println("GAME IS RUNNING");
            break;
        case PAUSE:
            this.turnOffLooper();
            System.out.println("GAME PAUSED");
            break;
        case LOST:
            this.turnOffLooper();
            System.out.println("GAME FINISHED");
            break;
        case WON:
            this.turnOffLooper();
            System.out.println("YOU WON THE GAME");
            break;
        case RELAUNCH:
            this.turnOffLooper();
            this.view.reset();

            System.out.println("RESTART GAME");
        default:
            break;
        }
    }

    private void turnOnLooper() {
        this.gamePlayKeyListener.clearAll();
        this.looper = new Looper(this);
        this.looper.setOn();
        this.thLooper = new Thread(this.looper);
        this.thLooper.start();
    }

    private void turnOffLooper() {
        this.gamePlayKeyListener.clearAll();
        this.looper.setOff();
        this.thLooper.interrupt();
    }

    public Timer getTimer() {
        return this.model.getTimer();
    }

    public void reset() {
        this.gamePlayKeyListener.clearAll();
        this.model.pubReset(this.gameState);
    }

    public GameState getGameState() {
        return this.gameState;
    }

    public void changeLife() {
        this.view.getHudPanel().lifeChanged(this.model.getBomber());
    }

    public void changeEnemy() {
        this.view.getHudPanel().monsterChanged(this.model.getBomber());
    }

    public int getScore() {
        return this.model.getBomber().calculateScore();
    }

    /**
     * @param w
     */
    public void setTileWidth(final int w) {
        this.model.setTileWidth(w);
    }

    /**
     * @param h
     */
    public void setTileHeight(final int h) {
        this.model.setTileHeight(h);
    }
 
    public ViewManager getViewManager() {
        return this.view;
    }
    
    public void setDoorVisible() {
        this.model.getCurrentLevel().getEntityManager().addEntity(new Door(this.model.getCurrentLevel().getDoorPositions().get(0), this.model));
    }
    
    public void heroWin() {
        this.view.showWinMenu();
    }
}
