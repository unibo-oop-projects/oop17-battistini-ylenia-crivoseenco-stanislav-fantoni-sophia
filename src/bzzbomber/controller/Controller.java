

package bzzbomber.controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import bzzbomber.model.Looper;
import bzzbomber.model.Model;
import bzzbomber.view.View;
import bzzbomber.view.menu.MainMenu;
import bzzbomber.view.menu.MenuManager;
import bzzbomber.view.menu.MenuManagerImpl;
/**
 *
 */
public class Controller implements KeyListener {

    private static final int RANGE_KEYS = 256;

    private final View view;
    private final Model model;
    private final MenuManager managerMenu;
    private final Looper looper;

    private boolean[] keys;

    /**
     * @param v view
     * @param m model
     */
    public Controller(final View v, final Model m) {
        this.view = v;
        this.model = m;
        this.managerMenu = new MenuManagerImpl(this);
        this.looper = new Looper(this);

        this.keys = new boolean[RANGE_KEYS];
    }

    /**
     * 
     */
    public void start() {       //per noi sarebbe meglio chiamarlo startGame in modo da farlo partire solo alla pressione del bottone start
        this.looper.start();
        this.view.addKeyListener(this);
    }
    
    public void startGame() {
       //qui Ã¨ dove si istanzia la classe menu, ma poi non sappiamo dove cambiarlo
        this.managerMenu.showMainMenu();
        
    }
    /**
     * 
     */
    public void updateFrame() {
        if (this.model.isTimeExpired() || !this.model.getBomber().isAlive()) {
            this.model.setGameLost(true);
            this.view.drawYouLoose();
        } else {
            this.handleInput();
            this.view.drawEverything();
        }

    }

    private void handleInput() {
        if (keys[KeyEvent.VK_W]) {
            this.model.moveUp();
        }
        if (keys[KeyEvent.VK_S]) {
            this.model.moveDown();
        }
        if (keys[KeyEvent.VK_A]) {
            this.model.moveLeft();
        }
        if (keys[KeyEvent.VK_D]) {
            this.model.moveRight();
        }
    }

    /**
     * 
     */
   /* public void secPassed() {
        this.model.secPassed();
        if (this.model.getMinutes() == 0 && this.model.getSeconds() == 0) {
            this.model.setTimeExpired(true);
        }
    }*/

    @Override
    public void keyTyped(final KeyEvent e) { }

    @Override
    public void keyPressed(final KeyEvent e) {
        keys[e.getKeyCode()] = true;
        System.out.println("Key " + KeyEvent.getKeyText(e.getKeyCode()) + " has been pressed");
    }

    @Override
    public void keyReleased(final KeyEvent e) {
        keys[e.getKeyCode()] = false;
    }
}