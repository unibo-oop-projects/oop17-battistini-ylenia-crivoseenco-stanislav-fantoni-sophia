package bzzbomber.view;

import java.awt.BorderLayout;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.JPanel;

import bzzbomber.controller.Controller;
import bzzbomber.game.Game;
import bzzbomber.view.gamefield.GameFieldPanel;
import bzzbomber.view.hud.HudPanel;
import bzzbomber.view.menu.GUIFactory;
import bzzbomber.view.menu.GUIFactoryImpl;

/**
 *
 */
public class GamePlayView implements GenericView {

    /**
     * 
     */
    private final Controller controller;
    private final JFrame frame;
    private final GUIFactory guiFactory;
    private final HudPanel hud;
    private final GameFieldPanel gameFieldPanel;

    /**
     * @param c
     *            controller
     */
    public GamePlayView(final Controller c) {
        this.controller = c;

        this.guiFactory = new GUIFactoryImpl();
        this.frame = this.guiFactory.createBasicFrame();
        this.frame.setResizable(false);
        this.hud = new HudPanel(controller.getTimer(), c);
        this.gameFieldPanel = new GameFieldPanel(this.controller, this.frame.getWidth(),
                (int) (this.frame.getHeight() * Game.GAMEFIELD_HEIGHT_PERCENTAGE));

        this.initView();
    }

    private void initView() {
        this.frame.setResizable(false);
        // HUD
        final JPanel panelHud = this.hud.getPanel();
        panelHud.setSize(this.frame.getWidth(), (int) (this.frame.getHeight() * Game.HUD_HEIGHT_PERCENTAGE));
        this.frame.add(panelHud, BorderLayout.NORTH);

        // Game Field
        this.frame.add(this.gameFieldPanel, BorderLayout.CENTER);
    }

    @Override
    public void show() {
        javax.swing.SwingUtilities.invokeLater(() -> {
            this.hud.setVisible(true);
            this.hud.init();
        });
        this.frame.setVisible(true);
    }

    @Override
    public void draw() {
        this.frame.requestFocus(); // This line is very important in order to resume focus on jframe
        if (this.gameFieldPanel != null) {
            this.gameFieldPanel.draw();
        } else {
            System.out.println("GameFieldPanel is null");
        }
    }

    @Override
    public void addKeyListener(final KeyListener l) {
        this.frame.addKeyListener(l);
    }

    /**
     * 
     */
    public void reset() {
        this.frame.setVisible(false);
    }

    /**
     * @return hud panel
     */
    public HudPanel getHudPanel() {
        return this.hud;
    }
}
