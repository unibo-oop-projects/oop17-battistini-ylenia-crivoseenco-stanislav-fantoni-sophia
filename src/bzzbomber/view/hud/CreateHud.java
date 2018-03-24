/**
 * 
 */
package bzzbomber.view.hud;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

import javax.management.monitor.MonitorSettingException;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import com.sun.org.apache.xerces.internal.util.SynchronizedSymbolTable;
import com.sun.xml.internal.fastinfoset.algorithm.HexadecimalEncodingAlgorithm;

import bzzbomber.game.Game;
import bzzbomber.model.Timer;
import bzzbomber.view.Menu;
import bzzbomber.view.PauseMenu;

/**
 * @author Sophia Fantoni
 *
 */
public class CreateHud extends JPanel {

    /**
     * 
     */
    private static final long serialVersionUID = 7210042592716551311L;
    private static final int NUM_SEC_INIT = 100;
    private final Dimension sizeScreen = Toolkit.getDefaultToolkit().getScreenSize();

   // private int monsterDead = 0;
    private final Hud hud = new Hud(CreateHud.NUM_SEC_INIT);


    private final JFrame f = new JFrame("Prova"); /* dopo non servirà */
    private final JPanel p = new JPanel(); /* dopo non servirà */

    private final ImageIcon heart1 = new ImageIcon("res/hud/heart.png");
    private final List<JLabel> heartSquare = new ArrayList<>();

    private final ImageIcon pauseIcon = new ImageIcon("res/hud/pausa.png");
    private final JButton pause = new JButton();

    private final JLabel timeSquare = new JLabel();
    private final Timer clock = new Timer(CreateHud.NUM_SEC_INIT);

    private final ImageIcon monsterIcon = new ImageIcon("res/hud/insect-icon.png");
    private final JLabel monsterSquare = new JLabel("Mostri uccisi: " + Integer.valueOf(hud.getMonsterDied()) + "/" + Integer.valueOf(hud.getNumMonster()));

    private final ImageIcon playIcon = new ImageIcon("res/hud/play.png");
    private final JButton play = new JButton();

    /***
     * 
     */
    public CreateHud() {

        this.setOpaque(true);
        this.setBackground(new Color(0, 250, 0));

       // this.setSize((int) (this.sizeScreen.getWidth() * 0.1), (int) (this.sizeScreen.getHeight() * 0.2));
        f.setSize(Game.WINDOW_WIDTH, Game.WINDOW_HEIGHT);
        this.setSize(Game.WINDOW_WIDTH, (int)(Game.WINDOW_HEIGHT*0.2));

        pause.setIcon(pauseIcon);
        pause.addActionListener(e -> {
           // clock.stop();
            play.setEnabled(true);
            pause.setEnabled(false);
             new PauseMenu(f);
            new Menu(f, "Pause Menu");
            // JOptionPane.showMessageDialog(f, "Your game is in pause, click the button to
            // return play");
        });

        play.setIcon(playIcon);
        play.setEnabled(false);
        play.addActionListener(e -> {
            //clock.returnPlay(timeSquare);
            pause.setEnabled(true);
            play.setEnabled(false);
        });

        monsterSquare.setIcon(monsterIcon);

        for (int i = 0; i < 3; i++) {
            heartSquare.add(new JLabel());
            heartSquare.get(i).setIcon(heart1);
        }

        for (final JLabel l : heartSquare) {
            this.add(l, BorderLayout.WEST);
        }
        f.add(this, BorderLayout.NORTH);
        f.add(p, BorderLayout.SOUTH);/* non serve */
        this.add(new JLabel(" "));
        this.add(timeSquare, BorderLayout.WEST);
        this.add(monsterSquare);
        this.add(pause, BorderLayout.EAST);
        this.add(play);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    /* dopo dovrò fare metodo che aggiorna la grafica */
    /*
    public void addMonsterDied() {
       
        if (hud.isWinner()) {
             salta fuori l afinestra WIINN 
        }
    }

    public void lostHeart() {
        heartSquare.remove(heartSquare.size() - 1);
    }

    public void addHeart() { VEDIAMO PERCHE' FORSE METTO SOLO IN UN SECONDO MOMENTO
        heartSquare.add(new JLabel());
        heartSquare.get(heartSquare.size() - 1).setIcon(heart1);
    }

     */
    public class HudManage extends Thread {

        private boolean stop;
        private int seconds;

        public HudManage() {
            this.stop = false;
        }

        @Override
        public void run() {
            while (!stop) {
                try {
                    SwingUtilities.invokeAndWait(new Runnable() {
                        public void run() {
                            CreateHud.this.timeSquare.setText(" " + Integer.toString(seconds) + "s  left   ");
                        }
                    });
                } catch (InvocationTargetException e) {
                    e.printStackTrace();
                } catch (InterruptedException e1) {
                    e1.printStackTrace();
                }

                if (seconds == -1) {
                    stopped();
                    /* manderà un segnale all'osservatore per dire LOOSER */
                }
                ///TODO: la sleep on ci sarà perchè il controller decide quanto spesso aggiornare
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
         */
        public void rePlay() {
            //setSeconds(seconds);
            this.stop = false;
        }
    }


    public static void main(final String[] args) {
        new CreateHud();
    }
}
