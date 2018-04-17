package bzzbomber.test;

import bzzbomber.model.Model;
import bzzbomber.model.entities.BzzBomber;
import bzzbomber.model.entities.BzzBomberImpl;
import bzzbomber.model.entities.Explosion;
import bzzbomber.model.entities.Block;

import bzzbomber.model.utilities.Direction;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.awt.Point;
import java.util.HashSet;
import java.util.Set;

import org.junit.Test;

public class TestEntities {

    private Model model = new Model();
    Point point = new Point(1, 1);
    private BzzBomber bomberman;

    @Test
    public void testPlantBomb() {
        this.bomberman = new BzzBomberImpl(this.point, this.model);
        this.bomberman.plantBomb(this.model.getAllBombs());
        assertTrue(this.model.getAllBombs().size() == 1);
        this.bomberman.move(Direction.RIGHT, this.model.getAllBlock(), this.model.getAllBombs(),
                this.model.getAllInsects());
        this.bomberman.plantBomb(this.model.getAllBombs());
        assertTrue(this.model.getAllBombs().size() != 2);
        assertTrue(this.model.getAllBombs().stream().findFirst().get().getPosition().equals(this.point));
    }

    @Test
    public void testExplosion() {
        Explosion expl = new Explosion(this.point, this.model);
        int size = this.model.getAllBlock().size();
        this.model.getAllBlock().add(new Block(this.point));

        expl.decrement();
        assertEquals
        
        (this.model.getAllBlock().size(), size);
    }

}
