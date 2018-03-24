package bzzbomber.view.menu;

import bzzbomber.controller.Controller;

/**
 * Implementations of the Menu Manager. This class has the reference of all the
 * menus except for the stats menu that is created every time new to prevent
 * bugs.
 */
public final class MenuManagerImpl implements MenuManager {

    private final Controller controller;
    private final InformationMenu informationMenu;
    private MainMenu mainMenu;
    private SelectAvatarMenu avatarMenu;
    private final StatisticMenu statisticMenu;

    /**
     * Constructor to get the controller reference and initialize variables.
     * 
     * @param c
     *            The controller to which communicate the settings of the game.
     */
    public MenuManagerImpl(final Controller c) {
        this.controller = c;
        this.mainMenu = new MainMenu(this);
        this.avatarMenu = new SelectAvatarMenu(this.controller);
        this.statisticMenu = new StatisticMenu();
        this.informationMenu = new InformationMenu();
    }

    @Override
    public void showMainMenu() {
        this.mainMenu.show();
    }

    @Override
    public void showGame() {
        // STANISLAV MAPPA + HUD SOPHIA DA FARE!!!!
        // TODO Auto-generated method stub
    }

    @Override
    public void showStatisticMenu() {
        this.statisticMenu.show();
    }

    @Override
    public void showAvatarMenu() {
        this.avatarMenu.show();
    }

    @Override
    public void showInformationMenu() {
        this.informationMenu.show();
    }

}
