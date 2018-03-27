package bzzbomber.model.entitiesnew;

/**
 * This class create an Insect Tile.
 * 
 * @author Ylenia Battistini
 */
public class InsectTile {

    private final boolean live;

    /**
     * Constructor for InsectTile This method set true the insect live when the
     * insects is created.
     */
    private InsectTile() {
        this.live = true;
    }

    /**
     * This method says if the insect is alive.
     * 
     * @return true if the insect is alive, false otherwise.
     */

    public boolean isInsectLives() {
        return this.live;
    }

}
