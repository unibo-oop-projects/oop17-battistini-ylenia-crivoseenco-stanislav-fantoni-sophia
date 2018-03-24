package bzzbomber.view.menu;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import bzzbomber.controller.Controller;
import bzzbomber.game.Game;
import bzzbomber.view.CollectionAvatar;
import bzzbomber.view.utilities.MenuFactory;
import bzzbomber.view.utilities.MenuFactoryImpl;

/**
 * This class create a @JFrame with the component to select an @AvatarCard. The
 * instance of this class can be use to replace the generic frame of menu.
 * 
 * @author enrico gnagnarella
 * 
 */

public class SelectAvatarMenu implements Menu {

    private static final int HEIGHTIMAGEBOTTOM = 80;
    private static final int WIDTHIMAGEBOTTOM = 120;

    private final CollectionAvatar avatar;
    private final Controller controller;
    private final JFrame frame;
    private final MenuFactory factory;
    private final JButton buttonAvatar;
    private final JLabel labelAvatar;
    private final JButton jbLeft;
    private final JButton jbRight;

    /**
     * Constructor for @SelectAvatarMenu .
     * 
     * @param controller
     *            The controller of game.
     */
    /// TODO: capire se come vanno gestite le dimensioni
    public SelectAvatarMenu(final Controller controller) {

        this.controller = controller;
        this.avatar = new CollectionAvatar();
        this.factory = new MenuFactoryImpl();
        this.frame = this.factory.createBasicFrame();

        JPanel panelLeftRow = new JPanel(new BorderLayout());
        this.jbLeft = factory.createImageButton("res/avatar/frecciasx.png", WIDTHIMAGEBOTTOM, HEIGHTIMAGEBOTTOM);
        panelLeftRow.add(jbLeft, BorderLayout.CENTER);

        JPanel panelRightRow = new JPanel(new BorderLayout());
        this.jbRight = factory.createImageButton("res/avatar/frecciadx.png", WIDTHIMAGEBOTTOM, HEIGHTIMAGEBOTTOM);
        panelRightRow.add(jbRight, BorderLayout.CENTER);

        JPanel panelTitle = new JPanel();
        JLabel labelTitle = new JLabel("SELECT AVATAR");
        panelTitle.add(labelTitle, BorderLayout.CENTER);
        labelTitle.setFont(MenuFactoryImpl.BUTTON_FONT);
        labelTitle.setForeground(MenuFactoryImpl.COLOR_FOREGROUND);

        JPanel panelAvatar = new JPanel();
        panelAvatar.setLayout(new BorderLayout());
        this.buttonAvatar = new JButton();
        panelAvatar.add(this.buttonAvatar, BorderLayout.CENTER);

        final JPanel panelLabel = new JPanel();
        panelLabel.setLayout(new BorderLayout());
        this.labelAvatar = new JLabel();
        panelLabel.add(labelAvatar);

        this.frame.add(panelLeftRow, BorderLayout.WEST);
        this.frame.add(panelTitle, BorderLayout.NORTH);
        this.frame.add(panelAvatar, BorderLayout.CENTER);
        this.frame.add(panelLabel, BorderLayout.SOUTH);
        this.frame.add(panelRightRow, BorderLayout.EAST);

        this.updateGraphic();

        // qui ci sono gli action listener
        this.jbRight.addActionListener(e -> {
            this.avatar.slideRight();
            System.out.println(this.avatar.getIndex());
            this.updateGraphic();
        });

        this.jbLeft.addActionListener(e -> {
            this.avatar.slideLeft();
            System.out.println(this.avatar.getIndex());
            this.updateGraphic();
        });

        this.buttonAvatar.addActionListener(e -> {
        	this.frame.setVisible(false);
            this.controller.start();
        });

    }

    private void updateGraphic() {
        this.buttonAvatar.setIcon(this.avatar.getActualIcon());
        this.buttonAvatar.setBorderPainted(false);
        this.buttonAvatar.setOpaque(true);
        this.buttonAvatar.setContentAreaFilled(false);
        this.labelAvatar.setText(this.avatar.getActualText());
        this.labelAvatar.setFont(MenuFactoryImpl.BUTTON_FONT);
        this.labelAvatar.setForeground(MenuFactoryImpl.COLOR_FOREGROUND);
        this.labelAvatar.setHorizontalAlignment(JLabel.CENTER);

    }

    @Override
    public void show() {
        this.frame.setVisible(true);
        System.out.println("Show SelectAvatarMenu...");
    }

}
