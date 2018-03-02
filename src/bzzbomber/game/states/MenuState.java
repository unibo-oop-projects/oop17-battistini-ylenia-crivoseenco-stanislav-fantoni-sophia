
package bzzbomber.game.states;

import java.awt.Graphics;

/**
 *
 */
public class MenuState extends State {

    @Override
    public void initState() {

    }

    ///TODO: qui dobbiamo gestire lo start perche non fa parte dei compiti del keymanager. ma di un observer.
    @Override
    public void update() {
        if (GlobalManager.getCurrentGame().getKeyManager().isStartButtonPressed()) {
            GlobalManager.setState(GlobalManager.getCurrentGame().gameState);
        }
        System.out.println("Hello, I'm updating menu state");
    }

    @Override
    public void draw(final Graphics g) {
        g.drawString("Press the P button to start game", 400, 200);
        System.out.println("Hello, I'm drawing menu state");
    }

    @Override
    public void handleInput() {

    }

}
