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

    void monsterChanged(BzzBomber hero);

    void lifeChanged(int numLife);

}