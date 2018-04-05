/**
 * 
 */
package bzzbomber.model;

import bzzbomber.model.entitiesnew.Hero;

/**
 * @author Sophia Fantoni
 *
 */
public interface TimerEventListener {

    void counterChanged(TimerEvent ev);

    void lifeChanged(Hero hero);

    void monsterChanged(Hero hero);

}