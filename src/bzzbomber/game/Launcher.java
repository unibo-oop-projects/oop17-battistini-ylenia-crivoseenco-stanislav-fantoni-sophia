
package bzzbomber.game;

/**
 *
 */
public final class Launcher {

    private Launcher() {

    }

    /**
     * @param args
     *            The main of the game
     */
    public static void main(final String[] args) {
        // Well, this is where our Application starts
        final Game game = new Game();
        game.start();
    }
}
