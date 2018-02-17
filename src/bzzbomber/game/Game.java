
package bzzbomber.game;

import java.awt.Graphics;
import java.awt.image.BufferStrategy;

import bzzbomber.controller.Controller;
import bzzbomber.model.GameState;
import bzzbomber.model.MenuState;
import bzzbomber.model.Model;
import bzzbomber.model.State;
import bzzbomber.model.StateManager;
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
    private static Model model;
    private static View view;
    private static Controller controller;

    // Game states
    private State gameState;
    private State menuState;
    private boolean running = false;

    // Thread
    private Thread thread;

    // For render purposes
    private BufferStrategy bs;
    private Graphics g;

    /**
     * 
     */
    private void update() {
        // All the model updating logic
        if (StateManager.getState() != null) {
            StateManager.getState().update();
        }
    }

    /**
     * 
     */
    private void render() {
        // All the view drawing logic
        // Buffer strategy to prevent flickering on the screen
        bs = Game.view.getGameField().getBufferStrategy();
        if (bs == null) {
            Game.view.getGameField().createBufferStrategy(BUFFERS_FOR_DOUBLE_BUFFERING_STRATEGY);
            return;
        }

        // Grab the context to draw onto with our "brush"
        g = bs.getDrawGraphics();

        // Clear up our screen before drawing something new
        g.clearRect(0, 0, view.getGameField().getWidth(), view.getGameField().getHeight());

        // Actual drawing procedure

        if (StateManager.getState() != null) {
            StateManager.getState().draw(g);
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

         while (this.running) {
             now = System.nanoTime();
             delta += (now - lastTime) / TIME_PER_UPDATE;

             if (delta >= 1) {
                 update();
                 render();
                 delta--;
             }
         }

         stop();
    }

    /**
     * 
     */
    private void initGame() {
        Game.model = new Model();
        Game.view = new View(GAME_TITLE, WINDOW_WIDTH, WINDOW_HEIGHT);
        Game.controller = new Controller(this.model, this.view);

        this.gameState = new GameState();
        this.menuState = new MenuState();
        StateManager.setState(this.gameState);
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
    public static Model getModel() {
        return model;
    }

    /**
     * @return view
     */
    public static View getView() {
        return view;
    }

    /**
     * @return controller
     */
    public static Controller getController() {
        return controller;
    }

}
