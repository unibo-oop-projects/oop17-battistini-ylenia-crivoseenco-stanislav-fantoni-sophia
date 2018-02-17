
package bzzbomber.game;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.util.ArrayList;
import java.util.List;

import bzzbomber.controller.Controller;
import bzzbomber.model.Model;
import bzzbomber.model.StateManagerImpl;
import bzzbomber.view.Tile;
import bzzbomber.view.TileImg;
import bzzbomber.view.TileImpl;
import bzzbomber.view.TileType;
import bzzbomber.view.View;

/**
 *
 */
public class Game implements Runnable {

    private static final String GAME_TITLE = "BzzBomberman";
    private static final int WINDOW_WIDTH = 1024;
    private static final int WINDOW_HEIGHT = 640;
    private static final int BUFFERS_FOR_DOUBLE_BUFFERING_STRATEGY = 2;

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

        // Grab the context to draw onto
        g = bs.getDrawGraphics();

        // Prepare images to draw
        Tile wall = new TileImpl(TileImg.WALL.getVal().getSecond(), TileType.NONPASSABLE);
        Tile ground = new TileImpl(TileImg.GROUND.getVal().getSecond(), TileType.NONPASSABLE);
        Tile stone = new TileImpl(TileImg.STONE.getVal().getSecond(), TileType.NONPASSABLE);
        Tile door = new TileImpl(TileImg.DOOR.getVal().getSecond(), TileType.NONPASSABLE);

        List<Tile> tileList = new ArrayList<>();
        tileList.add(wall);
        tileList.add(ground);
        tileList.add(stone);
        tileList.add(door);

        // Actual drawing procedure
        g.setColor(Color.GRAY);
        tileList.stream().forEach(tile -> {
            int index = tileList.indexOf(tile);
            g.drawImage(tile.getImage(), index * TileImpl.WIDTH, 0, TileImpl.WIDTH, TileImpl.HEIGHT, null);
        });

        // Very important to show and clean resources
        bs.show();
        g.dispose();

    }

    @Override
    public void run() {
         this.initGame();

         while (this.running) {
             update();
             render();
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
