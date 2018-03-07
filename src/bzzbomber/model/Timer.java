
package bzzbomber.model;

/**
 *
 */
public class Timer {

    private int minutes;
    private int seconds;

    /**
     * @param m mins
     * @param s secs
     */
    public Timer(final int m, final int s) {
        this.minutes = m;
        this.seconds = s;
    }

    /**
     * 
     */
    public void subtractSec() {
        if (this.seconds > 0) {
            this.seconds--;
        } else {
            if (this.minutes > 0) {
                this.minutes--;
                this.seconds = 59;
            }
        }
    }

    /**
     * @return secs
     */
    public int getSeconds() {
        return seconds;
    }

    /**
     * @return mins
     */
    public int getMinutes() {
        return minutes;
    }
}
