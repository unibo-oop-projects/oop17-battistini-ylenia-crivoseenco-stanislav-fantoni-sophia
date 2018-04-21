package bzzbomber.view.menu;

import java.awt.event.KeyListener;

import javax.swing.ImageIcon;

import bzzbomber.controller.Controller;
import bzzbomber.view.hud.HudPanel;

/**
 * This is the interface.
 *
 */
public interface ViewManager {

    /**
     *
     */
    void showMainMenu();

    /**
     * 
     * 
     */
    void showGame();

    /**
     * 
     */
    void showStatisticMenu();

    /**
     * 
     */
    void showAvatarMenu();

    /**
     * 
     */
    void showInformationMenu();

    /**
     * 
     */
    void showPreferencesMenu();

    /**
     * 
     */
    void showWinMenu();

    /**
     * @param c
     *            controller
     */
    void setController(Controller c);

    /**
     * @param l
     *            key listener
     */
    void setKeyListenerOnCurrentView(KeyListener l);

    /**
     * 
     */
    void draw();

    /**
     * 
     */
    void reset();

    /**
     * 
     * @return @HudPanel .
     */
    HudPanel getHudPanel();

    /**
     * 
     * @param avatarIcon
     *  The icon of avatar .
     */
    void setAvatarIcon(ImageIcon avatarIcon);
}
