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
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import bzzbomber.controller.TimerAgent;
import bzzbomber.model.Timer;
import bzzbomber.model.TimerEvent;
import bzzbomber.model.TimerEventListener;

/**
 * @author Sophia Fantoni
 *
 */
public class TimerGUI extends JPanel implements ActionListener, TimerEventListener {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4057157155188288825L;
	
	private final JButton play;
	private final JButton stop;
	private final JLabel timerSquare;
	private final JLabel monsterSquare;
	private final List<JLabel> heartSquare;
	
	private final Timer counter;
	private TimerAgent agent;


	public TimerGUI(Timer c) {
		/*SET IMAGE*/
		this.setBackground(new Color(0, 255, 0));

		this.timerSquare = new JLabel();
		this.timerSquare.setText("" + c.getValue());
		this.play = new JButton();
		this.stop = new JButton();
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
		stop.setIcon(pauseIcon);
		monsterSquare.setIcon(monsterIcon);

		/*NON 3!! leggo da HeroImpl*/
		for (int i = 0; i < 3; i++) {
            heartSquare.add(new JLabel());
            heartSquare.get(i).setIcon(heartIcon);
        }

        for (final JLabel l : heartSquare) {
            this.add(l, BorderLayout.WEST);
        }

		stop.setEnabled(true);
		play.setEnabled(false);

		counter = c;

		Box left = new Box(BoxLayout.X_AXIS);
		left.add(this.timerSquare);
		left.add(new JLabel("   		"));
		left.add(this.monsterSquare);

		Box center = new Box(BoxLayout.X_AXIS);
		center.add(new JLabel("		"));

		Box right = new Box(BoxLayout.X_AXIS);
		right.add(this.play);
		right.add(this.stop);

		this.add(left, BorderLayout.WEST);
		this.add(center, BorderLayout.CENTER);
		this.add(right, BorderLayout.EAST);

		play.addActionListener(this);
		stop.addActionListener(this);
		counter.addListener(this);
		this.setVisible(false);
	}
	
	@Override
	public void counterChanged(TimerEvent ev) {
		SwingUtilities.invokeLater(() -> {
			timerSquare.setText("" + ev.getValue());
		});
	}


	@Override
	public void actionPerformed(ActionEvent ev) {
		Object src = ev.getSource();
		if (src == play) {
			agent = new TimerAgent(counter);
			agent.start();
			play.setEnabled(false);
			stop.setEnabled(true);
		} else if (src == stop) {
			agent.interrupt();
			play.setEnabled(true);
			stop.setEnabled(false);
		}
	}

	/**
	 * This methods is called to start the Timer
	 */
	public void init() {
		agent = new TimerAgent(counter);
		agent.start();
		play.setEnabled(false);
		stop.setEnabled(true);
	}
	
    /** 
     * This method return the panel to add at main JFrame.
     * @return JPanel
     */
	public JPanel getPanel() {
		return this;
	}

}
