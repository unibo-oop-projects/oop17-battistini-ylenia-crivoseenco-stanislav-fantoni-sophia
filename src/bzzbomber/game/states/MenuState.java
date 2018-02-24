
package bzzbomber.game.states;

import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import bzzbomber.game.StateSwitcher;

/**
 *
 */
public class MenuState extends State implements KeyListener {

    private boolean showStartGame;

    /**
     * @param ss state switcher
     */
    public MenuState(final StateSwitcher ss) {
        super(StateType.MENU, ss);
        this.showStartGame = false;
    }

    /**
     * 
     */
    public void initState() {
        this.stateSwitcher.getMainFrame().addKeyListener(this);
    }

    @Override
    public void update() {
        handleInput();
    }

    @Override
    public void draw(final Graphics g) {
        g.drawString("Press the P button to start game", 400, 200);
    }

    @Override
    public void handleInput() {
        if (this.showStartGame) {
            this.showStartGame = false;
            this.stateSwitcher.switchStateTo(StateType.GAME);
        }
    }

    @Override
    public void keyTyped(final KeyEvent e) { }

    @Override
    public void keyPressed(final KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_P) {
            this.showStartGame = true;
        }
        handleInput();
    }

    @Override
    public void keyReleased(final KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_P) {
            this.showStartGame = false;
        }
        handleInput();
    }

}
