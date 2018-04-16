package bzzbomber.model.entities;

import java.util.Set;

import bzzbomber.controller.collision.BomberCollision;

import bzzbomber.model.utilities.Direction;

/**
 * The interface of the Hero.
 */
public interface BzzBomber extends LivingCreature {

    void move(Direction dir, Set<Block> blockSet, Set<Bomb> bombSet, Set<Insects> insectSet);

    // boolean canPlantBomb(int nTiles); PIANTI LA BOMBA NEL POSTO IN CUI SEI E
    // QUINDI GLIELA PUOI PIANTARE SEMPRE

    void plantBomb(Set<Bomb> bombSet);

    BomberCollision getHeroCollision();

    // void setMoving(boolean bool);

    void contactWithEntity(Set<Insects> insectSet);

    void addEnemyKilled();

    void decrementImmunity();

    int getEnemyKilled();

    void setEnemyKilled(int enemyKilled);

    int calculateScore();

    void setNumberBomb();
}
