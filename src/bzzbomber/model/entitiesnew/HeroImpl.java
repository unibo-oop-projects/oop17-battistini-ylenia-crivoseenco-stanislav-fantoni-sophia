package bzzbomber.model.entitiesnew;

import java.awt.Dimension;
import java.awt.Point;
import java.util.Set;

import bzzbomber.controller.collision.BomberCollision;
import bzzbomber.controller.collision.BomberCollisionImpl;
import bzzbomber.model.utilities.Direction;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;
//import model.utilities.MapPoint;

/**
 * Implementation of {@link Hero}.
 */
public class HeroImpl extends LivingCreatureImpl implements Hero {

    private static final int INITIAL_LIFE = 3;
    private static final int INITIAL_MONSTER = 0;

    private final BomberCollision heroCollision;
    private int numberLife;
    private int enemyKilled;

    /**
     * This allow to create a Hero.
     * 
     * @param pos
     *            the initial position
     * @param dim
     *            the dimension of the hitBox
     */
    public HeroImpl(final Point pos, final Dimension dim) {
        super(pos, dim, new TileImpl(TileImg.BOMBER));
        this.heroCollision = new BomberCollisionImpl(this);
        this.numberLife = INITIAL_LIFE;
        this.enemyKilled = INITIAL_MONSTER;
    }

    @Override
    public final void move(final Direction dir, final Set<Block> blockSet, final Set<Bomb> bombSet,
            final Set<Insects> insectSet) {
        this.heroCollision.updateEntityHitbox(dir);
        if (!this.heroCollision.blockCollision(blockSet) && !this.heroCollision.bombCollision(bombSet)
                && !this.heroCollision.insectsCollision(insectSet)) {
            this.setMoving(true);
            super.move(dir);
        } else {
            this.heroCollision.updateEntityHitbox(dir.getOppositeDirection());
        }

    }

    @Override
    public void plantBomb(final int nTiles) {
        // this.getDetonator().plantBomb(new Point(MapPoint.getCorrectPos(this.getX(),
        // nTiles, this.getHitbox().width),
        // MapPoint.getCorrectPos(this.getY(), nTiles, this.getHitbox().height)));
    }

    @Override
    public final void increaseScore(final int addScore) {
        super.score += addScore;
    }

    @Override
    public final void nextLevel(final int lives, final int attack, final int score) {
        this.modifyLife(lives - 1);
        // this.increaseAttack(attack - 1);
        this.increaseScore(score);
    }

    @Override
    public final BomberCollision getHeroCollision() {
        return this.heroCollision;
    }

    @Override
    public final void setMoving(final boolean bool) {
        super.isMoving = bool;
    }

    @Override
    public final int getEnemyKilled() {
        return this.enemyKilled;
    }

    @Override
    public final int getNumberLife() {
        return this.numberLife;
    }

    @Override
    public final void removeLife(final int numberLife) {
        this.numberLife -= numberLife;
    }

    @Override
    public final void addEnemyKilled(final int enemyKilled) {
        this.enemyKilled += enemyKilled;
    }

}
