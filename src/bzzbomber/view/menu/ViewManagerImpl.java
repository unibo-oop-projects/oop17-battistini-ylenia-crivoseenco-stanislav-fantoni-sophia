package bzzbomber.view.menu;

import bzzbomber.controller.Controller;
import bzzbomber.view.GameView;
import bzzbomber.view.hud.CreateHud;

/**
 * Implementations of the Menu Manager. This class has the reference of all the
 * menus except for the stats menu that is created every time new to prevent
 * bugs.
 */
public final class ViewManagerImpl implements ViewManager {

    private Controller controller;
    private final InformationMenu informationMenu;
    private MainMenu mainMenu;
    private SelectAvatarMenu avatarMenu;
    private final StatisticMenu statisticMenu;
    private final GameView gameView;
    

    /**
     * Constructor to get the controller reference and initialize variables.
     * 
     * @param c
     *            The controller to which communicate the settings of the game.
     */
    public ViewManagerImpl() {
        this.mainMenu = new MainMenu(this);
        this.statisticMenu = new StatisticMenu();
        this.informationMenu = new InformationMenu();
        this.gameView = new GameView();
    }

    @Override
    public void showMainMenu() {
        this.mainMenu.show();
    }

    @Override
    public void showGame() {
        //STANISLAV MAPPA + HUD SOPHIA DA FARE!!!!
        // TODO Auto-generated method stub
    	this.gameView.show();
    	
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

	@Override
	public void setController(Controller c) {
		this.controller = c;
		this.avatarMenu = new SelectAvatarMenu(this.controller);
	}

}
