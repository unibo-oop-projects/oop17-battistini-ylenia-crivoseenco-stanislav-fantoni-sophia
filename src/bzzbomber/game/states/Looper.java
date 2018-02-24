
package bzzbomber.game.states;

import java.awt.Canvas;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;

/**
 *
 */
public class Looper implements Runnable {

    private static final int FPS = 60;
    private static final double TIME_PER_UPDATE = 1000000000 / FPS; // 10^9 nanosecs in 1 sec
    private static final int BUFFERS_FOR_DOUBLE_BUFFERING_STRATEGY = 2;

    private Thread thread;
    private boolean running;

    private Canvas mainCanvas;
    private State state;

    /**
     * All the model updating logic.
     */
    private void update() {
        if (this.state != null) {
            this.state.update();
        }
    }

    /**
     * All the view drawing logic.
     */
    private void draw() {
        // Buffer strategy to prevent flickering on the screen
        final BufferStrategy bs = this.mainCanvas.getBufferStrategy();

        if (bs == null) {
            this.mainCanvas.createBufferStrategy(BUFFERS_FOR_DOUBLE_BUFFERING_STRATEGY);
            return;
        }

        // Grab the context to draw onto with our "brush"
        final Graphics g = bs.getDrawGraphics();

        // Clear up our screen before drawing something new
        g.clearRect(0, 0, this.mainCanvas.getWidth(), this.mainCanvas.getHeight());

        // Actual drawing procedure
        if (this.state != null) {
            this.state.draw(g);
        }

        // Very important to show and clean resources
        bs.show();
        g.dispose();

    }

    @Override
    public void run() {

         double delta = 0;
         long now;
         long lastTime = System.nanoTime();

         // This is our APPLICATION LOOP(or Game in our case)
         // In other words, every state will have to have update() and draw() method
         // so the loop doesn't care in which state our game is
         // running field has to be handled by someone in order to pause the Thread
         while (this.isRunning()) {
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
    public synchronized void start() {
        if (!this.isRunning()) {
            this.setRunning(true);
            this.thread = new Thread(this);
            this.thread.start();
        }
    }

    /**
     * 
     */
    public synchronized void stop() {
        if (this.isRunning()) {
            try {
                this.thread.join();
                this.setRunning(false);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * @return running state
     */
    public boolean isRunning() {
        return running;
    }

    /**
     * @param running switcher
     */
    public void setRunning(final boolean running) {
        this.running = running;
    }

    /**
     * @return canvas
     */
    public Canvas getMainCanvas() {
        return mainCanvas;
    }

    /**
     * @param mainCanvas canvas
     */
    public void setMainCanvas(final Canvas mainCanvas) {
        this.mainCanvas = mainCanvas;
    }

    /**
     * @return state
     */
    public State getState() {
        return state;
    }

    /**
     * @param state new state
     */
    public void setState(final State state) {
        this.state = state;
    }

}
