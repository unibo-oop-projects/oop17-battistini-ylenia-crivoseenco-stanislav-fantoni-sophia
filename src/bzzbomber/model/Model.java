
package bzzbomber.model;

import java.util.Observable;

import bzzbomber.model.entities.BomberMan;

/**
 *
 */
public class Model extends Observable {

    private final Timer timer;
    private final GameWorld gameMap;
    private final BomberMan bomber;
    private boolean timeExpired;

    /**
     * 
     */
    public Model() {
        this.gameMap = new GameWorld();
        this.bomber = this.gameMap.getEntityManager().getBomber();
        this.timer = new Timer(this, 0, 3);
        this.timeExpired = false;
    }

    /**
     * 
     */
    public void broadcast() {
        setChanged();
        notifyObservers();
    }

    /**
     * 
     */
    public void secPassed() {
        this.timer.subtractSec();
        setChanged();
        notifyObservers();
    }

    /**
     * @param value 
     */
    public void setTimeExpired(final boolean value) {
        this.timeExpired = value;
        setChanged();
        notifyObservers();
    }

    /**
     * @return timer
     */
    public Timer getTimer() {
        return timer;
    }

    /**
     * @return game map
     */
    public GameWorld getGameMap() {
        return gameMap;
    }

    /**
     * @return bomberman
     */
    public BomberMan getBomber() {
        return bomber;
    }

    /**
     * 
     */
    public void moveUp() {
        this.bomber.setyMove(-bomber.getSpeed());
        this.bomber.moveY();
        setChanged();
        notifyObservers();
    }

    /**
     * 
     */
    public void moveDown() {
        this.bomber.setyMove(bomber.getSpeed());
        this.bomber.moveY();
        setChanged();
        notifyObservers();
    }

    /**
     * 
     */
    public void moveLeft() {
        this.bomber.setxMove(-bomber.getSpeed());
        this.bomber.moveX();
        setChanged();
        notifyObservers();
    }

    /**
     * 
     */
    public void moveRight() {
        this.bomber.setxMove(bomber.getSpeed());
        this.bomber.moveX();
        setChanged();
        notifyObservers();
    }

}
