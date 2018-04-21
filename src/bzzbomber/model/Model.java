package bzzbomber.model;

import java.awt.Point;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import com.sun.swing.internal.plaf.synth.resources.synth;

import bzzbomber.controller.Controller;
import bzzbomber.controller.GameState;
import bzzbomber.game.Game;
import bzzbomber.model.entities.Block;
import bzzbomber.model.entities.Bomb;
import bzzbomber.model.entities.Door;
import bzzbomber.model.entities.Entity;
import bzzbomber.model.entities.Explosion;
import bzzbomber.model.entities.HealthPoint;
import bzzbomber.model.entities.BzzBomber;
import bzzbomber.model.entities.BzzBomberImpl;
import bzzbomber.model.entities.Insects;
import bzzbomber.model.entities.InsectsImpl;
import bzzbomber.model.utilities.FileLoader;

/**
 *
 */
public class Model {

    private static final int NUM_OF_LEVELS = 3;
    private static final String[] BOMBER_POSITIONS = new String[] { "/Positions/bomber_pos_lvl1.txt",
            "/Positions/bomber_pos_lvl2.txt", "/Positions/bomber_pos_lvl3.txt" };

    private final List<Point> bomberPositions;
    private final List<Level> levels;
    private int currentLevel;
    private BzzBomber hero;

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
            this.bomberPositions
                    .add(FileLoader.loadStartPositionBomber(BOMBER_POSITIONS[i], Game.TILE_WIDTH, Game.TILE_HEIGHT));
        }

        this.timeExpired = false;
        this.gameWon = false;
        this.gameLost = false;

        this.hero = new BzzBomberImpl(this.bomberPositions.get(0), this);

        /* FDIAOFHAUDKFUHASILHFILASJFIASKIHFLASJHFLDSJFHLSKJAFHLSAJFHASJHFJASHFJSKA */
        this.currentLevel = 0;

    }

    public void reset() {
        this.hero.reset();
        this.hero.setPosition(this.bomberPositions.get(0));
        this.levels.forEach(e -> e.getEntityManager().removeWorldEntities());
        this.levels.forEach(e -> {
            e.createInsect();
            e.createBox();
        });
        this.timer.setSecond(Controller.NUM_SEC_INIT);
    }

    /**
    *
    */
    public void update() {
        this.levels.get(this.currentLevel).update();
    }

    /**
     * VEDIAMO!!
     */
    public void nextLevel() {
        this.timer.setSecond(Controller.NUM_SEC_INIT);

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
    public synchronized BzzBomber getBomber() {
        return this.hero;
    }

    /// TODO: tutti questi metodi si possono raggruppare con un metodo unico e un
    /// predicato che varia fra tutti
    /**
     * @return entities
     */
    public synchronized List<Entity> getEntities() {
        return this.levels.get(this.currentLevel).getEntityManager().getWorldEntities();
    }

    /**
     * @return entities
     */
    public synchronized Set<Bomb> getAllBombs() {
        return new HashSet<>(this.getEntities().stream().filter((a) -> a instanceof Bomb).map(e -> (Bomb) e)
                .collect(Collectors.toSet()));
    }
    
    /**
     * @return entities
     */
    public synchronized Set<HealthPoint> getAllHeart() {
        return new HashSet<>(this.getEntities().stream().filter((a) -> a instanceof HealthPoint).map(e -> (HealthPoint) e)
                .collect(Collectors.toSet()));
    }

    /**
     * @return entities
     */
    public synchronized Set<Block> getAllBlock() {
        return new HashSet<>(this.getEntities().stream().filter((a) -> a instanceof Block).map(e -> (Block) e)
                .collect(Collectors.toSet()));
    }

    /**
     * @return entities
     */
    public synchronized Set<Insects> getAllInsects() {
        return new HashSet<>(this.getEntities().stream().filter((a) -> a instanceof Insects).map(e -> (Insects) e)
                .collect(Collectors.toSet()));
    }

    /**
     * @return entities
     */
    public synchronized Set<Explosion> getAllExplosions() {
        return new HashSet<>(this.getEntities().stream().filter((a) -> a instanceof Explosion).map(e -> (Explosion) e)
                .collect(Collectors.toSet()));
    }

    public synchronized Optional<Door> getDoor() {
        return this.getEntities().stream().filter(d -> d instanceof Door).map(d -> (Door) d).findFirst();
    }

    /**
     * Manage the bomb. Decrement timer for every bomb and it allow to add
     * explosion.
     */

    public synchronized void manageBombExplosion() {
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
                this.getBomber().setNumberBomb();
            }
        }
    }

    /**
     * Manage the insect in game field.
     */
    public synchronized void manageInsects() {
        for (final Insects i : this.getAllInsects()) {
            i.move(this.getAllBlock(), this.getAllBombs(), this.getBomber());
            if (!i.isAlive()) {
                this.getBomber().addEnemyKilled();
                this.getCurrentLevel().getEntityManager().removeEntity(i);
            }
        }
    }

    /**
     * Manage the health in game field.
     */
    public synchronized void manageHealth() {
        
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
     * 
     */
    public void heroWin() {
        this.controller.setGameWin(true);
    }
    
    private void setHealthVisible() {
        if(this.getTimer().getValue() ==  )
        this.getCurrentLevel().getEntityManager()
                .addEntity(new HealthPoint(this.getCurrentLevel().getHealthPositions().get(0), this));
    }

}
