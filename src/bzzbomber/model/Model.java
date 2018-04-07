package bzzbomber.model;

import java.awt.Point;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import bzzbomber.controller.Controller;
import bzzbomber.controller.GameState;
import bzzbomber.model.entities.Block;
import bzzbomber.model.entities.Bomb;
import bzzbomber.model.entities.Entity;
import bzzbomber.model.entities.Hero;
import bzzbomber.model.entities.HeroImpl;
import bzzbomber.model.entities.Insects;
import bzzbomber.model.entities.InsectsImpl;
import bzzbomber.model.utilities.FileLoader;

/**
 *
 */
public class Model {

    private static final String BOMBER_POSITION_LVL1 = "/Positions/bomber_pos_lvl1.txt";
    private static final String BOMBER_POSITION_LVL2 = "/Positions/bomber_pos_lvl2.txt";
    private static final String BOMBER_POSITION_LVL3 = "/Positions/bomber_pos_lvl3.txt";

    private final List<Point2D> bomberPositions;
    private final List<Level> levels;
    private int currentLevel;
    // private final BomberMan bomber;
    private Hero hero;

    private Timer timer;
    private boolean timeExpired;
    private boolean gameWon;
    private boolean gameLost;

    private Controller controller;

    /**
     * 
     */
    public Model() {
    	 this.bomberPositions = new ArrayList<>();
         this.levels = new ArrayList<>();
    	 this.timer = new Timer(Controller.NUM_SEC_INIT);

    	 this.reset(GameState.INIT);
    }

    /**
    *
    */
    public void update() {
        this.levels.get(this.currentLevel).update();
    }

    /**
     * 
     */
    public void nextLevel() {
        if (this.currentLevel < this.levels.size()) {
            this.currentLevel++;
            /// TODO: ho dovuto riconvertirli ad interi e vanno lo stesso
            Point2D point2d = this.bomberPositions.get(this.currentLevel);
            this.hero.setPosition(new Point((int) (point2d.getX()), (int) (point2d.getY())));
            // this.bomber.setPosition(this.bomberPositions.get(this.currentLevel));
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
     * @return game map
     */
    public Model getGameMap() {
        return this;
    }

    /**
     * @return bomberman
     */
    public Hero getBomber() {
        return this.hero;
    }

    /**
     * @return entities
     */
    public List<Entity> getEntities() {
        return this.levels.get(this.currentLevel).getEntityManager().getWorldEntities();
    }

    /**
     * @return entities
     */
    public Set<Bomb> getAllBombs() {
        return this.levels.get(this.currentLevel).getEntityManager().getBombEntities();
    }

    /**
     * @return entities
     */
    public Set<Block> getAllBlock() {
        return this.levels.get(this.currentLevel).getEntityManager().getBlockEntities();
    }

    /**
     * @return entities
     */
    public Set<Insects> getAllInsects() {
        return this.levels.get(this.currentLevel).getEntityManager().getInsectEntities();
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
     * @return game lost
     */
    public boolean isGameLost() {
        return gameLost;
    }

    /**
     * @param c
     *            controller
     */
    public void setController(final Controller c) {
        this.controller = c;
    }
    
    public void reset(GameState gamestate) {
         this.timeExpired = false;
         this.gameWon = false;
         this.gameLost = false;
         
         this.levels.clear();
         this.bomberPositions.clear();
         
         /// TODO: ho dovuto riconvertirli ad interi e vanno lo stesso
         Point2D point2d = FileLoader.loadStartPositionBomber(BOMBER_POSITION_LVL1);
         this.hero = new HeroImpl(new Point((int) (point2d.getX()), (int) (point2d.getY())), this);
     
         this.levels.add(new Level(this, Level.LEVEL1_FILE));
         this.levels.add(new Level(this, Level.LEVEL2_FILE));
         this.levels.add(new Level(this, Level.LEVEL3_FILE));  
         
         this.bomberPositions.add(FileLoader.loadStartPositionBomber(BOMBER_POSITION_LVL1));
         this.bomberPositions.add(FileLoader.loadStartPositionBomber(BOMBER_POSITION_LVL2));
         this.bomberPositions.add(FileLoader.loadStartPositionBomber(BOMBER_POSITION_LVL3));

         this.currentLevel = 0;
         
         if(gamestate == GameState.RELAUNCH) {
        	// this.timer.setSecond(Controller.NUM_SEC_INIT);
        	 this.timer = new Timer(Controller.NUM_SEC_INIT);
        	 this.hero.setEnemyKilled(HeroImpl.INITIAL_MONSTER);
        	 this.hero.setLife(HeroImpl.INITIAL_LIFE);
        	
        	 
        	 this.getAllInsects().forEach(e -> e.setLife(InsectsImpl.INITIAL_LIFE));
         }
    }
    
    public Timer getTimer() {
    	return this.timer;
    }
    
    public void changeLife() {
    	this.controller.changeLife();
    }
    
    public void changeEnemy() {
    	this.controller.changeEnemy();
    }

}
