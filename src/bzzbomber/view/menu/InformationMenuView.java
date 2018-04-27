package bzzbomber.view.menu;

import java.awt.TextArea;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.swing.JFrame;
import javax.swing.JScrollBar;

import bzzbomber.game.Game;
import bzzbomber.view.GenericView;

/***
 * 
 */
public class InformationMenuView implements GenericView {
    private final JFrame frame;
    private final TextArea informationArea;

    /***
     * 
     */
    public InformationMenuView() {
        final GUIFactory menu;
        menu = new GUIFactoryImpl();
        this.frame = menu.createBasicFrame();
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        this.informationArea = new TextArea(" ");
        this.informationArea.setEditable(false);

        this.frame.setSize((int) (Game.WINDOW_WIDTH * 0.5), (int) (Game.WINDOW_HEIGHT * 0.5));
        this.frame.setLocationRelativeTo(null);
        this.frame.add(new JScrollBar());
        this.frame.add(informationArea);
        readRules();
    }

    /**
     * it reads from file the game's rules.
     */
    private void readRules() {
        String s;
        /* legge da file le regole di gioco */
        try (InputStream in = InformationMenuView.class.getResourceAsStream("/GamesRules.txt");
                BufferedReader reader = new BufferedReader(new InputStreamReader(in))) {
            s = reader.readLine();
            while (s != null) {
                informationArea.setText(informationArea.getText() + "\n" + s);
                s = reader.readLine();
            }
        } catch (IOException e) {
            System.out.println("IOException readRules");
            e.printStackTrace();
        }
    }

    /***
     * show information Menu.
     */
    @Override
    public final void show() {
        this.frame.setVisible(true);
    }

}
