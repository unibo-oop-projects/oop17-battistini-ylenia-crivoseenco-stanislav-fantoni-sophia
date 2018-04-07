package bzzbomber.model.entitiesnew;

import java.util.Set;

import bzzbomber.controller.collision.BomberCollision;

import bzzbomber.model.utilities.Direction;

/**
 * This class models a Hero.
 */
public interface Hero extends LivingCreature {

    void move(Direction dir, Set<Block> blockSet, Set<Bomb> bombSet, Set<Insects> insectSet);

    // boolean canPlantBomb(int nTiles); PIANTI LA BOMBA NEL POSTO IN CUI SEI E
    // QUINDI GLIELA PUOI PIANTARE SEMPRE

    void plantBomb(int nTiles);

    BomberCollision getHeroCollision();

    // void setMoving(boolean bool);

    void addEnemyKilled(int enemyKilled);

    int getEnemyKilled();

    void setEnemyKilled(int enemyKilled);
    
}
