package bzzbomber.view.menu;

import bzzbomber.controller.Controller;
import bzzbomber.view.GamePlayView;

/**
 * Implementations of the Menu Manager. This class has the reference of all the
 * menus except for the stats menu that is created every time new to prevent
 * bugs.
 */
public final class ViewManagerImpl implements ViewManager {

    private Controller controller;
    private final InformationMenuView informationMenu;
    private MainMenuView mainMenu;
    private SelectAvatarMenuView avatarMenu;
    private final StatisticMenuView statisticMenu;
    private GamePlayView gameView;

    private GenericView currentView;

    /**
     * Constructor to get the controller reference and initialize variables.
     * 
     * @param c
     *            The controller to which communicate the settings of the game.
     */
    public ViewManagerImpl() {
        this.mainMenu = new MainMenuView(this);
        this.statisticMenu = new StatisticMenuView();
        this.informationMenu = new InformationMenuView();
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
        this.statisticMenu.show();
    }

    @Override
    public void showAvatarMenu() {
        this.currentView = this.avatarMenu;
        this.avatarMenu.show();
    }

    @Override
    public void showInformationMenu() {
        this.currentView = this.informationMenu;
        this.informationMenu.show();
    }

    @Override
    public void setController(Controller c) {
        this.controller = c;
        this.avatarMenu = new SelectAvatarMenuView(this.controller);
        this.gameView = new GamePlayView(this.controller);
    }

    @Override
    public void draw() {
        this.currentView.draw();
    }

}