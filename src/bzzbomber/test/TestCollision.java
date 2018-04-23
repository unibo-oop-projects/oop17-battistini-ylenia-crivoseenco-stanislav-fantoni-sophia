package bzzbomber.test;

import org.junit.Assert;
import org.junit.Test;
import java.awt.Point;
import java.util.Optional;
import java.util.Set;
import bzzbomber.controller.collision.BomberCollision;
import bzzbomber.controller.collision.InsectCollision;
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

public class TestCollision {

	private Model model;
	private BomberCollision heroCollision;
	private InsectCollision insectCollision;
	private Insects insect;
	private final Set<Block> blockSet = this.model.getAllBlock();
	private final Set<Bomb> bombSet = this.model.getAllBombs();
	private final Optional<Door> doorSet = this.model.getDoor();
	private BzzBomber hero;

	@Test
	public void testBombCollision() {

		this.bombSet.add(new Bomb(new Point(1, 4)));
		this.hero = new BzzBomberImpl(new Point(1, 3), this.model);
		this.hero.plantBomb(this.bombSet);
		this.hero.move(Direction.RIGHT, this.blockSet, this.bombSet, this.model.getAllInsects());
		Assert.assertTrue(this.heroCollision.bombCollision(this.bombSet));
		this.insect = new InsectsImpl(new Point(2, 4), this.model);
		this.insect.move(Direction.UP);
		Assert.assertTrue((this.insectCollision.bombCollision(this.bombSet)));

	}

	@Test
	public void testBlockCollision() {

		this.blockSet.add(new Block(new Point(1, 6)));
		this.hero = new BzzBomberImpl(new Point(2, 7), this.model);
		this.hero.move(Direction.UP, this.blockSet, this.bombSet, this.model.getAllInsects());
		this.hero.move(Direction.LEFT, this.blockSet, this.bombSet, this.model.getAllInsects());
		Assert.assertTrue(this.heroCollision.blockCollision(this.blockSet));
		this.insect = new InsectsImpl(new Point(1, 5), this.model);
		this.insect.move(Direction.RIGHT);
		Assert.assertTrue((this.insectCollision.blockCollision(this.blockSet)));
	}

	@Test
	public void testWallCollision() {

		this.hero = new BzzBomberImpl(new Point(1, 1), this.model);
		this.hero.move(Direction.LEFT, this.blockSet, this.bombSet, this.model.getAllInsects());
		Assert.assertTrue(this.model.getCurrentLevel().intersectsWithWall(this.hero.getCollisionBox()));
		this.insect = new InsectsImpl(new Point(1, 5), this.model);
		this.insect.move(Direction.UP);
		Assert.assertTrue(this.model.getCurrentLevel().intersectsWithWall(this.insect.getCollisionBox()));
	}

	@Test
	public void testInsectsCollision() {

		this.hero = new BzzBomberImpl(new Point(1, 2), this.model);
		this.insect = new InsectsImpl(new Point(1, 1), this.model);
		this.hero.move(Direction.LEFT, this.blockSet, this.bombSet, this.model.getAllInsects());
		Assert.assertTrue(this.hero.getCollisionBox().intersects(this.insect.getCollisionBox()));
	}

	@Test
	public void testDoorCollision() {
		if (this.doorSet != null) {
			this.hero = new BzzBomberImpl(
					new Point(this.doorSet.get().getPosition().x, this.doorSet.get().getPosition().y + 1), this.model);
			Assert.assertTrue(this.hero.getCollisionBox().intersects(this.doorSet.get().getCollisionBox()));
		}
		Assert.assertFalse(this.hero.getCollisionBox().intersects(this.doorSet.get().getCollisionBox()));
	}

	@Test
	public void testExplosionCollision() {

		final Explosion explosionTest = new Explosion(new Point(4, 3), this.model);
		this.hero = new BzzBomberImpl(new Point(4, 2), this.model);
		this.hero.move(Direction.DOWN, this.blockSet, this.bombSet, this.model.getAllInsects());
		Assert.assertTrue(this.hero.getCollisionBox().intersects(explosionTest.getCollisionBox()));
		this.insect = new InsectsImpl(new Point(3, 2), this.model);
		this.insect.move(Direction.RIGHT);
		this.insect.move(Direction.DOWN);
		Assert.assertTrue(this.insect.getCollisionBox().intersects(explosionTest.getCollisionBox()));
	}

}

