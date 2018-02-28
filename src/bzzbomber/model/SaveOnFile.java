package bzzbomber.model;

import java.util.List;

public interface SaveOnFile {
	
	/**
	 * 
	 * @param score
	 */
	void saveScoreOnFile(final Score score);
	
	/**
	 * to save only the best 10 Scores
	 * @return
	 */
	List<Score> getTenBestScores();
	
	
	/**
	 * to create the file
	 * @param nameFile
	 */
	void createFile (final String nameFile);
}
