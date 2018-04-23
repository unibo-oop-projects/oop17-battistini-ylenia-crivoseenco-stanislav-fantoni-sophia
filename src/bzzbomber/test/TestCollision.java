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

public class TestCollision {

    private final Model model = new Model();
    private Insects insect;
    private BzzBomber hero;
   

    @Test
    public void testBombCollision() {
        final Bomb bomb = new Bomb(new Point(1, 4));
        this.hero = new BzzBomberImpl(new Point(1, 4), this.model);
        Assert.assertTrue(this.hero.getCollisionBox().intersects(bomb.getCollisionBox()));
        this.insect = new InsectsImpl(new Point(2, 4), this.model);
        this.insect.move(Direction.UP);
        Assert.assertTrue((this.insect.getCollisionBox().intersects(bomb.getCollisionBox())));

    }

    @Test
    public void testBlockCollision() {
        final Block block;
        block= new Block(new Point(1, 6));
        this.hero = new BzzBomberImpl(new Point(1, 6), this.model);
        Assert.assertTrue(this.hero.getCollisionBox().intersects(block.getCollisionBox()));
        this.insect = new InsectsImpl(new Point(1, 5), this.model);
        this.insect.move(Direction.DOWN);
        Assert.assertTrue((this.insect.getCollisionBox().intersects(block.getCollisionBox())));
    }

    @Test
    public void testWallCollision() {
        FileLoader.loadMap( "/Map/level1.map");
        this.hero = new BzzBomberImpl(new Point(1, 1), this.model);
        this.hero.move(Direction.LEFT);
        Assert.assertTrue(this.model.getCurrentLevel().intersectsWithWall(this.hero.getCollisionBox()));
        this.hero.move(Direction.UP);
        Assert.assertTrue(this.model.getCurrentLevel().intersectsWithWall(this.hero.getCollisionBox()));
        this.insect = new InsectsImpl(new Point(1, 5), this.model);
        this.insect.move(Direction.UP);
        Assert.assertTrue(this.model.getCurrentLevel().intersectsWithWall(this.insect.getCollisionBox()));
    }

    @Test
    public void testInsectsCollision() {

        this.hero = new BzzBomberImpl(new Point(1, 2), this.model);
        this.insect = new InsectsImpl(new Point(1, 1), this.model);
        this.hero.move(Direction.LEFT);
        Assert.assertTrue(this.hero.getCollisionBox().intersects(this.insect.getCollisionBox()));
    }

    @Test
    public void testDoorCollision() {
        final Door door= new Door(new Point(2,4));
        this.hero = new BzzBomberImpl(new Point(1, 4), this.model);
        this.hero.move(Direction.DOWN);
        Assert.assertTrue(this.hero.getCollisionBox().intersects(door.getCollisionBox()));
        this.insect = new InsectsImpl(new Point(3, 4), this.model);
        this.insect.move(Direction.UP);
        Assert.assertTrue(this.hero.getCollisionBox().intersects(door.getCollisionBox()));
    }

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
