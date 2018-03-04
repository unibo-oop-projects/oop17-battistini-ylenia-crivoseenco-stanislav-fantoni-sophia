
package bzzbomber.model;

/**
 *
 */
public class Timer {

    private int seconds;
    private int minutes;

    /**
     * @param s secs
     * @param m mins
     */
    public Timer(final int s, final int m) {
        this.seconds = s;
        this.minutes = m;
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
