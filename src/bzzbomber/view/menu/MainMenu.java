package bzzbomber.view.menu;

import java.awt.*;
import javax.swing.*;

import bzzbomber.view.utilities.MenuFactory;

public final class MainMenu {

    /**
     * this class implements a welcome menu this class extends MenuFactory.
     * 
     * @author battistini ylenia
     */

    private static final int WIDHTIMAGEBOTTON = 90;
    private static final int HEIGHTIMAGEBOTTON = 70;
    private static final int TOP = 5;
    private static final int POSITION = 290;
    private static final int DISTANCE = 25;
    private static final int RIGHT = 250;
    private static final int LEFT = 30;
    private static final int BOTTOM = 5;
    private static final int RIGHTPANE = 230;
    
    private final Color color = Color.lightGray;
    private MenuFactory menu = new MenuFactory();

    public MainMenu() {

        final Font buttonfont = new Font("Candy Round BTN Lt", Font.BOLD, 30);

        /*
         * Using a MenuFactory method create a new basic frame.
         */
        JFrame frame = new JFrame();
        frame = menu.createBasicFrame();
        frame.setLayout(new BorderLayout());

        /*
         * Create a button with MenuFactory method and set our property.
         */
        JButton start = new JButton();
        start = menu.createImageButton("res/Images/startfinal.png", WIDHTIMAGEBOTTON, HEIGHTIMAGEBOTTON);
        start.setText("START GAME");
        start.setForeground(Color.BLUE);
        start.setBackground(Color.WHITE);
        start.setFont(buttonfont);
        JButton besttenranking = new JButton();
        besttenranking = menu.createImageButton("res/Images/stella.png", WIDHTIMAGEBOTTON, HEIGHTIMAGEBOTTON);
        besttenranking.setText("BEST SCORES");
        besttenranking.setForeground(Color.BLUE);
        besttenranking.setBackground(Color.WHITE);
        besttenranking.setFont(buttonfont);
        JButton preferences = new JButton();
        preferences = menu.createImageButton("res/Images/preferencesfinal.png", WIDHTIMAGEBOTTON, HEIGHTIMAGEBOTTON);
        preferences.setText("PREFERENCES");
        preferences.setForeground(Color.BLUE);
        preferences.setBackground(Color.WHITE);
        preferences.setFont(buttonfont);
        JButton selectavatar = new JButton();
        selectavatar = menu.createImageButton("res/Images/avatar.png", WIDHTIMAGEBOTTON, HEIGHTIMAGEBOTTON);
        selectavatar.setText("SELECT AVATAR");
        selectavatar.setForeground(Color.BLUE);
        selectavatar.setBackground(Color.WHITE);
        selectavatar.setFont(buttonfont);
        JButton information = new JButton();
        information = menu.createImageButton("res/Images/infofinal.png", WIDHTIMAGEBOTTON, HEIGHTIMAGEBOTTON);
        information.setText("INFORMATIONS");
        information.setForeground(Color.BLUE);
        information.setBackground(Color.WHITE);
        information.setFont(buttonfont);

        /*
         * Create a new JPanel and set panel's background. Add to Panel all create
         * button.
         */
        final JPanel pannello = new JPanel(new GridBagLayout());
        pannello.setBackground(Color.lightGray);
        final GridBagConstraints constant = new GridBagConstraints();
        constant.gridy = 0;
        constant.insets = new Insets(TOP, LEFT, BOTTOM, RIGHTPANE);
        constant.fill = GridBagConstraints.HORIZONTAL;
        pannello.add(start, constant);
        constant.gridy++;
        pannello.add(besttenranking, constant);
        constant.gridy++;
        pannello.add(preferences, constant);
        constant.gridy++;
        pannello.add(selectavatar, constant);
        constant.gridy++;
        pannello.add(information, constant);

        /*
         * Create a new Jpanel and add it the Panel create before.
         */
        final JPanel pane = new JPanel(new FlowLayout());
        pane.add(pannello, FlowLayout.LEFT);
        pane.setBackground(Color.lightGray);

        /*
         * Create another panel for the title.
         */
        JPanel panel = new JPanel(new GridBagLayout());
        panel = menu.createTitleButton("res/Images/BzzBomberman.png", TOP, POSITION, DISTANCE, RIGHT, color);

        final ImgPanel imagepane = new ImgPanel("res/Images/Bomberman.png");
        imagepane.setBackground(Color.lightGray);

        /*
         * Add to frame all components created. Also set frame's property.
         */
        frame.getContentPane().add(panel, BorderLayout.NORTH);
        frame.getContentPane().add(pane, BorderLayout.WEST);
        frame.getContentPane().add(imagepane, BorderLayout.CENTER);
        frame.pack();

        frame.setVisible(true);

    }

}
