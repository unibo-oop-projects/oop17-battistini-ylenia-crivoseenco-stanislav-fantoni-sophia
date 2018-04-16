/**
 * 
 */
package bzzbomber.model;

import bzzbomber.model.entities.BzzBomber;

/**
 * @author Sophia Fantoni
 *
 */
public interface TimerEventListener {

    void counterChanged(TimerEvent ev);

    void lifeChanged(BzzBomber hero);

    void monsterChanged(BzzBomber hero);

}