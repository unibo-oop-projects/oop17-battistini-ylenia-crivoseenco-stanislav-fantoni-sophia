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
import bzzbomber.model.entities.BzzBomberImpl;
import bzzbomber.model.entities.Door;
import bzzbomber.model.entities.Explosion;
import bzzbomber.model.entities.Insects;
import bzzbomber.model.entities.InsectsImpl;
import bzzbomber.model.utilities.Direction;
import bzzbomber.model.utilities.FileLoader;


public class TestCollision {
	
	private Model model;
	private BomberCollision heroCollision;
	private InsectCollision insectCollision; 
	private Set<Bomb> bombSet;
	private Set<Block> blockSet;
	private Set<Explosion> explosionSet;
	private Set<Insects> insects;
	private Optional<Door> door;
	private BzzBomberImpl hero;
	private InsectsImpl insect;
	private int[][] gameMap;
	public static final String[] LEVELS_FILE = new String[] { "/Map/level1.map"};
	
	

	private BzzBomberImpl heroForTest(final Point pos, final Model model) {
		return new BzzBomberImpl(pos, model);
	}

	private InsectsImpl insectsForTest(final Point pos, final Model model) {
		return new InsectsImpl(pos, model);
	}

	private Bomb bombForTest(final Point pos) {
		return new Bomb(pos);
	}

	private Block blockForTest(final Point pos) {
		return new Block(pos);
	}

	private Explosion explosionForTest(final Point pos, final Model model) {
		return new Explosion(pos, model);
	}

	private Door doorForTest(final Point pos) {
		return new Door(pos);
	}
	
	@Test
	public void testBombCollision() {
		this.bombSet.add(this.bombForTest(new Point(1,2)));
		this.hero= this.heroForTest(new Point(1,3), this.model);
		this.hero.move(Direction.LEFT);
		Assert.assertTrue(this.heroCollision.bombCollision(this.bombSet));
		this.insect= this.insectsForTest(new Point(1,1), this.model);
		this.insect.move(Direction.RIGHT);
		Assert.assertTrue(this.insectCollision.bombCollision(this.bombSet));
		
	}
	
	
	@Test
	public void testBlockCollision() {
		this.blockSet.add(this.blockForTest(new Point(2,3)));
		this.hero= this.heroForTest(new Point(1,1), this.model);
		this.hero.move(Direction.RIGHT);
		this.hero.move(Direction.DOWN);
		this.hero.move(Direction.DOWN);
		Assert.assertTrue(this.heroCollision.blockCollision(this.blockSet));
		this.insect= this.insectsForTest(new Point(2,4), this.model);
		this.insect.move(Direction.UP);
		Assert.assertTrue(this.insectCollision.blockCollision(this.blockSet));
	}
	
	@Test
	public void testWallCollision() {
		this.gameMap = FileLoader.loadMap(LEVELS_FILE[1]);
		this.hero= this.heroForTest(new Point(1,1), this.model);
		this.hero.move(Direction.DOWN);
		Assert.assertTrue(this.model.getCurrentLevel().intersectsWithWall(this.hero.getCollisionBox()));
		this.insect= this.insectsForTest(new Point(2,5), this.model);
		this.insect.move(Direction.RIGHT);
		Assert.assertTrue(this.insectCollision.blockCollision(this.blockSet));
	}
	
	
	@Test
	public void testInsectsCollision() {
		this.insects.add(this.insectsForTest(new Point(2,1), this.model));
		this.hero= this.heroForTest(new Point(1,1), this.model);
		this.hero.move(Direction.RIGHT);
		Assert.assertTrue(this.heroCollision.insectsCollision(this.insects));
		this.insect= this.insectsForTest(new Point(2,4), this.model);
		this.hero= this.heroForTest(new Point(2,3), this.model);
		this.insect.move(Direction.LEFT);
		Assert.assertTrue(this.insectCollision.heroCollision(this.hero));
	}
	
	@Test
	public void testDoorCollision() {
		//this.door.(this.doorForTest(new Point (16,16)));
		this.hero= this.heroForTest(new Point(15,16), this.model);
		this.hero.move(Direction.RIGHT);
		//Assert.assertTrue(this.heroCollision.openDoorCollision(this.explosionSet));
	}
	
	
	@Test
	public void testExplosionCollision() {
		this.explosionSet.add(this.explosionForTest(new Point(4,3), this.model));
		this.hero= this.heroForTest(new Point(4,5), this.model);
		this.hero.move(Direction.UP);
		this.hero.move(Direction.UP);
		Assert.assertTrue(this.heroCollision.explosionCollision(this.explosionSet));
		this.insect= this.insectsForTest(new Point(4,1), this.model);
		this.insect.move(Direction.DOWN);
		this.insect.move(Direction.DOWN);
		Assert.assertTrue(this.insectCollision.explosionCollision(this.explosionSet));
	}
	
}


}
