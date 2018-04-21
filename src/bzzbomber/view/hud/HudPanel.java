/**
 * 
 */
package bzzbomber.view.hud;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

import bzzbomber.controller.Controller;
import bzzbomber.model.Timer;
import bzzbomber.model.TimerEvent;
import bzzbomber.model.TimerEventListener;
import bzzbomber.model.entities.BzzBomber;

/**
 * @author Sophia Fantoni
 *
 */
public class HudPanel extends JPanel implements ActionListener, TimerEventListener {

    /**
     * 
     */
    private static final long serialVersionUID = -4057157155188288825L;

    private final Controller controller;

    private final JButton pause;
    private final JLabel timerSquare;
    private final JLabel monsterSquare;
    private final List<JLabel> heartSquare;
    private JOptionPane option;
    private JDialog dialog;

    private final Timer timer;
    private final ImageIcon heartIcon;
    private final Box center;

    public HudPanel(final Timer c, final Controller controller) {
        /* SET IMAGE */
        super();
        this.setLayout(new BorderLayout());
        this.setBackground(Color.cyan);
        this.controller = controller;
        this.timer = c;

        this.timerSquare = new JLabel();
        this.timerSquare.setText("        " + c.getValue() + "s left    ");
        this.pause = new JButton();
        this.heartSquare = new ArrayList<>();

        this.monsterSquare = new JLabel("\t   Mostri uccisi: " + this.controller.getBomber().getEnemyKilled() + "/"
                + Controller.NUM_INSECT_TOT + "\t   ");

        final ImageIcon pauseIcon;
        // final ImageIcon heartIcon;
        final ImageIcon monsterIcon;

        pauseIcon = new ImageIcon("res/hud/pausa.png");
        heartIcon = new ImageIcon("res/hud/heart.png");
        monsterIcon = new ImageIcon("res/hud/insect-icon.png");

        pause.setIcon(pauseIcon);
        monsterSquare.setIcon(monsterIcon);

        for (int i = 0; i < Controller.NUM_LIFE_TOT; i++) {
            heartSquare.add(new JLabel());
            heartSquare.get(i).setIcon(heartIcon);
        }
        pause.setEnabled(true);

        final Box right = new Box(BoxLayout.X_AXIS);
        final JPanel panel = new JPanel();
        panel.setBackground(Color.cyan);

        this.center = new Box(BoxLayout.X_AXIS);
        this.center.add(panel);
        for (final JLabel l : heartSquare) {
            center.add(l);
        }
        this.center.add(panel);
        this.center.add(this.timerSquare, BorderLayout.EAST);

        right.add(this.monsterSquare, BorderLayout.EAST);
        right.add(panel);
        right.add(this.pause, BorderLayout.WEST);
        right.add(panel);

        this.add(center, BorderLayout.CENTER);
        this.add(right, BorderLayout.EAST);

        pause.addActionListener(this);
        timer.addListener(this);
        this.setVisible(false);
    }

    @Override
    public void counterChanged(final TimerEvent ev) {
        SwingUtilities.invokeLater(() -> {
            timerSquare.setText("        " + ev.getValue() + "s left    ");
        });
        if (this.timer.getValue() == 0) {
            this.controller.setGameLose(true);
            System.out.println("-->Il tempo è finito per questo hai perso");
        }
    }

    @Override
    public void lifeChanged(final int numLife) {
        SwingUtilities.invokeLater(() -> {
            if (numLife != 0) {
                this.center.remove(heartSquare.get(heartSquare.size() - 1));
                heartSquare.remove(heartSquare.size() - 1);
                this.repaint();
            } else if (numLife == 0) {
                this.controller.setGameLose(true);
                System.out.println("-->Hai finito le vite, per questo hai perso");
            }
        });
    }

    @Override
    public void monsterChanged(final BzzBomber hero) {
        monsterSquare.setText("Mostri uccisi: " + hero.getEnemyKilled() + "/" + Controller.NUM_INSECT_TOT + "\t   ");
        if (hero.getEnemyKilled() == Controller.NUM_INSECT_TOT - 4) { /* sara' da togliere il -4 */
            this.controller.setDoorVisible();
        }
    }

    @Override
    public void actionPerformed(final ActionEvent ev) {
        int choose;
        final Object src = ev.getSource();
        if (src.equals(this.pause)) {
            this.controller.setGamePause(true);
            this.option = new JOptionPane("Il gioco è in pausa. Vuoi continuare a giocare?",
                    JOptionPane.QUESTION_MESSAGE, JOptionPane.YES_NO_OPTION);
            this.dialog = option.createDialog(this, "PAUSA");
            this.dialog.setLocationRelativeTo(null);
            this.dialog.setVisible(true);
            choose = (Integer) (option.getValue());
            if (choose == JOptionPane.NO_OPTION) {
                System.out.println("Bye bye, partita terminata dopo PAUSA");
                System.exit(-1);
            } else if (choose == JOptionPane.YES_OPTION) {
                this.controller.setGamePause(false);
                this.init();
            }
        }
    }

    /**
     * This methods is called to start the Timer.
     */
    public void init() {
        pause.setEnabled(true);
    }

    public void showDialogLoose() {
        this.pause.setEnabled(false);
        this.option = new JOptionPane("La partita è terminata. Hai perso! \n Vuoi ricominciare una nuova partita?",
                JOptionPane.QUESTION_MESSAGE, JOptionPane.YES_NO_OPTION);
        this.dialog = option.createDialog(this, "LOOSER");
        this.dialog.setLocationRelativeTo(null);
        this.dialog.setVisible(true);
        this.dialog.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        if (option.getValue() == null) {
            System.exit(-1);
        } else if ((int) option.getValue() == JOptionPane.NO_OPTION) {
            System.out.println("Bye bye, partita terminata");
            System.exit(-1); /* DA CONTROLLARE */
        } else if ((int) option.getValue() == JOptionPane.YES_OPTION) {
            this.dialog.setVisible(false);
            restart();
        }
    }

    private void restart() {
        this.controller.setGameRelaunch(true);
        this.controller.reset();
        this.controller.startFromMainView();
        this.timer.setSecond(Controller.NUM_SEC_INIT);
        System.out.println("Timer is" + timer.getValue());
        this.controller.setGamePause(false);
        this.pause.setEnabled(true);
        for (int i = 0; i < Controller.NUM_LIFE_TOT; i++) {
            heartSquare.add(new JLabel());
            heartSquare.get(i).setIcon(heartIcon);
        }
    }

    public void setAvatarIcon(final ImageIcon avatarIcon) {
        final JLabel iconAvatar = new JLabel();
        final Image imageScaled = avatarIcon.getImage().getScaledInstance((int) (avatarIcon.getIconWidth() * 0.2),
                (int) (avatarIcon.getIconHeight() * 0.2), Image.SCALE_DEFAULT);
        final ImageIcon imageIconScaled = new ImageIcon(imageScaled);
        iconAvatar.setIcon(imageIconScaled);
        iconAvatar.setBackground(Color.WHITE);
        final JPanel panel = new JPanel();
        panel.add(iconAvatar);
        this.add(panel, BorderLayout.WEST);
    }
}
