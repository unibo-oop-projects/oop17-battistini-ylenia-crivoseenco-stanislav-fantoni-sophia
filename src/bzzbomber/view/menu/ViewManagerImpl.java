package bzzbomber.view.menu;

import java.awt.event.KeyListener;

import javax.swing.ImageIcon;

import bzzbomber.controller.Controller;
import bzzbomber.view.GamePlayView;
import bzzbomber.view.GenericView;
import bzzbomber.view.WinMenuView;
import bzzbomber.view.hud.HudPanel;

/**
 * Implementations of the Menu Manager. This class has the reference of all the
 * menus except for the stats menu that is created every time new to prevent
 * bugs.
 */
public final class ViewManagerImpl implements ViewManager {

    private Controller controller;
    private final InformationMenuView informationMenu;
    private final PreferencesMenuView preferencesMenu;
    private final MainMenuView mainMenu;
    private StatisticMenuView statisticMenu;
    private SelectAvatarMenuView avatarMenu;
    private GamePlayView gameView;
    private WinMenuView winMenu;

    private GenericView currentView;

    /**
     * 
     */
    public ViewManagerImpl() {
        this.controller = null;
        this.mainMenu = new MainMenuView(this);
        this.statisticMenu = new StatisticMenuView(this.controller);
        this.informationMenu = new InformationMenuView();
        this.preferencesMenu = new PreferencesMenuView();
    //    this.winMenu = new WinMenuView(this.controller);
    }

    @Override
    public void showMainMenu() {
        this.currentView = this.mainMenu;
        this.mainMenu.show();
    }

    @Override
    public void showGame() {
        this.currentView = this.gameView;
        this.gameView.show();

    }

    @Override
    public void showStatisticMenu() {
        this.currentView = this.statisticMenu;
        this.statisticMenu.updateTopScore();
        this.statisticMenu = new StatisticMenuView(this.controller);
        this.statisticMenu.show();
    }

    @Override
    public void showAvatarMenu() {
        this.currentView = this.avatarMenu;
        this.avatarMenu.show();
    }

    @Override
    public void showPreferencesMenu() {
        this.currentView = this.preferencesMenu;
        this.preferencesMenu.show();

    }

    @Override
    public void showInformationMenu() {
        this.currentView = this.informationMenu;
        this.informationMenu.show();
    }

    @Override
    public void setController(final Controller c) {
        this.controller = c;
        this.avatarMenu = new SelectAvatarMenuView(this.controller);
        this.gameView = new GamePlayView(this.controller);
    }

    @Override
    public void draw() {
        this.gameView.draw();
    }

    /**
     * @return current view
     */
    public GenericView getCurrentView() {
        return currentView;
    }

    @Override
    public void setKeyListenerOnCurrentView(final KeyListener l) {
        this.gameView.addKeyListener(l);
    }

    @Override
    public void reset() {
        this.gameView.reset();
        this.showMainMenu();
    }

    @Override
    public HudPanel getHudPanel() {
        return this.gameView.getHudPanel();
    }


    @Override
    public void setAvatarIcon(final ImageIcon avatarIcon) {
        this.getHudPanel().setAvatarIcon(avatarIcon);
    }

    @Override
    public void showWinMenu() {
        this.gameView.hide();
        this.winMenu = new WinMenuView(this.controller);
        this.winMenu.show();
    }

}
