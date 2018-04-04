package bzzbomber.model.entitiesnew;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.util.Random;
import java.util.Set;

import bzzbomber.controller.collision.InsectCollision;
import bzzbomber.controller.collision.InsectCollisionImpl;
import bzzbomber.model.utilities.Direction;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;

public class InsectsImpl extends LivingCreatureImpl implements Insects {

    private final InsectCollision insectCollision;

    /**
     * Constructor of InsectsImpl
     * 
     * @param position
     *            The initial position.
     * @param hitboxdimension
     *            The dimension of Hit Box.
     */

    public InsectsImpl(final Point position, final Dimension hitboxdimension) {
        //da mettere più immmagini per i vari mostri
        super(position, hitboxdimension, new TileImpl(TileImg.INSECT));
        this.insectCollision = new InsectCollisionImpl(this);
    }

    // @Override
    // public void move(final Direction dr, final Rectangle blok, final Hero hero,
    // final Rectangle bom) {
    // this.enemyCollision.updateEntityRec(dir);
    // if (this.enemyCollision.blockCollision(blockSet) &&
    // this.enemyCollision.bombCollision(bombSet)
    // && this.enemyCollision.heroCollision(hero)) {
    // super.move(dir);
    // }
    // }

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

    // private boolean checkCollision(final Rectangle block, final Hero hero,final
    // Rectangle bomb) {
    // return this.insectCollision.blockCollision(block)
    // && this.insectCollision.bombCollision(bomb)
    // && this.insectCollision.heroCollision(hero) ? false : true;
    // }

    @Override
    // public void updateMove(final Rectangle block, final Hero hero,
    // final Direction dir, final Rectangle bomb) {
    // this.move(this.getNewDirection(block, hero, dir, bomb), block, hero, bomb);
    // }

    /**
     * This method returns a different direction from the current direction if it
     * collides.
     * 
     * @param blockSet
     *            the set of blocks that are in the map
     * @param hero
     *            the hero's entity
     * @param dir
     *            the direction where the enemy wants to go
     * @return the direction where the enemy must go
     */
    // private Direction getNewDirection(final Rectangle block, final Hero hero,
    // final Direction dir, final Rectangle bomb) {
    // if (this.checkCollision(blockSet, hero, bombSet)) {
    // return dir;
    // }
    // return super.getDirection();
    // }

    public Direction getRandomDirection() {
        final Direction[] vet = Direction.values();
        return vet[new Random().nextInt(vet.length)];
    }

    // public EnemyCollision getEnemyCollision() {
    // return this.enemyCollision;
    // }

    @Override
    public void updateMove(Set<Rectangle> blockSet, Direction dir, Set<Rectangle> bombSet) {
        // TODO Auto-generated method stub

    }

    @Override
    public InsectCollision getEnemyCollision() {
        // TODO Auto-generated method stub
        return null;
    }

}
