
package bzzbomber.game;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.util.concurrent.TimeUnit;

import bzzbomber.controller.Controller;
import bzzbomber.model.Entity;
import bzzbomber.model.Map;
import bzzbomber.model.Model;
import bzzbomber.model.StateManagerImpl;
import bzzbomber.view.Tile;
import bzzbomber.view.TileImpl;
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
    private Model model;
    private View view;
    private Controller controller;

    // Game states
    private StateManagerImpl gameStateManager;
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
    }

    /**
     * 
     */
    private void render() {
        // All the view drawing logic
        // Buffer strategy to prevent flickering on the screen
        bs = this.view.getGameField().getBufferStrategy();
        if (bs == null) {
            this.view.getGameField().createBufferStrategy(BUFFERS_FOR_DOUBLE_BUFFERING_STRATEGY);
            return;
        }

        // Grab the context to draw onto with our "brush"
        g = bs.getDrawGraphics();

        // Clear up our screen before drawing something new
        g.clearRect(0, 0, view.getGameField().getWidth(), view.getGameField().getHeight());

        // Prepare images to draw
        final Map gameMap = model.getGameMap();

        // Actual drawing procedure
        g.setColor(Color.BLACK);
        for (int y = 0; y < gameMap.getRows(); y++) {
            for (int x = 0; x < gameMap.getColumns(); x++) {
                Entity en = gameMap.getMap()[y][x];
                Tile tile = en.getTile();
                g.drawImage(tile.getImage(), x * TileImpl.WIDTH, y * TileImpl.HEIGHT, TileImpl.WIDTH, TileImpl.HEIGHT, null);
            }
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
        this.model = new Model();
        this.view = new View(GAME_TITLE, WINDOW_WIDTH, WINDOW_HEIGHT);
        this.controller = new Controller(this.model, this.view);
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
        return model;
    }

    /**
     * @return view
     */
    public View getView() {
        return view;
    }

    /**
     * @return controller
     */
    public Controller getController() {
        return controller;
    }

}
