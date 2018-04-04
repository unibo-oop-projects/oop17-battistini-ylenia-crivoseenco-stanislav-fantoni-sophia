package bzzbomber.controller.collision;

import java.util.Set;

import bzzbomber.model.entitiesnew.Door;
import bzzbomber.model.entitiesnew.Entity;
import bzzbomber.model.entitiesnew.Insects;

/**
 * Implementation of @HeroCollision .
 */

public class BomberCollisionImpl extends CollisionImpl implements BomberCollision {

    /**
     * Constructor of HeroCollisionImpl.
     * 
     * @param entity
     *            the entity of hero.
     */
    public BomberCollisionImpl(final Entity entity) {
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
            return this.getCollisionBox().intersects(door.getCollisionBox());
        } else {
            return false;
        }

    }

    // TODO: controllare se vanno bene con la filter di isALive
    @Override
    public final boolean insectsCollision(final Set<Insects> insects) {
        return insects.stream().filter(elem -> elem.isAlive())
                .anyMatch(rec -> this.getCollisionBox().intersects(rec.getCollisionBox()));
    }

}
