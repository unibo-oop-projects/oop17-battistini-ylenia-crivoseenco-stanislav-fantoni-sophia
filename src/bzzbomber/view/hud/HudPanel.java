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

/**
 * @author Sophia Fantoni
 *
 */
public class HudPanel extends JPanel implements ActionListener, TimerEventListener {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4057157155188288825L;
	
	private Controller controller;
	
	private final JButton play;
	private final JButton pause;
	private final JLabel timerSquare;
	private final JLabel monsterSquare;
	private final List<JLabel> heartSquare;
    private JOptionPane option;
    private JDialog dialog;
	
	private final Timer counter;
	private TimerAgent agent;


	public HudPanel(Timer c, Controller controller) {
		/*SET IMAGE*/
		this.setBackground(new Color(0, 255, 0));
		this.controller = controller;

		this.timerSquare = new JLabel();
		this.timerSquare.setText("" + c.getValue());
		this.play = new JButton();
		this.pause = new JButton();
		this.heartSquare = new ArrayList<>();
		/*I valori dovrò andarli a prendere da HeroImpl e */
		this.monsterSquare = new JLabel(
	            "Mostri uccisi: " + Integer.valueOf(0) + "/" + Integer.valueOf(5));

		final ImageIcon playIcon;
		final ImageIcon pauseIcon;
		final ImageIcon heartIcon;
		final ImageIcon monsterIcon;

		playIcon = new ImageIcon("res/hud/play.png");
		pauseIcon = new ImageIcon("res/hud/pausa.png");
		heartIcon = new ImageIcon("res/hud/heart.png");
		monsterIcon = new ImageIcon("res/hud/insect-icon.png");

		play.setIcon(playIcon);
		pause.setIcon(pauseIcon);
		monsterSquare.setIcon(monsterIcon);

		/*NON 3!! leggo da HeroImpl*/
		for (int i = 0; i < 3; i++) {
            heartSquare.add(new JLabel());
            heartSquare.get(i).setIcon(heartIcon);
        }

        for (final JLabel l : heartSquare) {
            this.add(l, BorderLayout.WEST);
        }

        pause.setEnabled(true);
		play.setEnabled(false);

		counter = c;

		Box left = new Box(BoxLayout.X_AXIS);
		left.add(this.timerSquare);
		left.add(new JLabel("   		"));
		left.add(this.monsterSquare);

		final Box center = new Box(BoxLayout.X_AXIS);
		center.add(new JLabel("		"));

		Box right = new Box(BoxLayout.X_AXIS);
		right.add(this.play);
		right.add(this.pause);

		this.add(left, BorderLayout.WEST);
		this.add(center, BorderLayout.CENTER);
		this.add(right, BorderLayout.EAST);

		play.addActionListener(this);
		pause.addActionListener(this);
		counter.addListener(this);
		this.setVisible(false);
	}
	
	@Override
	public void counterChanged(TimerEvent ev) {
		SwingUtilities.invokeLater(() -> {
			timerSquare.setText("" + ev.getValue());
		});
		if (this.counter.getValue()==0) {
			this.timeFinish();
		}
	}


	@Override
	public void actionPerformed(ActionEvent ev) {
		Object src = ev.getSource();
		if (src == play) {
			agent = new TimerAgent(counter);
			agent.start();
			play.setEnabled(false);
			pause.setEnabled(true);
		} else if (src == pause) {
			agent.interrupt();
			JOptionPane.showMessageDialog(this, "Il gioco è in pausa. Vuoi continuare a giocare?", "PAUSA", JOptionPane.QUESTION_MESSAGE);
			play.setEnabled(true);
			pause.setEnabled(false);
			this.controller.setGamePause(true);
		}
	}

	/**
	 * This methods is called to start the Timer
	 */
	public void init() {
		agent = new TimerAgent(counter);
		agent.start();
		play.setEnabled(false);
		pause.setEnabled(true);
	}
	
    /** 
     * This method return the panel to add at main JFrame.
     * @return JPanel
     */
	public JPanel getPanel() {
		return this;
	}

	public void timeFinish() {
		this.play.setEnabled(false);
		this.pause.setEnabled(false);
		JOptionPane.showMessageDialog(this, "HAI PERSO, IL TEMPO E' SCADUTO", "LOOSER", JOptionPane.INFORMATION_MESSAGE);
		this.agent.interrupt();
	}
}
