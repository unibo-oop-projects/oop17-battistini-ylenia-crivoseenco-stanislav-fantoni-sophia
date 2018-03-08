
package bzzbomber.game;

import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.util.List;

import bzzbomber.controller.Controller;
import bzzbomber.controller.KeyManager;
import bzzbomber.game.states.GameState;
import bzzbomber.game.states.MenuState;
import bzzbomber.game.states.State;
import bzzbomber.game.states.GlobalManager;
import bzzbomber.model.Model;
import bzzbomber.model.utilities.Input;
import bzzbomber.view.View;

/**
 *
 */
public class Game implements Runnable {

    private static final String GAME_TITLE = "BzzBomberman";
    private static final int WINDOW_WIDTH = 1024;
    private static final int WINDOW_HEIGHT = 640;
    private static final int BUFFERS_FOR_DOUBLE_BUFFERING_STRATEGY = 2;
    private static final int FPS = 60;
    private static final double TIME_PER_UPDATE = 1000000000 / FPS; // 10^9 nanosecs in 1 sec

    // MVC components
    private final Model model;
    private final View view;
    private final Controller controller;

    // Input Managing
    private final KeyManager keyManager;

    // Game states
    // The states have to be organised in a proper class
    // to avoid this public fields
    public final State gameState;
    public final State menuState;
    private boolean running = false;

    // Thread
    private Thread thread;

    /**
     * 
     */
    public Game() {
        this.model = new Model();
        this.view = new View(GAME_TITLE, WINDOW_WIDTH, WINDOW_HEIGHT);
        this.controller = new Controller(this.model, this.view);

        this.keyManager = KeyManager.getKeyManager();

        // Giving reference of this game to the GlobalManager 
        GlobalManager.setGame(this);

        this.gameState = new GameState();
        this.menuState = new MenuState();
    }

    /**
     * All the model updating logic.
     */
    private void update() {
        this.keyManager.update();

        if (GlobalManager.getState() != null) {
            GlobalManager.getState().update();
        }
    }

    /**
     * All the view drawing logic.
     */
    private void draw() {
        // Buffer strategy to prevent flickering on the screen
        final BufferStrategy bs = this.view.getGameField().getBufferStrategy();

        if (bs == null) {
            this.view.getGameField().createBufferStrategy(BUFFERS_FOR_DOUBLE_BUFFERING_STRATEGY);
            return;
        }

        // Grab the context to draw onto with our "brush"
        final Graphics g = bs.getDrawGraphics();

        // Clear up our screen before drawing something new
        g.clearRect(0, 0, view.getGameField().getWidth(), view.getGameField().getHeight());

        // Actual drawing procedure
        if (GlobalManager.getState() != null) {
            GlobalManager.getState().draw(g);
        }

        // Very important to show and clean resources
        bs.show();
        g.dispose();

    }

    @Override
    public void run() {

         this.initGame();

         double delta = 0;
         long now;
         long lastTime = System.nanoTime();

         // This is our APPLICATION LOOP(or Game in our case)
         // In other words, every state will have to have update() and draw() method
         // so the loop doesn't care in which state our game is
         // running field has to be handled by someone in order to pause the Thread
         while (this.running) {
             now = System.nanoTime();
             delta += (now - lastTime) / TIME_PER_UPDATE;
             lastTime = now;

             if (delta >= 1) {
                 update();
                 draw();
                 delta--;
             }
         }

         stop();
    }

    /**
     * 
     */
    private void initGame() {
        // Adding input handling on the view
        this.view.getFrame().addKeyListener(this.keyManager);

        // The first state by default (I put the dummy menu)
        GlobalManager.setState(this.menuState);
    }

    /**
     * 
     */
    public synchronized void start() {
        if (!this.running) {
            this.running = true;
            this.thread = new Thread(this);
            this.thread.start();
        }
    }

    /**
     * 
     */
    public synchronized void stop() {
        if (this.running) {
            try {
                this.thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * @return model
     */
    public Model getModel() {
        return this.model;
    }

    /**
     * @return view
     */
    public View getView() {
        return this.view;
    }

    /**
     * @return controller
     */
    public Controller getController() {
        return this.controller;
    }

    /**
     * @return @List of @Input
     */
    public List<Input> getInput() {
        return this.keyManager.getList();
    }

}
