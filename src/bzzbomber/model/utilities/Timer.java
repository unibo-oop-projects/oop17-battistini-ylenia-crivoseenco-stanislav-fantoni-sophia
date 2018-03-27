/**
 * 
 */
package bzzbomber.model.utilities;

import java.lang.reflect.InvocationTargetException;

import javax.swing.JLabel;
import javax.swing.SwingUtilities;

/**
 * @author Sophia Fantoni
 *
 *
 */

public class Timer {

    private Clock clocks;

    /**
     * 
     * @param timerSquare
     * @param numSeconds
     */
    public Timer(final JLabel timerSquare, final int numSeconds) {
        clocks = new Clock(timerSquare, numSeconds);
        clocks.start();
        new AgentLimit().start();
    }

    /***
     * 
     */
    public void stop() {

        clocks.stopped();
        System.out.println("Game in pause...");

        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {
                /* chiamo la classe menu' looser */
            }
        });

    }

    /***
     * 
     * @param ts
     */
    public void returnPlay(final JLabel ts) {
        clocks = new Clock(ts, clocks.getSeconds()); /* perdo il collegamento al vecchio OK */
        clocks.start();
    }

    public class AgentLimit extends Thread {

        public void run() {
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            Timer.this.stop();
        }
    }

    public class Clock extends Thread {
        private int seconds;
        private boolean stop;
        private final JLabel timerSquare;

        public Clock(final JLabel timerSquare, final int numSeconds) {
            super();
            this.seconds = numSeconds;
            this.stop = false;
            this.timerSquare = timerSquare;
        }

        @Override
        public void run() {
            while (!stop) {
                try {
                    SwingUtilities.invokeAndWait(new Runnable() {
                        public void run() {
                            timerSquare.setText(" " + Integer.toString(Clock.this.seconds) + "s  left   ");
                        }
                    });
                } catch (InvocationTargetException e) {
                    e.printStackTrace();
                } catch (InterruptedException e1) {
                    e1.printStackTrace();
                }

                seconds -= 1;

                if (seconds == -1) {
                    stopped();
                    /* manderà un segnale all'osservatore per dire LOOSER */
                }

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        /**
         * 
         */
        public void stopped() {
            this.stop = true;
        }

        /**
         * 
         * @return
         */
        public int getSeconds() {
            return this.seconds;
        }

        /**
         * 
         */
        public void rePlay() {
            setSeconds(getSeconds());
            this.stop = false;
        }

        private void setSeconds(final int seconds) {
            this.seconds = seconds;
        }

    }
}
