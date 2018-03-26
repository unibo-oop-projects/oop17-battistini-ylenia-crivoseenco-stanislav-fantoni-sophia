package bzzbomber.controller.collision;

import java.util.Set;

import bzzbomber.model.entitiesNew.Door;
import bzzbomber.model.entitiesNew.Entity;
import bzzbomber.model.entitiesNew.Insects;

/**
 * Implementation of {@link HeroCollision}.
 */

public class HeroCollisionImpl extends CollisionImpl implements HeroCollision {

    /**
     * Constructs a new HeroCollision object.
     * 
     * @param entity
     *            the hero
     */
    public HeroCollisionImpl(final Entity entity) {
        super(entity);
    }

    /*
     * @Override public boolean powerUpCollision(final Set<Tile> powerUpSet) {
     * return super.elementCollision(powerUpSet, (tile) -> { if
     * (entityRec.intersects(tile.getHitbox())) {
     * tile.getPowerup().get().apply((Hero) entity); tile.removePowerUp();
     * tile.setType(TileType.WALKABLE); } return false; }); }
     */

    // funziona con una porta sola, se ci si vuole mettere la seconda è a mettere il
    // set
    @Override
    public final boolean openDoorCollision(final Door door) {
        if (!door.isClosed()) {
            return this.entityHitbox.intersects(door.getHitbox());
        } else {
            return false;
        }

    }

    // TODO: controllare se vanno bene con la filter di isALive
    @Override
    public final boolean insectsCollision(Set<Insects> insects) {
        return insects.stream().filter(elem -> elem.isAlive())
                .anyMatch(rec -> this.entityHitbox.intersects(rec.getHitbox()));
    }

}
