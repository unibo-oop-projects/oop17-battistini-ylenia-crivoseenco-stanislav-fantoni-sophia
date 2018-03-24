
package bzzbomber.model;

import java.util.ArrayList;
import java.util.List;

import bzzbomber.controller.Controller;
import bzzbomber.model.entities.BomberMan;
import bzzbomber.model.entities.Entity;
import bzzbomber.model.utilities.FileLoader;
import bzzbomber.model.utilities.Position;

/**
 *
 */
public class Model {

    private static final String BOMBER_POSITION_LVL1 = "/Positions/bomber_pos_lvl1.txt";
    private static final String BOMBER_POSITION_LVL2 = "/Positions/bomber_pos_lvl2.txt";
    private static final String BOMBER_POSITION_LVL3 = "/Positions/bomber_pos_lvl3.txt";

    private final List<Position<Number>> bomberPositions;
    private final List<Level> levels;
    private int currentLevel;
    private final BomberMan bomber;

    // private final Timer timer;
    private boolean timeExpired;
    private boolean gameWon;
    private boolean gameLost;
    
    private Controller controller;

    /**
     * 
     */
    public Model() {
        // this.timer = new Timer(null, currentLevel);
        this.timeExpired = false;
        this.gameWon = false;
        this.gameLost = false;
        this.bomber = new BomberMan(this, FileLoader.loadStartPositionBomber(BOMBER_POSITION_LVL1));

        this.levels = new ArrayList<>();
        this.levels.add(new Level(this, Level.LEVEL1_FILE));
        this.levels.add(new Level(this, Level.LEVEL2_FILE));
        this.levels.add(new Level(this, Level.LEVEL3_FILE));

        this.bomberPositions = new ArrayList<>();
        this.bomberPositions.add(FileLoader.loadStartPositionBomber(BOMBER_POSITION_LVL1));
        this.bomberPositions.add(FileLoader.loadStartPositionBomber(BOMBER_POSITION_LVL2));
        this.bomberPositions.add(FileLoader.loadStartPositionBomber(BOMBER_POSITION_LVL3));

        this.currentLevel = 0;

    }

    // /**
    // *
    // */
    // public void update() {
    // this.levels.get(this.currentLevel).update();
    // }
    //
    // /**
    // *
    // */
    // public void secPassed() {
    // this.timer.subtractSec();
    // }
    //
    // /**
    // * @return secs
    // */
    // public int getSeconds() {
    // return this.timer.getSeconds();
    // }
    //
    // /**
    // * @return mins
    // */
    // public int getMinutes() {
    // return this.timer.getMinutes();
    // }
    //
    // /**
    // * @param value
    // */
    // public void setTimeExpired(final boolean value) {
    // this.timeExpired = value;
    // }

    /**
     * 
     */
    public void nextLevel() {
        if (this.currentLevel < this.levels.size()) {
            this.currentLevel++;
            this.bomber.setPosition(this.bomberPositions.get(this.currentLevel));
        } else {
            this.gameWon = true;
        }
    }

    /**
     * @return timer
     */
    public Level getCurrentLevel() {
        return this.levels.get(this.currentLevel);
    }

    /**
     * @return timer
     *//*
    public Timer getTimer() {
        return timer;
    }
*/
    /**
     * @return game map
     */
    public Model getGameMap() {
        return this;
    }

    /**
     * @return bomberman
     */
    public BomberMan getBomber() {
        return this.bomber;
    }

    /**
     * @return entities
     */
    public List<Entity> getEntities() {
        return this.levels.get(this.currentLevel).getEntityManager().getWorldEntities();
    }

    /**
     * @return time expired
     */
    public boolean isTimeExpired() {
        return timeExpired;
    }

    /**
     * @return game won
     */
    public boolean isGameWon() {
        return gameWon;
    }

    /**
     * @param gameWon
     */
    public void setGameWon(final boolean gameWon) {
        this.gameWon = gameWon;
    }

    /**
     * @return game lost
     */
    public boolean isGameLost() {
        return gameLost;
    }

    /**
     * @param gameLost
     */
    public void setGameLost(final boolean gameLost) {
        this.gameLost = gameLost;
    }

    /**
     * 
     */
    public void moveUp() {
        this.bomber.setyMove(-this.bomber.getSpeed());
        this.bomber.move();
    }

    /**
     * 
     */
    public void moveDown() {
        this.bomber.setyMove(this.bomber.getSpeed());
        this.bomber.move();
    }

    /**
     * 
     */
    public void moveLeft() {
        this.bomber.setxMove(-this.bomber.getSpeed());
        this.bomber.move();
    }

    /**
     * 
     */
    public void moveRight() {
        this.bomber.setxMove(this.bomber.getSpeed());
        this.bomber.move();
    }
    
    public void setController(final Controller c) {
    	this.controller = c;
    }

}
