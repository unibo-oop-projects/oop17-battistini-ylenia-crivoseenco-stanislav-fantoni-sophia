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

public class InsectsImpl extends LivingCreatureImpl implements Insects {

    public static final int INITIAL_LIFE = 1;
    private final InsectCollision insectCollision;
    private boolean check = true;

    /**
     * Constructor of InsectsImpl
     * 
     * @param position
     *            The initial position.
     * @param hitboxdimension
     *            The dimension of Hit Box.
     */

    public InsectsImpl(final Point position, final Model model) {
        super(position, new TileImpl(TileImg.INSECT), INITIAL_LIFE, model);
        this.insectCollision = new InsectCollisionImpl(this);
    }

    /**
     * This method checks if the enemy collides with blocks or with the hero or with
     * planted bombs.
     * 
     * @param blockSet
     *            the set of blocks that are in the map
     * @param hero
     *            the hero's entity
     * @param bombSet
     *            the set of planted bomb
     * @return false if it collides, true otherwise
     */

    @Override
    public Direction getRandomDirection() {
        final Direction[] vet = Direction.values();
        return vet[new Random().nextInt(vet.length)];
    }

    private boolean checkCollision(final Set<Block> blockSet, final Set<Bomb> bombSet, final Hero hero) {
        return this.insectCollision.blockCollision(blockSet) && this.insectCollision.bombCollision(bombSet)
                && this.insectCollision.heroCollision(hero) ? true : false;// DA DIRE AD ENRICO!!!! da vero se collide e
                                                                           // falso altrimenti cosi ha piu senso logico
    }

    private void effectiveMove() {

        this.collisionBox = this.insectCollision.getCollisionBox();
    }

    private void possibleMove(final Set<Block> blockSet, final Set<Bomb> bombSet, final Hero hero) {
        while (!this.check) {
            this.insectCollision.updateEntityHitbox(getRandomDirection());
            this.check = checkCollision(blockSet, bombSet, hero);
        }

        // if (checkExlposionCollision()) {
        // this.live = false;
        // chiamare il metodo nella classe di enrico per incrementare l'uccisione dei
        // mostri
        // elimino la tile quindi mi servira un metodo per cancellare l'immagine

        // }

        effectiveMove();
    }

    @Override
    public InsectCollision getEnemyCollision() {
        return this.insectCollision;
    }

    // CHIEDERE AL GRUPPO: possibile che non mi serva?
    /*
     * @Override public void possibleMove(Direction dirRandom, Set<Block> blockSet,
     * Set<Bomb> bombSet, Hero hero) { // TODO Auto-generated method stub
     * 
     * }
     */

    public boolean isInsectLives() {
        return this.getRemainingLives() > 0;
    }

}
