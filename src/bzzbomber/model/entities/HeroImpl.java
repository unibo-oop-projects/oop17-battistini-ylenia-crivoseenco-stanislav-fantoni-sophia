package bzzbomber.model.entities;

import java.awt.Point;
import java.util.Set;

import bzzbomber.controller.collision.BomberCollision;
import bzzbomber.controller.collision.BomberCollisionImpl;
import bzzbomber.model.Model;
import bzzbomber.model.TimerEvent;
import bzzbomber.model.TimerEventListener;
import bzzbomber.model.utilities.Direction;
import bzzbomber.view.TileImg;
import bzzbomber.view.gamefield.TileImpl;
//import model.utilities.MapPoint;

/**
 * Implementation of {@link Hero}.
 */
public class HeroImpl extends LivingCreatureImpl implements Hero {

    public static final int INITIAL_LIFE = 3;
    public static final int INITIAL_MONSTER = 0;

    private final BomberCollision heroCollision;
    private final Model model;
    
    private int enemyKilled;

    /**
     * Constructor for @Hero .
     * 
     * @param pos
     *            The initial position of Hero
     */
    public HeroImpl(final Point pos, final Model model) {
        super(pos, new TileImpl(TileImg.BOMBER), INITIAL_LIFE, model);
        this.heroCollision = new BomberCollisionImpl(this);
        this.enemyKilled = INITIAL_MONSTER;
        this.model = model;
    }

    @Override
    public final void move(final Direction dir, final Set<Block> blockSet, final Set<Bomb> bombSet,
            final Set<Insects> insectSet) {
        this.heroCollision.updateEntityHitbox(dir);
        if (!this.heroCollision.bombCollision(bombSet) && !this.heroCollision.blockCollision(blockSet)
                && !this.heroCollision.insectsCollision(insectSet)) {
            // this.setMoving(true);
            super.move(dir);
        } else {
            if (this.heroCollision.insectsCollision(insectSet)) {
                this.removeLife();
                this.model.changeLife();
                System.out.println(this.getRemainingLives());
            }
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
    public final BomberCollision getHeroCollision() {
        return this.heroCollision;
    }

    // @Override
    // public final void setMoving(final boolean bool) {
    // super.isMoving = bool;
    // }

    @Override
    public final int getEnemyKilled() {
        return this.enemyKilled;
    }

    @Override
    public final void addEnemyKilled(final int enemyKilled) {
        this.enemyKilled += enemyKilled;
    }

	@Override
	public void setEnemyKilled(int enemyKilled) {
		this.enemyKilled = enemyKilled;
	}

}
