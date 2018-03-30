
package bzzbomber.model.entities;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import bzzbomber.model.Model;

/**
 *
 */
public class EntityManager {

    private List<Entity> worldEntities;
    private List<Entity> immutableWorldEntities;
    private final Model model;
    // This Comparator shoud be created and used as an inner class i think
    private final Comparator<Entity> entitySorter = new Comparator<Entity>() {
        @Override
        public int compare(final Entity o1, final Entity o2) {
            if (o1.getPosition().getY().floatValue() + o1.getHeight() < o2.getPosition().getY().floatValue()
                    + o2.getHeight()) {
                return -1;
            } else {
                return 1;
            }
        }
    };

    /**
     * @param m
     *            model
     */
    public EntityManager(final Model m) {
        this.model = m;
        this.worldEntities = new ArrayList<>();
        this.immutableWorldEntities = Collections.unmodifiableList(this.worldEntities);
    }

    /**
     * 
     */
    public void update() {
        this.worldEntities.stream().forEach(e -> {
            e.update();
        });
        this.worldEntities.sort(this.entitySorter);
    }

    /**
     * @param e
     *            entity
     */
    public void addEntity(final Entity e) {
        this.worldEntities.add(e);
    }

    /**
     * @return list of entities
     */
    public List<Entity> getWorldEntities() {
        return immutableWorldEntities;
    }

    /**
     * @param worldEntities
     *            entities
     */
    public void setWorldEntities(final List<Entity> worldEntities) {
        this.worldEntities = worldEntities;
    }

    /**
     * 
     */
    public void removeWorldEntities() {
        this.worldEntities.clear();
    }
}
