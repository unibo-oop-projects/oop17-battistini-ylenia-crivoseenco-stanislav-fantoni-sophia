/**
 * 
 */
package bzzbomber.model;


/**
 * @author Sophia Fantoni
 *
 */
public interface TimerEventListener {
	
	void counterChanged(TimerEvent ev);
	
	void lifeChanged(LifeEvent le);

	void monsterChanged(MonsterEvent me);

}