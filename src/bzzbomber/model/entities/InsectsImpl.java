package bzzbomber.model.entities;

import java.awt.Point;
import java.util.Random;
import java.util.Set;

import bzzbomber.controller.collision.InsectCollision;
import bzzbomber.controller.collision.InsectCollisionImpl;
import bzzbomber.model.Model;
import bzzbomber.model.utilities.Direction;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;
/**
 * 
 * @author Battistini Ylenia 
 *
 */
public class InsectsImpl extends LivingCreatureImpl implements Insects {

	public static final int INITIAL_LIFE = 1;
	private final InsectCollision insectCollision;
	private final Model model;
	private boolean check = true;
	private boolean death;
	private Direction currentDirection;

	/**
	 * Constructor of InsectsImpl
	 * 
	 * @param position
	 *            The initial position.
	 * @param hitboxdimension
	 *            The dimension of Hit Box.
	 */

	public InsectsImpl(final Point position, final Model model)  { 
		super(position, new TileImpl(TileImg.INSECT), INITIAL_LIFE, model);
		this.model=model;
		this.insectCollision = new InsectCollisionImpl(this);
		this.currentDirection = getRandomDirection();
		this.setDeath(false);
	}

	@Override
	public Direction getRandomDirection() {
		final Direction[] vet = Direction.values();
		return vet[new Random().nextInt(vet.length)];
	}

	/**
	 * This method checks if the insects collides with blocks or with the hero or
	 * with planted bombs.
	 * 
	 * @param blockSet
	 *            the set of blocks that are in the map
	 * @param hero
	 *            the hero's entity
	 * @param bombSet
	 *            the set of planted bomb
	 * @return false if it collides, true otherwise
	 */

	private boolean checkCollision(final Set<Block> blockSet, final Set<Bomb> bombSet, final Hero hero) {
		return this.insectCollision.blockCollision(blockSet) || this.insectCollision.bombCollision(bombSet)
				|| this.insectCollision.heroCollision(hero) ? true : false;
	}


	/**
	 * This method control if the insects can move.
	 * 
	 * @param blockSet
	 *            are all block in the map
	 * @param bombSet
	 *            are all bomb in the map
	 * @param hero
	 *            is the hero Entity
	 */
	private void possibleMove(final Set<Block> blockSet, final Set<Bomb> bombSet, final Hero hero) { // MI SERVE ANCHE L'EXPLOSION 

		this.insectCollision.updateEntityHitbox(this.currentDirection);
		this.check = checkCollision(blockSet, bombSet, hero);
		// this.check= checkWallCollision(); METODO DA IMPLEMENTARE NEL GAME FIELD??

		while (this.check) {
			this.insectCollision.updateEntityHitbox(this.currentDirection.getOppositeDirection());
			this.currentDirection = this.getRandomDirection();
			this.insectCollision.updateEntityHitbox(this.currentDirection);
			this.check = checkCollision(blockSet, bombSet, hero);
			// this.check= checkWallCollision(); METODO DA IMPLEMENTARE NEL GAME FIELD??
		}
 
		/*if (this.insectCollision.explosionCollision(this.model.getAllExplosions())) {
            this.setDeath(true);
            super.removeLife();
            this.model.getBomber().addEnemyKilled();
            System.out.println("SONO MORTO");
        }*/
		
		
		super.move(this.currentDirection);
	}

	@Override
	public InsectCollision getEnemyCollision() {
		return this.insectCollision;
	}


	@Override
	public void move(final Set<Block> blockSet, final Set<Bomb> bombSet, final Hero hero) {
		this.possibleMove(blockSet, bombSet, hero);
	}


	public boolean isDeath() {
		return death;
	}

	public void setDeath(boolean death) {
		this.death = death;
	}

}