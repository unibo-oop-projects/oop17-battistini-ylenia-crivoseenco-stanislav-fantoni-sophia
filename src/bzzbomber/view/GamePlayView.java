package bzzbomber.view;

import java.awt.BorderLayout;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.JPanel;

import bzzbomber.controller.Controller;
import bzzbomber.model.Timer;
import bzzbomber.view.gamefield.GameFieldPanel;
import bzzbomber.view.hud.HudPanel;
import bzzbomber.view.menu.MenuFactory;
import bzzbomber.view.menu.MenuFactoryImpl;

/**
 *
 */
public class GamePlayView implements GenericView {

    /**
     * 
     */
    private final Controller controller;
    private final JFrame frame;
    private final MenuFactory menu;
    private final HudPanel hud;
    private final GameFieldPanel gameFieldPanel;

    /**
     * @param c controller
     */
    public GamePlayView(final Controller c) {
        this.controller = c;
        this.menu = new MenuFactoryImpl();
        this.frame = this.menu.createBasicFrame();
        this.hud = new HudPanel(controller.getTimer(), c);
        this.gameFieldPanel = new GameFieldPanel(this.controller, this.frame.getWidth(),
                (int) (this.frame.getHeight() * 0.8));

        this.initView();
    }

    private void initView() {
        this.frame.setResizable(false);
        // HUD
        final JPanel panelHud = this.hud.getPanel();
        panelHud.setSize(this.frame.getWidth(), (int) (this.frame.getHeight() * 0.2));
        this.frame.add(panelHud, BorderLayout.NORTH);

        // Game Field
        final JPanel panelGameField = this.gameFieldPanel.getPanel();
        panelGameField.setSize(this.frame.getWidth(), (int) (this.frame.getHeight() * 0.8));
        this.frame.add(panelGameField, BorderLayout.CENTER);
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
        this.frame.requestFocus(); //This line is very important in order to resume focus on jframe
        if (this.gameFieldPanel != null) {
            this.gameFieldPanel.draw();
        }
    }

    @Override
    public void addKeyListener(final KeyListener l) {
        this.frame.addKeyListener(l);
    }
    
    public void reset() {
    	this.frame.setVisible(false);
    }
    
    public HudPanel getHudPanel() {
    	return this.hud;
    }
}