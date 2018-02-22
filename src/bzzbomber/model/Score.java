package bzzbomber.model;

import java.io.Serializable;

public class Score implements Serializable {

	/**
	 * this is a Serializable class, it doesn't need other method because it must write on a file
	 */
	private static final long serialVersionUID = -6829807389711146996L;
	
	final private String nickName;
	final private int score;
	
	public Score (final String name, final int score) {
		this.nickName = name;
		this.score = score;
	}
	
	public String toString() {
		return this.nickName + ":   " + this.score;
	}

}
