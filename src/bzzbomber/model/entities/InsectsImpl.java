package bzzbomber.model.entities;

import java.awt.Point;
import java.util.Random;
import java.util.Set;

import bzzbomber.controller.Controller;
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
public final class InsectsImpl extends LivingCreatureImpl implements Insects {

    public static final int INITIAL_LIFE = 1;
    private final InsectCollision insectCollision;
    // private final Controller controller;
    private boolean check = true;
    private boolean death = false;

    /**
     * Constructor of InsectsImpl
     * 
     * @param position
     *            The initial position.
     * @param hitboxdimension
     *            The dimension of Hit Box.
     */

    public InsectsImpl(final Point position, final Model model) {// mi serve anche il controller
        super(position, new TileImpl(TileImg.INSECT), INITIAL_LIFE, model);
        this.insectCollision = new InsectCollisionImpl(this);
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

    private boolean checkCollision(final Set<Block> blockSet, final Set<Bomb> bombSet, final Hero hero) {
        return this.insectCollision.blockCollision(blockSet) || this.insectCollision.bombCollision(bombSet)
                || this.insectCollision.heroCollision(hero) ? true : false;// DA DIRE AD ENRICO!!!! da vero se collide e
                                                                           // falso altrimenti cosi ha piu senso logico
    }

    /**
     * Is the method possibileMove say true this method move the insect's collision
     * box effectly.
     */
    private void effectiveMove() {

        super.getCollisionBox().setBounds(this.insectCollision.getCollisionBox());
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
    private void possibleMove(final Set<Block> blockSet, final Set<Bomb> bombSet, final Hero hero) {

        Direction dir = this.getRandomDirection();
        this.insectCollision.updateEntityHitbox(dir);
        this.check = checkCollision(blockSet, bombSet, hero);
        while (this.check) {

            this.insectCollision.updateEntityHitbox(dir.getOppositeDirection());
            dir = this.getRandomDirection();
            this.insectCollision.updateEntityHitbox(dir);
            this.check = checkCollision(blockSet, bombSet, hero);
            // this.check= checkWallCollision(); METODO DA IMPLEMENTARE NEL GAME FIELD??
            // this.controller.removeTile(this.getPosition());
            // SENTIRE CON STANISLAV SAREBBE MEGLIO PER ME SE RESTITUISSE TRUE O FALSE
        }

        // if (checkExlposionCollision()) {
        // this.death = true;
        // HeroImpl.addEnemyKilled();

        // elimino la tile quindi mi servira un metodo per cancellare l'immagine

        // }

        // effectiveMove();
        super.move(dir);
    }

    @Override
    public InsectCollision getEnemyCollision() {
        return this.insectCollision;
    }

    @Override
    public void move(final Set<Block> blockSet, final Set<Bomb> bombSet, final Hero hero) {
        this.possibleMove(blockSet, bombSet, hero);
    }
}
