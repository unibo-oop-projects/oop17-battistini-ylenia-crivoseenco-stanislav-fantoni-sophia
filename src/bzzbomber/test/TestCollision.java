package bzzbomber.test;

import org.junit.Assert;
import org.junit.Test;
import java.awt.Point;
import bzzbomber.model.Model;
import bzzbomber.model.entities.Block;
import bzzbomber.model.entities.Bomb;
import bzzbomber.model.entities.BzzBomber;
import bzzbomber.model.entities.BzzBomberImpl;
import bzzbomber.model.entities.Door;
import bzzbomber.model.entities.Explosion;
import bzzbomber.model.entities.Insects;
import bzzbomber.model.entities.InsectsImpl;
import bzzbomber.model.utilities.Direction;
import bzzbomber.model.utilities.FileLoader;

/**
 * This class is a test's collision class.
 *
 */
public class TestCollision {

    private final Model model = new Model();
    private Insects insect;
    private BzzBomber hero;

    /**
     * This method test a @BombCollision. I created one @BzzBomber and one insects
     * and one bomb and improve collision.
     */
    @Test
    public void testBombCollision() {
        final Bomb bomb = new Bomb(new Point(1, 4));
        this.hero = new BzzBomberImpl(new Point(1, 4), this.model);
        Assert.assertTrue(this.hero.getCollisionBox().intersects(bomb.getCollisionBox()));
        this.insect = new InsectsImpl(new Point(2, 4), this.model);
        this.insect.move(Direction.UP);
        Assert.assertTrue((this.insect.getCollisionBox().intersects(bomb.getCollisionBox())));

    }

    /**
     * This method test a @BlockCollision. I created one @BzzBomber and one insects
     * and one block and improve collision.
     */
    @Test
    public void testBlockCollision() {
        final Block block;
        block = new Block(new Point(1, 6));
        this.hero = new BzzBomberImpl(new Point(1, 6), this.model);
        Assert.assertTrue(this.hero.getCollisionBox().intersects(block.getCollisionBox()));
        this.insect = new InsectsImpl(new Point(1, 5), this.model);
        this.insect.move(Direction.DOWN);
        Assert.assertTrue((this.insect.getCollisionBox().intersects(block.getCollisionBox())));
    }

    /**
     * This method test a (unbroken block) @WallCollision. I created one @BzzBomber
     * and one @Insects. To set a wall position i read an existed file.
     */
    @Test
    public void testWallCollision() {
        FileLoader.loadMap("/Map/level1.map");
        this.hero = new BzzBomberImpl(new Point(1, 1), this.model);
        this.hero.move(Direction.LEFT);
        Assert.assertTrue(this.model.getCurrentLevel().intersectsWithWall(this.hero.getCollisionBox()));
        this.hero.move(Direction.UP);
        Assert.assertTrue(this.model.getCurrentLevel().intersectsWithWall(this.hero.getCollisionBox()));
        this.insect = new InsectsImpl(new Point(1, 5), this.model);
        this.insect.move(Direction.UP);
        Assert.assertTrue(this.model.getCurrentLevel().intersectsWithWall(this.insect.getCollisionBox()));
    }

    /**
     * This method test a @InsectsCollision. I created one hero and one @Insects and
     * improve collision.
     */
    @Test
    public void testInsectsCollision() {

        this.hero = new BzzBomberImpl(new Point(1, 2), this.model);
        this.insect = new InsectsImpl(new Point(1, 1), this.model);
        this.hero.move(Direction.LEFT);
        Assert.assertTrue(this.hero.getCollisionBox().intersects(this.insect.getCollisionBox()));
    }

    /**
     * This method test a @doorCollision. I created one @BzzBomber and one @Insects
     * and one door and improve collision.
     */
    @Test
    public void testDoorCollision() {
        final Door door = new Door(new Point(2, 4));
        this.hero = new BzzBomberImpl(new Point(1, 4), this.model);
        this.hero.move(Direction.DOWN);
        Assert.assertTrue(this.hero.getCollisionBox().intersects(door.getCollisionBox()));
        this.insect = new InsectsImpl(new Point(3, 4), this.model);
        this.insect.move(Direction.UP);
        Assert.assertTrue(this.hero.getCollisionBox().intersects(door.getCollisionBox()));
    }

    /**
     * This method test an @ExplosionCollision. I created one @BzzBomber and
     * one @Insects and one explosion and improve collision.
     */
    @Test
    public void testExplosionCollision() {

        final Explosion explosionTest = new Explosion(new Point(4, 3), this.model);
        this.hero = new BzzBomberImpl(new Point(4, 2), this.model);
        this.hero.move(Direction.DOWN);
        Assert.assertTrue(this.hero.getCollisionBox().intersects(explosionTest.getCollisionBox()));
        this.insect = new InsectsImpl(new Point(3, 2), this.model);
        this.insect.move(Direction.RIGHT);
        this.insect.move(Direction.DOWN);
        Assert.assertTrue(this.insect.getCollisionBox().intersects(explosionTest.getCollisionBox()));
    }

}
