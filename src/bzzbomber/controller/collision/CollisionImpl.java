package bzzbomber.controller.collision;

import java.awt.Rectangle;
import java.util.Set;

import bzzbomber.model.entitiesNew.Block;
import bzzbomber.model.entitiesNew.Bomb;
import bzzbomber.model.entitiesNew.Entity;
import bzzbomber.view.Tile;

public abstract class CollisionImpl implements Collision {

    protected final Entity entity;
    protected final Rectangle entityHitbox;

    /**
     * The constructor initialize the entity
     * 
     * @param entity
     *            the entity to control the collision.
     */

    public CollisionImpl(final Entity entity) {
        this.entity = entity;
        this.entityHitbox = this.entity.getHitbox();
    }

    @Override
    public boolean blockCollision(final Set<Block> blockSet) {
        return blockSet.stream().anyMatch((block) -> this.entityHitbox.intersects(block.getHitbox()));
    }

    // TODO: si posso migliorare per evitare ripetizione di codice
    @Override
    public boolean bombCollision(final Set<Bomb> bombSet) {
        return bombSet.stream().filter(elem -> !elem.isExploded())
                .anyMatch((bomb) -> this.entityHitbox.intersects(bomb.getHitbox()));
    }

    @Override
    public boolean explosionCollision(final Set<Bomb> bombSet) {
        return bombSet.stream().filter(elem -> elem.isExploded())
                .anyMatch((bomb) -> this.entityHitbox.intersects(bomb.getHitbox()));
    }

}
