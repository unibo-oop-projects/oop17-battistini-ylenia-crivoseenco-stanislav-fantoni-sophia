package bzzbomber.model.entities;

import java.awt.Point;
import java.util.Random;
import java.util.Set;

import bzzbomber.controller.collision.InsectCollision;
import bzzbomber.controller.collision.InsectCollisionImpl;
import bzzbomber.model.Model;
import bzzbomber.model.utilities.Direction;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.Tile;
import bzzbomber.view.gamefield.TileImpl;

/**
 * 
 * @author Battistini Ylenia
 *
 */

public final class InsectsImpl extends LivingCreatureImpl implements Insects {

    public static final int INITIAL_LIFE = 1;
    private final InsectCollision insectCollision;
    // private final Controller controller;
    private boolean check = true;
    private Direction currentDirection;
    private boolean death;
    private final Model model;
    private TileImpl positionTile;

    /**
     * Constructor of InsectsImpl.
     * 
     * @param position
     *            The initial position.
     * @param model
     *            The model.
     */

    public InsectsImpl(final Point position, final Model model) {// mi serve anche il controller
        super(position, INITIAL_LIFE);
        this.insectCollision = new InsectCollisionImpl(this);
        this.currentDirection = getRandomDirection();
        this.model = model;
        this.setDeath(false);
        // this.controller=controller;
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

    private boolean checkCollision(final Set<Block> blockSet, final Set<Bomb> bombSet, final BzzBomber hero) {
        return this.insectCollision.blockCollision(blockSet) || this.insectCollision.bombCollision(bombSet)
                || this.insectCollision.heroCollision(hero)
                || this.model.getCurrentLevel().intersectsWithWall(super.getCollisionBox()) ? true : false;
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
    private void possibleMove(final Set<Block> blockSet, final Set<Bomb> bombSet, final BzzBomber hero) {
        this.insectCollision.updateEntityHitbox(this.currentDirection);
        this.check = checkCollision(blockSet, bombSet, hero);
        while (this.check) {

            this.insectCollision.updateEntityHitbox(this.currentDirection.getOppositeDirection());
            this.currentDirection = this.getRandomDirection();
            this.insectCollision.updateEntityHitbox(this.currentDirection);

            this.check = checkCollision(blockSet, bombSet, hero);

        }

        if (this.insectCollision.explosionCollision(this.model.getAllExplosions())) {
            this.setDeath(true);
            super.removeLife();
            System.out.println("SONO MORTO");
        }
        super.move(this.currentDirection);
    }

    @Override
    public InsectCollision getEnemyCollision() {
        return this.insectCollision;
    }

    @Override
    public void move(final Set<Block> blockSet, final Set<Bomb> bombSet, final BzzBomber hero) {
        this.possibleMove(blockSet, bombSet, hero);
    }

    public boolean isDeath() {
        return death;
    }

    public void setDeath(boolean death) {
        this.death = death;
    }

    @Override
	public TileImpl getTile() {
		switch (this.currentDirection) {

		case UP:
			this.positionTile = new TileImpl(TileImg.INSECT_UP);

			break;

		case DOWN:
			this.positionTile = new TileImpl(TileImg.INSECT_DOWN);

			break;

		case RIGHT:
			this.positionTile = new TileImpl(TileImg.INSECT_RIGHT);

			break;
		case LEFT:
			this.positionTile = new TileImpl(TileImg.INSECT_UP);
		}

		return this.positionTile;
	}
}
