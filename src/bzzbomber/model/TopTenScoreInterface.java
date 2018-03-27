package bzzbomber.model;

/**
 * @author Sophia Fantoni
 */
import java.io.IOException;
import java.util.List;

public interface TopTenScoreInterface {
    /**
     * 
     * @param score
     */
    void addScore(final Score score);

    /**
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
