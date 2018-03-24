package bzzbomber.view.menu;

import bzzbomber.controller.Controller;

/**
 * This is the interface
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
    
    void setController(Controller c);

}
