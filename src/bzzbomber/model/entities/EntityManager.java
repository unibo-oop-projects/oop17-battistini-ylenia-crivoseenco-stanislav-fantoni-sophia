
package bzzbomber.model.entities;

import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 *
 */
public class EntityManager {

    private BomberMan bomber;
    private List<Entity> worldEntities;
    // This Comparator shoud be created and used as an inner class i think
    private final Comparator<Entity> entitySorter = new Comparator<Entity>() {
        @Override
        public int compare(final Entity o1, final Entity o2) {
            if (o1.getPosition().getY().floatValue() + o1.getHeight()  < o2.getPosition().getY().floatValue() + o2.getHeight()) {
                return -1;
            } else {
                return 1;
            }
        }
    };

    /**
     * @param bomber bomber
     */
    public EntityManager(final BomberMan bomber) {
        this.bomber = bomber;
        this.worldEntities = new ArrayList<>();
        this.worldEntities.add(this.bomber);
    }

    /**
     * 
     */
    public void update() {
        this.worldEntities.stream()
                .forEach(e -> {
                    e.update();
                });
        this.worldEntities.sort(this.entitySorter);
    }

    /**
     * @param g "brush"
     */
    public void draw(final Graphics g) {
        this.worldEntities.stream()
                .forEach(e -> {
                    e.draw(g);
                });
    }

    /**
     * @param e entity
     */
    public void addEntity(final Entity e) {
        this.worldEntities.add(e);
    }

    /**
     * @return bomber
     */
    public BomberMan getBomber() {
        return bomber;
    }

    /**
     * @param bomber bomber
     */
    public void setBomber(final BomberMan bomber) {
        this.bomber = bomber;
    }

    /**
     * @return list of entities
     */
    public List<Entity> getWorldEntities() {
        return worldEntities;
    }

    /**
     * @param worldEntities entities
     */
    public void setWorldEntities(final List<Entity> worldEntities) {
        this.worldEntities = worldEntities;
    }
}
