package bzzbomber.model;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

public class TopTenScore implements TopTenScoreInterface {

	private static final int MAXNUM = 10;
	private final List<Score> list;
	
	public TopTenScore() {
		this.list = new LinkedList<Score>(); 
	}
	
	@Override
	public void addScore(final Score score) {
		this.list.add(score);
		this.list.sort((a,b)->b.getPoint()-a.getPoint());
	}

	@Override
	public List<Score> getScores() {
		setBestScore();
		return list;
	}

	@Override
	public void saveOnFile(String fileName) throws IllegalStateException, IOException {
		setBestScore();
		try (DataOutputStream out = new DataOutputStream(new FileOutputStream(fileName))) {
			for (Score s : list) {
				out.writeUTF(s.getName());
				out.writeUTF(":  ");
				out.writeUTF(Integer.toString(s.getPoint()));
			}
		} catch (final Exception e) {
			
		}
	}
	
	private void setBestScore() {
		while(this.list.size() > TopTenScore.MAXNUM) {
			list.remove(list.size()-1);
		}
	}

	@Override
	public void resetClassific() {
		while(!list.isEmpty()) {
			list.remove(0);
		}
	}

	public boolean isClassificEmpty() {
		return list.isEmpty();
	}
	
	public String toString() {
		return this.list.toString();
	}
	
	protected int getMax() {
		return TopTenScore.MAXNUM;
	}
	
}