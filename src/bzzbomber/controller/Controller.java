
package bzzbomber.controller;

import bzzbomber.model.Model;
import bzzbomber.view.View;

/**
 *
 */
public class Controller {
    private final Model model;
    private final View view;

    /**
     * @param m model
     * @param v view
     */
    public Controller(final Model m, final View v) {
        this.model = m;
        this.view = v;
    }
}
