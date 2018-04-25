package bzzbomber.controller;

import java.util.List;

import bzzbomber.model.Level;
import bzzbomber.model.Looper;
import bzzbomber.model.Model;
import bzzbomber.model.ResetType;
import bzzbomber.model.Timer;
import bzzbomber.model.entities.BzzBomber;
import bzzbomber.model.entities.Door;
import bzzbomber.model.entities.Entity;
import bzzbomber.model.utilities.Direction;
import bzzbomber.model.utilities.Input;
import bzzbomber.view.menu.ViewManager;

/**
 *
 */
public class Controller {

    /**
     * Number of total life.
     */
    public static final int NUM_LIFE_TOT = 3;
    /**
     * Number of second to play game.
     */
    public static final int NUM_SEC_INIT_1 = 100;
    public static final int NUM_SEC_INIT_2 = 120;
    public static final int NUM_SEC_INIT_3 = 150;

  
    /**
     * Number of total insect in this level.
     */
    public static final int NUM_INSECT_TOT_1 = 5;
    public static final int NUM_INSECT_TOT_2 = 7;
    public static final int NUM_INSECT_TOT_3 = 9;
   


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
        this.handleGamePlayViewKeyInput();
        this.model.manageInsects();
        this.model.getBomber().contactWithEntity();
        this.model.manageHealth();
        this.view.draw();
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
        //TODO: aggiunger qui il health appear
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
    
    public int getLevelInt() {
        return this.model.getLevelInt();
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
    public BzzBomber getBomber() {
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
            this.handleGameState();
        }
    }

    /**
     * @param gameRelaunch
     */
    public void setGameRelaunch(final boolean gameRelaunch) {
        if (gameRelaunch) {
            this.gameState = GameState.RELAUNCH;
            this.handleGameState();
        }
    }

    /**
     * @param gameWin
     */
    public void setGameWin(final boolean gameWin) {
        if (gameWin) {
            this.gameState = GameState.WON;
            this.handleGameState();
        }
    }

    /**
     * 
     */
    public void levelChanged() {
        this.view.reset(ResetType.LEVEL_CHANGED);
        this.changeEnemy();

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
            this.view.getHudPanel().showDialogLoose();
            break;
        case WON:
            this.turnOffLooper();
            System.out.println("YOU WON THE GAME");
            this.view.showWinMenu();
            break;
        case RELAUNCH:
            this.turnOffLooper();
            this.model.reset(ResetType.TOTAL);
            this.view.reset(ResetType.TOTAL);
            System.out.println("RESTART GAME");
        default:
            break;
        }
    }

    private void turnOnLooper() {
        this.gamePlayKeyListener.clearAll();
        if (this.thLooper != null && this.thLooper.isAlive()) {
            try {
                this.thLooper.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        this.looper = new Looper(this);
        this.looper.setOn();
        this.thLooper = new Thread(this.looper);
        this.thLooper.start();
    }

    private void turnOffLooper() {
        this.gamePlayKeyListener.clearAll();
        this.looper.setOff();
    }

    public Timer getTimer() {
        return this.model.getTimer();
    }

    public GameState getGameState() {
        return this.gameState;
    }

    public void changeLife() {
        this.view.getHudPanel().lifeChanged(this.model.getBomber().getRemainingLives());
    }

    public void changeEnemy() {
        this.view.getHudPanel().monsterChanged(this.model.getBomber());
    }

    public int getScore() {
        return this.model.getBomber().calculateScore();
    }

    public ViewManager getViewManager() {
        return this.view;
    }

    public void setDoorVisible() {
        this.model.getCurrentLevel().getEntityManager()
                .addEntity(new Door(this.model.getCurrentLevel().getDoorPositions().get(0)));
    }

    public void heroWin() {
        this.view.showWinMenu();
    }

    public void showStatistic() {
        this.view.showStatisticMenu();
    }

//	public void setWasd(final boolean b) {
//		this.gamePlayKeyListener.setWasd(b);
//
//	}
}
