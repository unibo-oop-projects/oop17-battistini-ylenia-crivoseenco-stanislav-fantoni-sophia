
package bzzbomber.model.entitiesnew;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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
            if (o1.getPosition().getY() + o1.getCollisionBox().getHeight() < o2.getPosition().getY()
                    + o2.getCollisionBox().getHeight()) {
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
            // e.update();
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

    /// TODO: si potrebbe fare una strategy che crea il predicato giusto oer ogni
    /// stream
    /// NON MI RICORDO COME SI FA, Gnagna

    /// TODO: devo selezionare le entità dal mio package e non questo qui vecchio
    public Set<Bomb> getBombEntities() {
        return new HashSet<>(this.worldEntities
                .stream()
                .filter((a) -> a instanceof Bomb)
                .map(e -> (Bomb) e)
                .collect(Collectors.toSet()));
    }

    public Set<Insects> getInsectEntities() {
        return new HashSet<>(this.worldEntities
                .stream()
                .filter((a) -> a instanceof Insects)
                .map(e -> (Insects) e)
                .collect(Collectors.toSet()));
    }

    public Set<Block> getBlockEntities() {
        return new HashSet<>(this.worldEntities
                .stream()
                .filter((a) -> a instanceof Block)
                .map(e -> (Block) e)
                .collect(Collectors.toSet()));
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