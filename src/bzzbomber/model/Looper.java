
package bzzbomber.model;

import bzzbomber.controller.Controller;

/**
 *
 */
public class Looper implements Runnable {

    private static final int FPS = 60;
    private static final double TIME_PER_UPDATE = 1000000000 / FPS; // 10^9 nanosecs in 1 sec
    private static final long NANOSECS_IN_ONE_SEC = 1000000000;

    private volatile boolean running;

    private final Controller controller;

    /**
     * @param c controller
     * @param running running
     */
    public Looper(final Controller c, final boolean running) {
        System.out.println("I'm a new Looper");
        this.controller = c;
        this.running = running;
    }

    /**
     * All the model updating logic.
     */
    private void update() {
        if (this.controller != null) {
            this.controller.updateFrame();
        }
    }

    /* (non-Javadoc)
     * @see java.lang.Runnable#run()
     */
    @Override
    public void run() {

        double delta = 0;
        long now;
        long lastTime = System.nanoTime();
        long timer = 0;
        int ticks = 0;

        // This is our APPLICATION LOOP(or Game in our case)
        while (this.isRunning()) {
            now = System.nanoTime();
            delta += (now - lastTime) / TIME_PER_UPDATE;
            timer += now - lastTime;
            lastTime = now;

            if (delta >= 1) {
                update();
                ticks++;
                delta--;
            }

            if (timer >= NANOSECS_IN_ONE_SEC) {
                System.out.println("One sec passed" + ", current FPS:" + ticks);
                ticks = 0;
                timer = 0;
            }
        }
    }

    /**
     * 
     */
    public synchronized void start() {
        if (!this.isRunning()) {
            this.setRunning(true);
        }
    }

    /**
     * 
     */
    public synchronized void stop() {
        if (this.isRunning()) {
            this.setRunning(false);
        }
    }

    /**
     * @return running state
     */
    public boolean isRunning() {
        return running;
    }

    /**
     * @param running
     *            switcher
     */
    private void setRunning(final boolean running) {
        this.running = running;
    }

}