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
 * Controller of game.
 */
public class Controller {

    /**
     * Number of total life.
     */
    public static final int NUM_LIFE_TOT = 3;
    /**
     * Number of second in level 1.
     */
    public static final int NUM_SEC_INIT_1 = 100;
    /**
     * Number of second in level 2.
     */
    public static final int NUM_SEC_INIT_2 = 120;
    /**
     * Number of second in level 3.
     */
    public static final int NUM_SEC_INIT_3 = 150;

    private Model model;
    private ViewManager view;
    private Looper looper;
    private Thread thLooper;
    private final KeyManager gamePlayKeyListener;
    private volatile GameState gameState;

    /**
     * Constructor of controller.
     */
    public Controller() {
        this.gameState = GameState.PLAY;
        this.gamePlayKeyListener = KeyManager.getKeyManager();
    }

    /**
     * Method to start the game.
     */
    public void startPlayingGame() {
        this.view.showGame();
        this.view.setKeyListenerOnCurrentView(this.gamePlayKeyListener);

        this.setGamePause(false);
    }

    /**
     * Method to start from the @MainMenuView .
     */
    public void startFromMainView() {
        this.view.showMainMenu();
    }

    /**
     * Update frame and object in game 60 time per second.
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
     * Method that update every second these objects.
     */
    public void secPassed() {
        this.model.getTimer().dec();
        this.model.manageBombExplosion();
        this.model.getBomber().decrementImmunity();
    }

    /**
     * Setter for model.
     * 
     * @param model
     *            The model.
     */
    public void setModel(final Model model) {
        this.model = model;
    }

    /**
     * Setter for view.
     * 
     * @param view
     *            The view.
     */
    public void setView(final ViewManager view) {
        this.view = view;
    }

    /**
     * @return current level
     */
    public Level getCurrentLevel() {
        return this.model.getCurrentLevel();
    }

    /**
     * Getter for the number of level.
     * 
     * @return the number of level
     */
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
     * Getter for Bomberman.
     * 
     * @return a defensive copy of bomber
     */
    public BzzBomber getBomber() {
        return this.model.getBomber();
    }

    /**
     * Getter for game pause.
     * 
     * @return true if the game is in pause, false otherwise
     */
    public boolean isGamePause() {
        return gameState.equals(GameState.PAUSE);
    }

    /**
     * Setter the game in pause.
     * 
     * @param gamePause
     *            The boolean state of pause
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
     * Setter of game lose.
     * 
     * @param gameLose
     *            The boolean state of loose
     */
    public void setGameLose(final boolean gameLose) {
        if (gameLose) {
            this.gameState = GameState.LOST;
            this.handleGameState();
        }
    }

    /**
     * Setter of game relaunch.
     * 
     * @param gameRelaunch
     *            The boolean state of relaunch
     */
    public void setGameRelaunch(final boolean gameRelaunch) {
        if (gameRelaunch) {
            this.gameState = GameState.RELAUNCH;
            this.handleGameState();
        }
    }

    /**
     * Setter for game win.
     * 
     * @param gameWin
     *            The boolean state of win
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

    /**
     * Getter for the timer.
     * 
     * @return the timer
     */
    public Timer getTimer() {
        return this.model.getTimer();
    }

    /**
     * Getter for the game state.
     * 
     * @return the game state
     */
    public GameState getGameState() {
        return this.gameState;
    }

    /**
     * Change the number of life in HUD panel.
     */

    public void changeLife() {
        this.view.getHudPanel().lifeChanged(this.model.getBomber().getRemainingLives());
    }

    /**
     * Change the value of monster in HUD panel.
     */
    public void changeEnemy() {
        this.view.getHudPanel().monsterChanged(this.model.getBomber());
    }

    /**
     * Getter for the score that calculate in a match.
     * 
     * @return the score
     */
    public int getScore() {
        return this.model.getBomber().calculateScore();
    }

    /**
     * Getter for the @ViewManager .
     * 
     * @return the view manager
     */
    public ViewManager getViewManager() {
        return this.view;
    }

    /**
     * Method that set the door visible.
     */
    public void setDoorVisible() {
        this.model.getCurrentLevel().getEntityManager()
                .addEntity(new Door(this.model.getCurrentLevel().getDoorPositions().get(0)));
    }

    /**
     * Method to show winner menu.
     */
    public void heroWin() {
        this.view.showWinMenu();
    }

    /**
     * Method to show statistic.
     */
    public void showStatistic() {
        this.view.showStatisticMenu();
    }
}
