
package bzzbomber.game.states;

import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import bzzbomber.game.StateSwitcher;
import bzzbomber.model.GameWorld;

/**
 *
 */
public class GameState extends State implements KeyListener {

    private final GameWorld gameWorld;
    private boolean showMenu;

    /**
     * @param ss state switcher
     */
    public GameState(final StateSwitcher ss) {
        super(StateType.GAME, ss);
        this.gameWorld = new GameWorld(stateSwitcher);
        this.showMenu = false;
    }

    /**
     * 
     */
    public void initState() {
        this.gameWorld.initGameWorld();
        this.stateSwitcher.getMainFrame().addKeyListener(this);
    }

    @Override
    public void update() {
        handleInput();
        this.gameWorld.update();
    }

    @Override
    public void draw(final Graphics g) {
        this.gameWorld.draw(g);
    }

    @Override
    public void handleInput() {
        if (this.showMenu) {
            this.showMenu = false;
            this.stateSwitcher.switchStateTo(StateType.MENU);
        }
    }

    @Override
    public void keyTyped(final KeyEvent e) { }

    @Override
    public void keyPressed(final KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_P) {
            this.showMenu = true;
        }
    }

    @Override
    public void keyReleased(final KeyEvent e) { }
}
