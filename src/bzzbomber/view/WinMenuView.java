/**
 * 
 */
package bzzbomber.view;

import java.awt.BorderLayout;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import bzzbomber.model.Score;
import bzzbomber.model.TopTenScore;
import bzzbomber.view.menu.StatisticMenuView;
import bzzbomber.view.utilities.MenuFactory;
import bzzbomber.view.utilities.MenuFactoryImpl;

/**
 * @author Sophia Fantoni
 *
 */
public class WinMenuView {

    /**
	 * 
	 */
	private static final long serialVersionUID = -4736127722981470652L;

	private final MenuFactory menuFactory;
	private final JFrame frame;
	private TopTenScore topTenScore;

	public WinMenuView() {
        this.menuFactory = new MenuFactoryImpl();
        this.frame = this.menuFactory.createBasicFrame();
    	this.frame.setSize((int)(this.frame.getWidth()*0.3), (int)(this.frame.getHeight()*0.3));
        
        this.frame.setTitle("WIN");
        JTextField textField = new JTextField("COMPLIMENTI \n Hai VINTO! \n Inserisci il nome e salva il punteggo");
        textField.setEditable(false);
        
        JTextArea textArea = new JTextArea("NickName");
        
        JButton save = menuFactory.createImageButton("res/save.png", (int)(this.frame.getWidth()*0.3), (int)(this.frame.getHeight()*0.2));
        
        this.topTenScore = new TopTenScore();
        this.topTenScore.readFromFile("saveScore.txt");
        
        save.addActionListener(e -> {
        	topTenScore.addScore(new Score(textArea.getText(), 10));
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
        
        JButton back = this.menuFactory.createImageButton("res/return.png", (int)(this.frame.getWidth()*0.3), (int)(this.frame.getHeight()*0.2));
        
        back.addActionListener(e -> {
        	this.frame.setVisible(false);
        	new StatisticMenuView().show();
        });
        
        JPanel panelButton = new JPanel(new BorderLayout());
        
        panelButton.add(back,BorderLayout.EAST);
        panelButton.add(save, BorderLayout.WEST);
        
        textArea.setSize((int)(this.frame.getWidth()*0.3), (int)(this.frame.getHeight()*0.3));
        
        this.frame.add(textField, BorderLayout.NORTH);
        this.frame.add(textArea, BorderLayout.CENTER);
        this.frame.add(panelButton, BorderLayout.SOUTH);
        
        
        

    }
    
    public void show() {
    	this.frame.setLocationRelativeTo(null);
        this.frame.setVisible(true);
    	System.out.println("Show Win Menu...");
    }


    public static void main(final String[] args) {
        new WinMenuView().show();
        
    }
    /**
     * devo decidere se creare una nuova finestra o usare OptionalPane
     */

}
