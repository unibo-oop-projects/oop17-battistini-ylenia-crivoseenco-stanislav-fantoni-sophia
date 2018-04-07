/**
 * 
 */
package bzzbomber.model;

import bzzbomber.model.entities.Hero;

/**
 * @author Sophia Fantoni
 *
 */
public interface TimerEventListener {

    void counterChanged(TimerEvent ev);

    void lifeChanged(Hero hero);

    void monsterChanged(Hero hero);

}