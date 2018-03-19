package bzzbomber.model.entitiesNew;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.util.Set;

import bzzbomber.model.utilities.Direction;
import bzzbomber.view.Tile;
//import model.level.collision.HeroCollision;
//import model.level.collision.HeroCollisionImpl;
//import model.utilities.MapPoint;

/**
 * Implementation of @Hero .
 */
public class HeroImpl extends LivingCreatureImpl implements Hero {

    // private final HeroCollision heroCollision;
    private boolean key;

    /**
     * Create a Hero.
     * 
     * @param pos
     *            The initial position
     * @param dim
     *            The dimension of the hitBox
     */
    public HeroImpl(final Point pos, final Dimension dim) {
        super(pos, dim);
        // this.heroCollision = new HeroCollisionImpl(this);
        this.key = false;
    }

    @Override
    public final void move(final Direction dir, final Set<Rectangle> blockSet, final Set<Rectangle> bombSet) {
        //this.heroCollision.updateEntityRec(dir);
        if (this.heroCollision.blockCollision(blockSet) && this.heroCollision.bombCollision(bombSet)
                && this.heroCollision.powerUpCollision(powerUpSet)) {
            this.setMoving(true);
            super.move(dir);
        }
    }

    @Override
    public final boolean canPlantBomb(final int nTiles) {
        final Point point = new Point(MapPoint.getCorrectPos(this.getX(), nTiles, this.getHitbox().width),
                MapPoint.getCorrectPos(this.getY(), nTiles, this.getHitbox().height));
        return !this.getDetonator().getPlantedBombs().stream().anyMatch(b -> b.getPosition().equals(point));
    }

    @Override
    public final void plantBomb(final int nTiles) {
        this.getDetonator().plantBomb(new Point(MapPoint.getCorrectPos(this.getX(), nTiles, this.getHitbox().width),
                MapPoint.getCorrectPos(this.getY(), nTiles, this.getHitbox().height)));
    }

    @Override
    public final void increaseScore(final int scoreToAdd) {
        super.score += scoreToAdd;
    }

    @Override
    public final Direction getCorrectDirection(final Direction dir) {
        return this.inConfusion ? dir.getOppositeDirection() : dir;
    }

    @Override
    public final Detonator getDetonator() {
        return this.detonator;
    }

    @Override
    public final void setMoving(final boolean bool) {
        super.inMovement = bool;
    }

    @Override
    public final void setConfusion(final boolean bool) {
        this.inConfusion = bool;
    }

    @Override
    public final void setKey() {
        this.key = true;
    }

    @Override
    public final boolean hasKey() {
        return this.key;
    }
}
