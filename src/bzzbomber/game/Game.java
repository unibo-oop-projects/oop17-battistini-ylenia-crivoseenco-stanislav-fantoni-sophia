
package bzzbomber.game;

import bzzbomber.view.GlobalWindow;

/**
 *
 */
public class Game {

    private final StateSwitcher stateSwitcher;

    /**
     * 
     */
    public Game() {
        final GlobalWindow view = new GlobalWindow();
        this.stateSwitcher = new StateSwitcher(view.getFrame(), view.getMainCanvas());
    }

    /**
     * 
     */
    public void start() {
        if (this.stateSwitcher != null) {
            this.stateSwitcher.startDefaultState();
        }
    }

}
