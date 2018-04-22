package bzzbomber.model;

import java.io.IOException;
import java.util.List;

public interface TopTenScoreInterface {
    /**
     * Add at the list a new Score(name, point).
     * 
     * @param score
     */
    void addScore(final Score score);

    /**
     * It orderes the list from hight to lower points and returns only the best
     * score
     * 
     * @return 
     */
    List<Score> getScore();

    /**
     * 
     * @param fileName
     * @throws IllegalStateException
     * @throws IOException
     */
    void saveOnFile(String fileName) throws IllegalStateException, IOException;

    /**
     * 
     */
    void resetClassific();

    /**
     * 
     * @param fileName
     */
    void readFromFile(String fileName);
}
