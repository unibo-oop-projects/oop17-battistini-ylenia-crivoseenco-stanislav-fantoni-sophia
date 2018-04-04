package bzzbomber.controller.collision;

import java.awt.Rectangle;
import java.util.Set;

import bzzbomber.model.entitiesnew.Block;
import bzzbomber.model.entitiesnew.Bomb;
import bzzbomber.model.entitiesnew.Entity;
import bzzbomber.model.utilities.Direction;

/**
 * This class implements the interface @Collision .
 * 
 * @author Enrico Gnagnarella, Ylenia Battistini
 *
 */
public class CollisionImpl implements Collision {

    private final Entity entity;
    private final Rectangle entityCollisionBox;

    /**
     * Constructor of @CollisionImpl .
     * 
     * @param entity
     *            The associated @Entity .
     */
    public CollisionImpl(final Entity entity) {
        this.entity = entity;
        this.entityCollisionBox = this.entity.getHitbox();
    }

    @Override
    public final boolean blockCollision(final Set<Block> blockSet) {
        return blockSet.stream().anyMatch((block) -> this.entityCollisionBox.intersects(block.getHitbox()));
    }

    // TODO: si posso migliorare per evitare ripetizione di codice
    @Override
    public final boolean bombCollision(final Set<Bomb> bombSet) {
        return bombSet.stream().filter(elem -> !elem.isExploded())
                .anyMatch((bomb) -> this.entityCollisionBox.intersects(bomb.getHitbox()));
    }

    @Override
    public final boolean explosionCollision(final Set<Bomb> bombSet) {
        return bombSet.stream().filter(elem -> elem.isExploded())
                .anyMatch((bomb) -> this.entityCollisionBox.intersects(bomb.getHitbox()));
    }

    // TODO: non controlla se le posizione sono possibili ma aggiorna e basta
    @Override
    public final void updateEntityHitbox(final Direction direction) {
        this.entityCollisionBox.setBounds(direction.getTranslation().x, direction.getTranslation().y,
                this.entity.getHitbox().width, this.entity.getHitbox().height);

    }

    @Override
    public final Entity getEntity() {
        return this.entity;
    }

    @Override
    public final Rectangle getCollisionBox() {
        return this.entityCollisionBox;
    }

}
