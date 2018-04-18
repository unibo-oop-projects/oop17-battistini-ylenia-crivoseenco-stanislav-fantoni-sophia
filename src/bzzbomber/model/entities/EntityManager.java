
package bzzbomber.model.entities;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedList;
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
        this.worldEntities = new LinkedList<>();
        //facendo cosi non crei solo la copia iniziale...come si aggiorna tutte le volte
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
    public synchronized void addEntity(final Entity e) {
        this.worldEntities.add(e);
    }

    /**
     * @return list of entities
     */
    public synchronized List<Entity> getWorldEntities() {
        return immutableWorldEntities;
    }


    public synchronized void setWorldEntities(final List<Entity> worldEntities) {
        this.worldEntities = worldEntities;
    }

    public synchronized void removeWorldEntities() {
        this.worldEntities.clear();
    }

    public synchronized void removeEntity(final Entity entity) {
        this.worldEntities.remove(entity);
    }
}