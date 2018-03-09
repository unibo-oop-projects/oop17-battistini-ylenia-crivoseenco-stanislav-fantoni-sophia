package bzzbomber.model;

import java.io.IOException;
import java.util.List;

public interface TopTenScoreInterface {
	
	void addScore(final Score score);
	
	List<Score> getScores();
	
	void saveOnFile(String fileName) throws IllegalStateException, IOException;

	void resetClassific();
	
	void readFromFile(String fileName);
}
