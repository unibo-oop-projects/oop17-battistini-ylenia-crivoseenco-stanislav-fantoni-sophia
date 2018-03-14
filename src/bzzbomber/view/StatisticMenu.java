/**
 * 
 */

	
package bzzbomber.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.TextArea;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import bzzbomber.model.TopTenScore;
import bzzbomber.model.TopTenScoreInterface;

public class StatisticMenu extends JFrame {

	    /**
	     * 
	     */
    private static final long serialVersionUID = 1L;

    public StatisticMenu(){
        this.setSize(500, 300);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.getContentPane().setLayout(new BorderLayout());
        
        
        final TopTenScoreInterface tts = new TopTenScore();
        
        // Pannello centrale
        final JPanel center = new JPanel(new FlowLayout());
	        
        // Pannello sud, ossia in basso
        final JPanel south = new JPanel(new FlowLayout());
        final JButton readFF = new JButton("READ FROM FILE");
        south.add(readFF);
        
        this.getContentPane().add(BorderLayout.SOUTH,south);

        final TextArea ta = new TextArea();
        center.add(ta);

        readFF.addActionListener(e -> {
            tts.readFromFile("testReadWrite.txt");
            ta.setText(tts.getScores().toString());
        });
                
        this.getContentPane().add(BorderLayout.CENTER,center);
        this.setVisible(true);
    }   

    public static void main(String[] args) {
    	new StatisticMenu();
    }
}

