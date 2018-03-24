package bzzbomber.view.menu;

import bzzbomber.controller.Controller;
import bzzbomber.view.utilities.MenuFactory;
import bzzbomber.view.utilities.MenuObserver;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.xml.stream.events.StartDocument;


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;


import bzzbomber.view.utilities.MenuFactory;



/**
 * Class for a welcome menu that extends @Menu .
 * 
 * @author Ylenia Battistini
 *
 */
public final class MainMenu implements Menu {

    private static final long serialVersionUID = 127333912;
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
    private final MenuManager manager;
    private final JFrame frame;

    
    
    
    /**
     * Constructor for @MainMenu.
     * 
     * @param manager
     *            The menu manager.
     */
    public MainMenu(final MenuManager manager) {

        this.manager = manager;
        final MenuFactory menufactory = new MenuFactory();

        /**
         * Using a MenuFactory method create a new basic frame.
         */
        this.frame = menufactory.createBasicFrame();
        frame.setLayout(new BorderLayout());

        /**
         * Create a button with MenuFactory method and set our property.
         */
        JButton start = menufactory.createButton("START GAME", "res/Images/startfinal.png", WIDHTIMAGEBOTTON,
                HEIGHTIMAGEBOTTON);
        JButton besttenranking = menufactory.createButton("BEST SCORES", "res/Images/stella.png", WIDHTIMAGEBOTTON,
                HEIGHTIMAGEBOTTON);
        JButton preferences = menufactory.createButton("PREFERENCES", "res/Images/preferencesfinal.png",
                WIDHTIMAGEBOTTON, HEIGHTIMAGEBOTTON);
        JButton information = menufactory.createButton("INFORMATIONS", "res/Images/infofinal.png", WIDHTIMAGEBOTTON,
                HEIGHTIMAGEBOTTON);

        /**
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
        pannello.add(information, constant);

        /**
         * Create a new Jpanel and add it the Panel create before.
         */
        final JPanel pane = new JPanel(new FlowLayout());
        pane.add(pannello, FlowLayout.LEFT);
        pane.setBackground(Color.lightGray);

        /**
         * Create another panel for the title.
         */
        JPanel panel = new JPanel(new GridBagLayout());
        panel = menufactory.createTitleButton("res/Images/BzzBomberman.png", TOP, POSITION, DISTANCE, RIGHT, color);

        final ImgPanel imagepane = new ImgPanel("res/Images/Bomberman.png");
        imagepane.setBackground(Color.lightGray);

        start.addActionListener(e -> {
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
        this.frame.getContentPane().add(pane, BorderLayout.WEST);
        this.frame.getContentPane().add(imagepane, BorderLayout.CENTER);
        this.frame.pack();
>>>>>>> master

  }

    @Override
    public void show() {
        this.frame.setVisible(true);
        System.out.println("Show MainMenu...");
    }
}
