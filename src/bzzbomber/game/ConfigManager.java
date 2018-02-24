
package bzzbomber.game;

/**
 *
 */
public class ConfigManager {

    private final boolean soundOn;
    private final Difficulty difficulty;

    /**
     * 
     */
    public ConfigManager() {
        this.soundOn = true;
        this.difficulty = Difficulty.EASY; 
    }

    /**
     * @return current difficulty
     */
    public Difficulty getDifficulty() {
        return difficulty;
    }

    /**
     * @return on or off
     */
    public boolean isSoundOn() {
        return soundOn;
    }

}
