/**
 * 
 */
package bzzbomber.view.hud;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import bzzbomber.controller.Controller;
import bzzbomber.controller.TimerAgent;
import bzzbomber.model.Timer;
import bzzbomber.model.TimerEvent;
import bzzbomber.model.TimerEventListener;
import bzzbomber.model.entities.Hero;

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
    private TimerAgent agent;

    public HudPanel(final Timer c, final Controller controller) {
        /* SET IMAGE */
        this.setBackground(new Color(0, 255, 0));
        this.controller = controller;

        this.timerSquare = new JLabel();
        this.timerSquare.setText(c.getValue() + "s left");
        this.pause = new JButton();
        this.heartSquare = new ArrayList<>();
        /* I valori dovrò andarli a prendere da HeroImpl e */
        this.monsterSquare = new JLabel("Mostri uccisi: " + Integer.valueOf(0) + "/" + Integer.valueOf(5));

        final ImageIcon pauseIcon;
        final ImageIcon heartIcon;
        final ImageIcon monsterIcon;

        pauseIcon = new ImageIcon("res/hud/pausa.png");
        heartIcon = new ImageIcon("res/hud/heart.png");
        monsterIcon = new ImageIcon("res/hud/insect-icon.png");

        pause.setIcon(pauseIcon);
        monsterSquare.setIcon(monsterIcon);

        /* NON 3!! leggo da HeroImpl */
        for (int i = 0; i < Controller.NUM_LIFE_TOT; i++) {
            heartSquare.add(new JLabel());
            heartSquare.get(i).setIcon(heartIcon);
        }

        for (final JLabel l : heartSquare) {
            this.add(l, BorderLayout.WEST);
        }

        pause.setEnabled(true);

        timer = c;

        final Box left = new Box(BoxLayout.X_AXIS);
        left.add(this.timerSquare);
        left.add(new JLabel("   		"));
        left.add(this.monsterSquare);

        final Box center = new Box(BoxLayout.X_AXIS);
        center.add(new JLabel("		"));

        final Box right = new Box(BoxLayout.X_AXIS);
        right.add(this.pause);

        this.add(left, BorderLayout.WEST);
        this.add(center, BorderLayout.CENTER);
        this.add(right, BorderLayout.EAST);

        pause.addActionListener(this);
        timer.addListener(this);
        this.setVisible(false);
    }

    @Override
    public void counterChanged(TimerEvent ev) {
        SwingUtilities.invokeLater(() -> {
            timerSquare.setText("" + ev.getValue());
        });
        if (this.timer.getValue() == 0) {
            this.timeFinish();
        }
    }

    @Override
    public void lifeChanged(final Hero hero) {
        SwingUtilities.invokeLater(() -> {
            this.remove(heartSquare.get(heartSquare.size() - 1));
            heartSquare.remove(heartSquare.size() - 1);
            if (hero.getRemainingLives() == 0) {
                this.agent.interrupt();
                JOptionPane.showMessageDialog(this, "Il gioco è terminato. HAI PERSO", "LOOSER",
                        JOptionPane.CANCEL_OPTION);
                System.out.println("Hai perso...");
            }
        });
    }

    @Override
    public void monsterChanged(final Hero hero) {
        SwingUtilities.invokeLater(() -> {
            monsterSquare
                    .setText("Mostri uccisi: " + Integer.valueOf(hero.getEnemyKilled() + "/" + Integer.valueOf(5)));
            if (hero.getEnemyKilled() == 5) {
                /* appare la porta */
            	
            }
        });
    }

    @Override
    public void actionPerformed(final ActionEvent ev) {
        int choose;
        Object src = ev.getSource();
        if (src.equals(this.pause)) {
            this.controller.setGamePause(true);
            agent.interrupt();
            this.option = new JOptionPane("Il gioco è in pausa. Vuoi continuare a giocare?",
                    JOptionPane.QUESTION_MESSAGE, JOptionPane.YES_NO_OPTION);
            this.dialog = option.createDialog(this, "PAUSA");
            this.dialog.setLocationRelativeTo(null);
            this.dialog.setVisible(true);
            choose = (Integer) (option.getValue());
            if (choose == JOptionPane.NO_OPTION) {
                System.out.println("Bye bye, partita terminata dopo PAUSA");
                System.exit(1);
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
        agent = new TimerAgent(this.timer);
        agent.start();
        pause.setEnabled(true);
    }

    /**
     * This method return the panel to add at main JFrame.
     * 
     * @return JPanel
     */
    public JPanel getPanel() {
        return this;
    }

    private void timeFinish() {
    	this.agent.interrupt();
    	this.controller.setGamePause(true);
        this.pause.setEnabled(false);
        this.agent.interrupt();
        this.option = new JOptionPane("La partita è terminata. Hai perso! \n Vuoi ricominciare una nuova partita?",
                JOptionPane.QUESTION_MESSAGE, JOptionPane.YES_NO_OPTION);
        this.dialog = option.createDialog(this, "LOOSER");
        this.dialog.setLocationRelativeTo(null);
        this.dialog.setVisible(true);
        int choose = (Integer)(option.getValue());
        if (choose == JOptionPane.NO_OPTION) {
            System.out.println("Bye bye, partita terminata dopo PAUSA");
            System.exit(0);
        } else if (choose == JOptionPane.YES_OPTION) {
        	restart();
        	this.controller.setGameRelaunch(true);
        	this.controller.reset();
        	this.controller.startFromMainView();
        	this.timer.setSecond(Controller.NUM_SEC_INIT);
        	System.out.println("Timer is" + timer.getValue());

        }
    }
    
    private void restart() {
    	this.controller.setGamePause(false);
        this.pause.setEnabled(true);
    }
}
