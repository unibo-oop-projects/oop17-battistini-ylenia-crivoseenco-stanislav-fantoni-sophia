
<<<<<<< HEAD
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class SelectAvatarPopup extends JFrame {

    /**
     * 
     */
    private static final long serialVersionUID = 1054676335389034713L;

    private ImageIcon icon = new ImageIcon("Users/enricognagnarella/Downloads/leftRow.jpeg");
    private JPanel panelLeftRow;
    private JPanel panelRightRow;
    private JPanel panelTitle;
    private JPanel panelAvatar;
    private JButton jbLeft;
    private JButton jbRight;

    public SelectAvatarPopup(final int widthet, final int heightet, final String title) {
        this.setTitle(title);
        this.setSize(widthet, heightet);
        this.setResizable(false);
        this.setIconImage(this.icon.getImage());
        
        this.panelLeftRow = new JPanel();
        this.jbLeft = new JButton("Freccia Sinistra");
        this.jbLeft.setIcon(icon.getImage());
        this.panelLeftRow.setLayout(new BorderLayout());
        this.panelLeftRow.add(jbLeft, BorderLayout.CENTER);
        
        this.panelRightRow = new JPanel();
        this.jbRight = new JButton("Freccia Destra");
        this.jbRight.setIcon(icon);
        this.panelRightRow.setLayout(new BorderLayout());
        this.panelRightRow.add(jbRight, BorderLayout.CENTER);
        
        this.panelTitle = new JPanel();
        JLabel labelTitle = new JLabel("SELECT AVATAR");
        this.panelTitle.add(labelTitle, BorderLayout.CENTER);
        ///labelTitle.setFont(new Font(name, style, size));
        
        

        
        this.add(panelLeftRow, BorderLayout.LINE_START);
        this.add(panelTitle, BorderLayout.NORTH);
        this.add(panelRightRow, BorderLayout.LINE_END);

        
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
<<<<<<< HEAD
=======
=======
package bzzbomber.view;

/**
 *
 */
public class SelectAvatarPopup{
>>>>>>> master
>>>>>>> parent of 0cad4e0... resolution confilct with merge

}
