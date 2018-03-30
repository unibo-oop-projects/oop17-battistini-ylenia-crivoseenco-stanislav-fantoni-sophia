
package bzzbomber.model;

import bzzbomber.controller.Controller;

/**
 *
 */
public class Looper implements Runnable {

    private static final int FPS = 60;
    private static final double TIME_PER_UPDATE = 1000000000 / FPS; // 10^9 nanosecs in 1 sec
    private static final long NANOSECS_IN_ONE_SEC = 1000000000;

    private Thread thread;
    private volatile boolean running;

    private final Controller controller;

    /**
     * @param c
     *            controller
     */
    public Looper(final Controller c) {
        this.controller = c;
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
                this.controller.secPassed();
                ticks = 0;
                timer = 0;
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
            this.setRunning(false);
            try {
                this.thread.join();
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
     * @param running
     *            switcher
     */
    public void setRunning(final boolean running) {
        this.running = running;
    }

}
