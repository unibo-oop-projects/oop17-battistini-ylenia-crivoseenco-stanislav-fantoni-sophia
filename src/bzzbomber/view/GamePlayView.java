package bzzbomber.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.KeyListener;

import javax.swing.JFrame;

import bzzbomber.controller.Controller;
import bzzbomber.game.Game;
import bzzbomber.model.ResetType;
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
    private final JFrame frame;
    private final HudPanel hud;
    private final GameFieldPanel gameFieldPanel;

    /**
     * @param c
     *            controller
     */
    public GamePlayView(final Controller c) {
        final Controller controller = c;

        final GUIFactory guiFactory = new GUIFactoryImpl();
        this.frame = guiFactory.createBasicFrame();
        this.frame.setPreferredSize(new Dimension(Game.WINDOW_WIDTH, Game.WINDOW_HEIGHT));
        this.hud = new HudPanel(controller.getTimer(), controller);
        this.gameFieldPanel = new GameFieldPanel(controller, Game.GAME_FIELD_WIDTH, Game.GAME_FIELD_HEIGHT);

        this.initView();
        this.frame.setResizable(false);
        this.frame.pack();
    }

    private void initView() {
        // HUD
        // final JPanel panelHud = this.hud.getPanel();
        // panelHud.setSize(this.frame.getWidth(), (int) (this.frame.getHeight() *
        // Game.HUD_HEIGHT_PERCENTAGE));
        this.frame.add(hud, BorderLayout.NORTH);

        // Game Field
        this.frame.add(this.gameFieldPanel, BorderLayout.CENTER);
    }

    /* (non-Javadoc)
     * @see bzzbomber.view.GenericView#show()
     */
    @Override
    public void show() {
        this.hud.setVisible(true);
        this.hud.init();
        this.frame.setVisible(true);
    }

    /**
     * 
     */
    public void draw() {
        this.frame.requestFocus(); // This line is very important in order to resume focus on jframe
        if (this.gameFieldPanel != null) {
            this.gameFieldPanel.draw();
        } else {
            System.out.println("GameFieldPanel is null");
        }
    }

    /**
     * @param l key listener
     */
    public void addKeyListener(final KeyListener l) {
        this.frame.addKeyListener(l);
    }

    /**
     * @param rt 
     */
    public void reset(final ResetType rt) {
        if (rt.equals(ResetType.TOTAL)) {
            this.frame.setVisible(false);
        } else if (rt.equals(ResetType.LEVEL_CHANGED)) {
            this.gameFieldPanel.levelChanged();
        }
    }

    /**
     * @return hud panel
     */
    public HudPanel getHudPanel() {
        return this.hud;
    }

    /**
     * 
     */
    public void hide() {
        this.frame.setVisible(false);
    }
}
