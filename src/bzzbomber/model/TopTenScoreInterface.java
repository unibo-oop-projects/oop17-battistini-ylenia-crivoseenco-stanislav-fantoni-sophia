package bzzbomber.model;

import java.util.List;

public interface TopTenScoreInterface {
	
	void addScore(final Score score);
	
	List<Score> getScores();
	
	void saveOnFile(String fileName);

	void resetClassific();
}
