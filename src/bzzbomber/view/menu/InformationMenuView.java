
package bzzbomber.view.menu; 

import java.awt.TextArea;
import java.awt.event.KeyListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Objects;

import javax.swing.JFrame;
import javax.swing.JScrollBar;

import bzzbomber.game.Game;
import bzzbomber.view.GenericView;
import bzzbomber.view.utilities.MenuFactory;
import bzzbomber.view.utilities.MenuFactoryImpl;

/***
 * 
 */
public class InformationMenuView implements GenericView {
    private final MenuFactory menu;
    private final JFrame frame;
    private final TextArea informationArea;
    private final File file;

    /***
     * 
     */
    public InformationMenuView() {
        this.menu = new MenuFactoryImpl();
        this.frame = menu.createBasicFrame();
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        this.informationArea = new TextArea(" ");
        this.informationArea.setEditable(false);
        this.file = Objects.requireNonNull(new File("Game'sRules.txt"));

        this.frame.setSize((int) (Game.WINDOW_WIDTH * 0.5), (int) (Game.WINDOW_HEIGHT * 0.5));
        this.frame.setLocationRelativeTo(null);
        this.frame.add(new JScrollBar());
        this.frame.add(informationArea);
        readRules();
    }

    private void readRules() {
        String s;
        /* leggerà da file le regole di gioco */
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            while ((s = reader.readLine()) != null) {
                informationArea.setText(informationArea.getText() + "\n" + s);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /***
     * 
     */
    @Override
    public final void show() {
        System.out.println("Show InformationMenu");
        this.frame.setVisible(true);
    }

    @Override
    public void draw() {
        // It's an optional method, can be used if needed
    }

    @Override
    public void addKeyListener(final KeyListener l) {
        // It's an optional method, can be used if needed
    }

}
