package bzzbomber.controller.collision;

import java.awt.Rectangle;
import java.util.Set;

import bzzbomber.model.entitiesNew.Block;
import bzzbomber.model.entitiesNew.Bomb;
import bzzbomber.model.entitiesNew.Entity;
import bzzbomber.model.utilities.Direction;

public class CollisionImpl implements Collision {

    protected final Entity entity;
    protected final Rectangle entityHitbox;


    public CollisionImpl(final Entity entity) {
        this.entity = entity;
        this.entityHitbox = this.entity.getHitbox();
    }

    @Override
    public final boolean blockCollision(final Set<Block> blockSet) {
        return blockSet.stream().anyMatch((block) -> this.entityHitbox.intersects(block.getHitbox()));
    }

    // TODO: si posso migliorare per evitare ripetizione di codice
    @Override
    public final boolean bombCollision(final Set<Bomb> bombSet) {
        return bombSet.stream().filter(elem -> !elem.isExploded())
                .anyMatch((bomb) -> this.entityHitbox.intersects(bomb.getHitbox()));
    }

    @Override
    public final boolean explosionCollision(final Set<Bomb> bombSet) {
        return bombSet.stream().filter(elem -> elem.isExploded())
                .anyMatch((bomb) -> this.entityHitbox.intersects(bomb.getHitbox()));
    }

    // non controlla se le posizione sono possibili ma aggiorna e basta
    @Override
    public void updateEntityHitbox(Direction direction) {
        this.entityHitbox.setBounds(direction.getTranslation().x, direction.getTranslation().y,
                this.entity.getHitbox().width, this.entity.getHitbox().height);

    }

}
