/**
 * 
 */
package bzzbomber.view.hud;

import bzzbomber.model.TimerEvent;

/**
 * @author Sophia Fantoni
 * 
 * elementi che hanno solo il metodo per dire aggiornamento valore
 */
public interface TimerListener {

    void counterChanged(TimerEvent ev);
}
