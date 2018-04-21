package bzzbomber.model.entities;

import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/**
 * This class model a manager of all entity.
 *
 */
public class EntityManager {

    private List<Entity> worldEntities;
    private final Comparator<Entity> entitySorter;

    /**
     * Constructor of Entity Manager.
     */
    public EntityManager() {
        this.worldEntities = new LinkedList<>();
        this.entitySorter = new Comparator<Entity>() {
            @Override
            public int compare(final Entity o1, final Entity o2) {
                if (o1.getPosition().getY() + o1.getCollisionBox().getHeight() < o2.getPosition().getY()
                        + o2.getCollisionBox().getHeight()) {
                    return -1;
                } else {
                    return 1;
                }
            }
        };
    }

    /**
     * 
     */
    public synchronized void update() {
        this.worldEntities.stream().forEach(e -> {
            // e.update();
        });
        this.worldEntities.sort(this.entitySorter);
    }

    /**
     * @param e
     *            entity
     */
    public synchronized void addEntity(final Entity e) {
        this.worldEntities.add(e);
    }

    /**
     * @return list of entities
     */
    public synchronized List<Entity> getWorldEntities() {
        return Collections.unmodifiableList(worldEntities);
    }

    /**
     * 
     * @param worldEntities
     *            the world entity
     */
    public synchronized void setWorldEntities(final List<Entity> worldEntities) {
        this.worldEntities = worldEntities;
    }

    /**
     * Delete all entity.
     */
    public synchronized void removeWorldEntities() {
        this.worldEntities.clear();
    }

    /**
     * 
     * @param entity
     *            the entity
     */
    public synchronized void removeEntity(final Entity entity) {
        this.worldEntities.remove(entity);
    }
}
