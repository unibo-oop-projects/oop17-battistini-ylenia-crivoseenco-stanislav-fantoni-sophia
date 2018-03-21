package bzzbomber.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import bzzbomber.game.Game;
import bzzbomber.model.CollectionAvatar;
import bzzbomber.view.utilities.MenuFactory;

/**
 * This class create a @JFrame with the component to select an @AvatarCard. The
 * instance of this class can be use to replace the generic frame of menu.
 * 
 * @author enrico gnagnarella
 * 
 */

public class SelectAvatarMenu extends JFrame {

    private static final long serialVersionUID = 1054676335389034713L;

    private static final int HEIGHTIMAGEBOTTOM = 80;
    private static final int WIDTHIMAGEBOTTOM = 120;
    private static final String FONT_FAMILY = "Char BB";
    private static final Font MEDIUM_FONT = new Font(FONT_FAMILY, Font.PLAIN, 24);
    private static final Color VIOLET_BOMBERMAN_COLOR = new Color(105, 93, 179);

    private CollectionAvatar menu = new CollectionAvatar();
    private JButton buttonAvatar;
    private JLabel labelAvatar;
    private JButton jbLeft;
    private JButton jbRight;
    private MenuFactory factory = new MenuFactory();

    /**
     * This is the constructor of SelectAvatarMenu.
     * 
     * @param widthet
     *                  The width of the game's frame.
     * @param heightet
     *                  The height of the game'frame.
     */
  /// TODO: capire se come vanno gestite le dimensioni
    public SelectAvatarMenu() {
    	this.setSize(Game.WINDOW_WIDTH, Game.WINDOW_HEIGHT);
        //this.setSize(widthet, heightet);
        this.setResizable(false);

        JPanel panelLeftRow = new JPanel(new BorderLayout());
        this.jbLeft = factory.createImageButton("res/frecciasx.png", WIDTHIMAGEBOTTOM, HEIGHTIMAGEBOTTOM);
        panelLeftRow.add(jbLeft, BorderLayout.CENTER);

        JPanel panelRightRow = new JPanel(new BorderLayout());
        this.jbRight = factory.createImageButton("res/frecciadx.png", WIDTHIMAGEBOTTOM, HEIGHTIMAGEBOTTOM);
        panelRightRow.add(jbRight, BorderLayout.CENTER);

        JPanel panelTitle = new JPanel();
        JLabel labelTitle = new JLabel("SELECT AVATAR");
        panelTitle.add(labelTitle, BorderLayout.CENTER);
        labelTitle.setFont(new Font("Marker Felt", Font.PLAIN, 48));
        labelTitle.setForeground(VIOLET_BOMBERMAN_COLOR);

        JPanel panelAvatar = new JPanel();
        panelAvatar.setLayout(new BorderLayout());
        this.buttonAvatar = new JButton();
        panelAvatar.add(this.buttonAvatar, BorderLayout.CENTER);

        final JPanel panelLabel = new JPanel();
        panelLabel.setLayout(new BorderLayout());
        this.labelAvatar = new JLabel();
        panelLabel.add(labelAvatar);

        this.add(panelLeftRow, BorderLayout.WEST);
        this.add(panelTitle, BorderLayout.NORTH);
        this.add(panelAvatar, BorderLayout.CENTER);
        this.add(panelLabel, BorderLayout.SOUTH);
        this.add(panelRightRow, BorderLayout.EAST);

        this.updateGraphic();

        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // qui ci sono gli action listener
        this.jbRight.addActionListener(e -> {
            this.menu.slideRight();
            System.out.println(this.menu.getIndex());
            this.updateGraphic();
        });

        this.jbLeft.addActionListener(e -> {
            this.menu.slideLeft();
            System.out.println(this.menu.getIndex());
            this.updateGraphic();
        });

        this.buttonAvatar.addActionListener(e -> {
            /// TODO: creare l'inizio gioco
        });

    }


	private void updateGraphic() {
        this.buttonAvatar.setIcon(this.menu.getActualIcon());
        this.buttonAvatar.setBorderPainted(false);
        this.buttonAvatar.setOpaque(true);
        this.buttonAvatar.setContentAreaFilled(false);
        this.labelAvatar.setText(this.menu.getActualText());
        this.labelAvatar.setFont(MEDIUM_FONT);
        this.labelAvatar.setForeground(VIOLET_BOMBERMAN_COLOR);
        this.labelAvatar.setHorizontalAlignment(JLabel.CENTER);

    }

}
