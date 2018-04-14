package bzzbomber.model;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import bzzbomber.controller.Controller;
import bzzbomber.controller.GameState;
import bzzbomber.game.Game;
import bzzbomber.model.entities.Block;
import bzzbomber.model.entities.Bomb;
import bzzbomber.model.entities.Door;
import bzzbomber.model.entities.Entity;
import bzzbomber.model.entities.Explosion;
import bzzbomber.model.entities.Hero;
import bzzbomber.model.entities.HeroImpl;
import bzzbomber.model.entities.Insects;
import bzzbomber.model.entities.InsectsImpl;
import bzzbomber.model.utilities.FileLoader;

/**
 *
 */
/**
 *
 */
public class Model {

    private static final int NUM_OF_LEVELS = 1;
    private static final String BOMBER_POSITION_LVL1 = "/Positions/bomber_pos_lvl1.txt";
    private static final String BOMBER_POSITION_LVL2 = "/Positions/bomber_pos_lvl2.txt";
    private static final String BOMBER_POSITION_LVL3 = "/Positions/bomber_pos_lvl3.txt";

    private final List<Point> bomberPositions;
    private final List<Level> levels;
    private int currentLevel;
    private Hero hero;

    private int tileWidth;
    private int tileHeight;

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
        this.currentLevel = 0;

        for (int i = 0; i < NUM_OF_LEVELS; i++) {
            this.levels.add(new Level(this, i));
        }

        this.bomberPositions.add(FileLoader.loadStartPositionBomber(BOMBER_POSITION_LVL1, Game.WINDOW_WIDTH,
                Game.WINDOW_HEIGHT, 1, Game.GAMEFIELD_HEIGHT_PERCENTAGE, this.levels.get(currentLevel).getRows(),
                this.levels.get(currentLevel).getCols()));
        this.bomberPositions.add(FileLoader.loadStartPositionBomber(BOMBER_POSITION_LVL2, Game.WINDOW_WIDTH,
                Game.WINDOW_HEIGHT, 1, Game.GAMEFIELD_HEIGHT_PERCENTAGE, this.levels.get(currentLevel).getRows(),
                this.levels.get(currentLevel).getCols()));
        this.bomberPositions.add(FileLoader.loadStartPositionBomber(BOMBER_POSITION_LVL3, Game.WINDOW_WIDTH,
                Game.WINDOW_HEIGHT, 1, Game.GAMEFIELD_HEIGHT_PERCENTAGE, this.levels.get(currentLevel).getRows(),
                this.levels.get(currentLevel).getCols()));

        this.reset(GameState.INIT);
    }

    /**
     * @param gamestate
     *            reset model to a new gameState
     */
    public void pubReset(final GameState gamestate) {
        this.reset(gamestate);
    }

    private void reset(final GameState gamestate) {
        this.timeExpired = false;
        this.gameWon = false;
        this.gameLost = false;

        this.hero = new HeroImpl(this.bomberPositions.get(0), this);

        this.currentLevel = 0;

        if (gamestate == GameState.RELAUNCH) {
            // this.timer.setSecond(Controller.NUM_SEC_INIT);
            this.timer = new Timer(Controller.NUM_SEC_INIT);
            this.hero.setEnemyKilled(HeroImpl.INITIAL_MONSTER);
            this.hero.setLife(HeroImpl.INITIAL_LIFE);

            this.getAllInsects().forEach(e -> e.setLife(InsectsImpl.INITIAL_LIFE));
        }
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
            final Point point = this.bomberPositions.get(this.currentLevel);
            this.hero.setPosition(point);
            // this.bomber.setPosition(this.bomberPositions.get(this.currentLevel));
        } else {
            this.gameWon = true;
        }
    }

    /**
     * 
     */
    public void changeLife() {
        this.controller.changeLife();
    }

    /**
     * 
     */
    public void changeEnemy() {
        this.controller.changeEnemy();
    }

    /* GETTERS AND SETTERS */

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

    /// TODO: tutti questi metodi si possono raggruppare con un metodo unico e un
    /// predicato che varia fra tutti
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
        return new HashSet<>(this.getEntities().stream().filter((a) -> a instanceof Bomb).map(e -> (Bomb) e)
                .collect(Collectors.toSet()));
    }

    /**
     * @return entities
     */
    public Set<Block> getAllBlock() {
        return new HashSet<>(this.getEntities().stream().filter((a) -> a instanceof Block).map(e -> (Block) e)
                .collect(Collectors.toSet()));
    }

    /**
     * @return entities
     */
    public Set<Insects> getAllInsects() {
        return new HashSet<>(this.getEntities().stream().filter((a) -> a instanceof Insects).map(e -> (Insects) e)
                .collect(Collectors.toSet()));
    }

    /**
     * @return entities
     */
    public Set<Explosion> getAllExplosions() {
        return new HashSet<>(this.getEntities().stream().filter((a) -> a instanceof Explosion).map(e -> (Explosion) e)
                .collect(Collectors.toSet()));
    }
    
    public Optional<Door> getDoor() {
        return this.getEntities().stream().filter(d -> d instanceof Door).map(d -> (Door) d).findFirst();
    }

    /**
     * Manage the bomb. Decrement timer for every bomb and it allow to add
     * explosion.
     */

    public void manageBombExplosion() {
        this.getAllBombs().forEach(e -> e.decrement());
        this.getAllExplosions().forEach(e -> e.decrement());
        for (final Bomb b : this.getAllBombs()) {
            if (b.isExploded()) {
                this.getCurrentLevel().getEntityManager()
                        .addEntity(new Explosion(new Point(b.getPosition().x - (int) (b.getCollisionBox().width * 1.5),
                                b.getPosition().y - (int) (b.getCollisionBox().height * 1.5)), this));
                this.getCurrentLevel().getEntityManager().removeEntity(b);
            }
        }
        for (final Explosion e : this.getAllExplosions()) {
            if (e.isTimefinish()) {
                this.getCurrentLevel().getEntityManager().removeEntity(e);
            }
        }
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

    /**
     * @return timer
     */
    public Timer getTimer() {
        return this.timer;
    }

    /**
     * @return defensive copy of insects positions
     */
    public List<Point> getInsectsPositions() {
        return this.levels.get(this.currentLevel).getInsectsPositions();
    }

    /**
     * @param w
     */
    public void setTileWidth(final int w) {
        this.tileWidth = w;
    }

    /**
     * @param h
     */
    public void setTileHeight(final int h) {
        this.tileHeight = h;
    }

    /**
     * @return tile width
     */
    public int getTileWidth() {
        return tileWidth;
    }

    /**
     * @return tile height
     */
    public int getTileHeight() {
        return tileHeight;
    }

    public void heroWin() {
        this.controller.setGamePause(true);
        this.controller.heroWin();
    }
}
