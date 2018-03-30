package bzzbomber.view.menu;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import bzzbomber.game.Game;
import bzzbomber.view.utilities.MenuFactory;
import bzzbomber.view.utilities.MenuFactoryImpl;

/**
 * Class for a welcome menu that extends @Menu .
 * 
 * @author Ylenia Battistini
 *
 */
public final class MainMenuView implements GenericView {

    private static final long serialVersionUID = 127333912;
    private static final int TOP = 15;
    private static final int TOPBOTTOM = 5;
    private static final int POSITION = 290;
    private static final int DISTANCE = 25;
    private static final int RIGHT = 250;
    private static final int LEFT = 30;
    private static final int LEFTBOTTOM = 130;
    private static final int BOTTOM = 5;
    private static final int RIGHTPANE = 230;
    private final Color color = Color.cyan;
    private final ViewManager manager;
    private final JFrame frame;
    

    /**
     * Constructor for @MainMenu.
     * 
     * @param manager
     *            The menu manager.
     */
    public MainMenuView(final ViewManager manager) {

        this.manager = manager;
        final MenuFactory menufactory = new MenuFactoryImpl();

        /**
         * Using a MenuFactory method create a new basic frame.
         */
        this.frame = menufactory.createBasicFrame();
        frame.setLayout(new BorderLayout());

        /**
         * Create a button with MenuFactory method and set our property.
         */
        JButton start = menufactory.createButton("START GAME", "res/main/Start.png");
       
        JButton besttenranking = menufactory.createButton("BEST SCORES", "res/main/Star.png");
        JButton preferences = menufactory.createButton("PREFERENCES", "res/main/Preferences.png");
        JButton information = menufactory.createButton("INFORMATIONS", "res/main/Info.png");

        /**
         * Create a new JPanel and set panel's background. Add to Panel all create
         * button.
         */
      
        final JPanel pannello = new JPanel(new GridBagLayout());
        pannello.setBackground(Color.cyan);
        final GridBagConstraints constant = new GridBagConstraints();
        constant.gridy = 0;
        constant.insets = new Insets(TOPBOTTOM, LEFTBOTTOM, BOTTOM, RIGHTPANE);
        constant.fill = GridBagConstraints.HORIZONTAL;
        pannello.add(start, constant);
        constant.gridy++;
        pannello.add(besttenranking, constant);
        constant.gridy++;
        pannello.add(preferences, constant);
        constant.gridy++;
        pannello.add(information, constant);       
       

        /**
         * Create another panel for the title.
         */
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel = menufactory.createTitleButton("res/main/BzzBomberman.png", TOP, POSITION, DISTANCE, RIGHT, color);

        final JPanel imagepane = new JPanel();
        final JLabel lbl = new JLabel();
        ImageIcon imageicon= new ImageIcon("res/main/Bomberman.png");
        final Image scaledImage = imageicon.getImage().getScaledInstance((int)(Game.WINDOW_WIDTH*0.3), (int)(Game.WINDOW_HEIGHT*0.55), Image.SCALE_DEFAULT);
        imageicon.setImage(scaledImage);
        lbl.setIcon(imageicon);
        lbl.setBackground(color);
        imagepane.add(lbl);
        imagepane.setBackground(color);


        start.addActionListener(e -> {
        	this.frame.setVisible(false);
            this.manager.showAvatarMenu();
        });

        besttenranking.addActionListener(e -> {
            this.manager.showStatisticMenu();
        });

        information.addActionListener(e -> {
            this.manager.showInformationMenu();
        });
        /**
         * Add to frame all components created. Also set frame's property.
         */
        this.frame.getContentPane().add(panel, BorderLayout.NORTH);
        this.frame.getContentPane().add(pannello, BorderLayout.WEST);
        this.frame.getContentPane().add(imagepane, BorderLayout.CENTER);


    }

    @Override
    public void show() {
        this.frame.setVisible(true);
        System.out.println("Show MainMenu...");
    }

	@Override
	public void draw() {
		// TODO Auto-generated method stub
		
	}
}