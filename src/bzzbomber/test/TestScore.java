package bzzbomber.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

import org.junit.Test;

import bzzbomber.model.Score;
import bzzbomber.model.TopTenScore;


public class TestScore {

    private static final int SCORE1 = 100;
    private static final int SCORE2 = -5;
    private static final int SCORE3 = 1;
    private static final int SCORE4 = 2;
    private static final int SCORE5 = 5;

    private Score s;
    private final TopTenScore list = new TopTenScore();

    private static final String path = System.getProperty("user.home")
            + System.getProperty("file.separator")
            + "testReadWrite.txt";

    /**
     * Test for exception.
     */
    @Test
    public void testException() {
        System.out.println("Try to create Score with wrong argument");
        try {
            s = new Score("", TestScore.SCORE1);
            System.out.println("The name is empty!");
        } catch (final Exception e) {
            System.out.println("First failed, OK!");
        }
        try {
            s = new Score("Win", TestScore.SCORE2);
            System.out.println("The score is negative!");
        } catch (final Exception e) {
            System.out.println("Second failed, OK!");
        }
    }

    /**
     * Test for add score.
     * 
     * @throws IllegalStateException
     *             Exception of illegal state.
     * @throws IOException
     *             Exception of I/O operation..
     * 
     */
    @Test
    public void testAdd() throws IllegalStateException, IOException {
        list.addScore(new Score("Giovanni", TestScore.SCORE3));
        s = new Score("Marco", TestScore.SCORE4);
        list.addScore(s);
        list.addScore(new Score("Luca", TestScore.SCORE5));
        final List<Score> list2 = new LinkedList<>();
        list2.add(new Score("Luca", TestScore.SCORE5));
        list2.add(new Score("Marco", TestScore.SCORE4));
        list2.add(new Score("Giovanni", TestScore.SCORE3));
        System.out.println(list);
        System.out.println(list2);
        assertEquals(list2, list.getScore());
    }

    /**
     * Test for limit ten score.
     * 
     * @throws IllegalStateException
     *             Exception of illegal state.
     * @throws IOException
     *             Exception of I/O operation..
     * 
     */
    @Test
    public void testLimit() throws IllegalStateException, IOException {
        list.addScore(new Score("Giova", 50));
        list.addScore(new Score("Marc", 200));
        list.addScore(new Score("Lucas", 100));
        list.addScore(new Score("Marco", 1));
        list.addScore(new Score("Francesco", 7));
        list.addScore(new Score("Claudio", 9));
        list.addScore(new Score("Nicola", 4));
        list.addScore(new Score("Alessio", 500));
        list.addScore(new Score("Michele", 100));
        list.addScore(new Score("Mirco", 20));
        list.addScore(new Score("Andrea", 900));
        list.saveOnFile(path);
        System.out.println(list.getScore());
        assertEquals(list.getScore().size(), list.getMax());
    }

    /**
     * Test for read and write in file.
     */
    @Test
    public void testReadWriteFile() {
        list.readFromFile(path);
        System.out.println("Read" + list + "\n\n");

    }

    /**
     * Test for remove score.
     */
    @Test
    public void testRemove() {
        this.list.resetClassific();
        assertTrue(list.isClassificEmpty());
    }

    @Test
    public void testReadFromFIle() {

    }

}
