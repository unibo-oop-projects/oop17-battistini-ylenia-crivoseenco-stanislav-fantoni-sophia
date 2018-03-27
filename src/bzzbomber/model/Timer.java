package bzzbomber.model;

/**
 * 
 * @author Sophia Fantoni
 *
 */
public class Timer {

    private int seconds;

    public Timer(final int seconds) {
        this.seconds = seconds;
    }

    public void decrement() {
        this.seconds--;
    }

    public int getSeconds() {
        return seconds;
    }

    public void setSeconds(final int seconds) {
        this.seconds = seconds;
    }

    public void finished() {
        // andrà a chiamare la view che si occuperò di far apparire la finestra
        // LOOOOOOSE
    }

}
