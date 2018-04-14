/**
 * 
 */
package bzzbomber.view;

import java.awt.BorderLayout;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

import bzzbomber.controller.Controller;
import bzzbomber.model.Score;
import bzzbomber.model.TopTenScore;
import bzzbomber.view.menu.GUIFactory;
import bzzbomber.view.menu.GUIFactoryImpl;
import bzzbomber.view.menu.StatisticMenuView;

/**
 * @author Sophia Fantoni
 *
 */
public class WinMenuView {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4736127722981470652L;

	private Controller controller;
	private final GUIFactory menuFactory;
	private final JFrame frame;
	private TopTenScore topTenScore;

	public WinMenuView(Controller controller) {
		this.controller = controller;

		this.menuFactory = new GUIFactoryImpl();
		this.frame = this.menuFactory.createBasicFrame();
		this.frame.setSize((int) (this.frame.getWidth() * 0.3), (int) (this.frame.getHeight() * 0.3));

		this.frame.setTitle("WIN");
		final JLabel textField = new JLabel("<html>COMPLIMENTI <br/> Hai VINTO! </br> Inserisci il nome e salva il punteggo</html>",
				SwingConstants.CENTER);

		final JPanel panelNickName = new JPanel();
		final JPanel panelButton = new JPanel();
		final JPanel panelText = new JPanel(new BorderLayout(10, 50));

		panelText.add(textField);

		JTextArea textArea = new JTextArea("NickName");
		panelNickName.add(textArea, BorderLayout.CENTER);

		JButton save = menuFactory.createImageButton("res/save.png", (int) (this.frame.getWidth() * 0.3),
				(int) (this.frame.getHeight() * 0.2));

		this.topTenScore = new TopTenScore();
		this.topTenScore.readFromFile("saveScore.txt");

		save.addActionListener(e -> {
			topTenScore.addScore(new Score(textArea.getText(), this.controller.getScore()));
			try {
				this.topTenScore.saveOnFile("saveScore.txt");
			} catch (IllegalStateException e1) {
				e1.printStackTrace();
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			System.out.println(textArea.getText());
			System.out.println(topTenScore);
			save.setEnabled(false);
		});

		JButton back = this.menuFactory.createImageButton("res/return.png", (int) (this.frame.getWidth() * 0.3),
				(int) (this.frame.getHeight() * 0.2));

		back.addActionListener(e -> {
			this.frame.setVisible(false);
			new StatisticMenuView().show();
		});

		panelButton.add(back, BorderLayout.EAST);
		panelButton.add(save, BorderLayout.WEST);

		this.frame.add(panelText, BorderLayout.NORTH);
		this.frame.add(panelNickName, BorderLayout.CENTER);
		this.frame.add(panelButton, BorderLayout.SOUTH);

	}

	public void show() {
		this.frame.setLocationRelativeTo(null);
		this.frame.setVisible(true);
		System.out.println("Show Win Menu...");
	}
}
