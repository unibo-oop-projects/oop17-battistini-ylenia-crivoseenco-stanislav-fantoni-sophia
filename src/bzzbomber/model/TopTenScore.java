package bzzbomber.model;

import java.util.LinkedList;
import java.util.List;

public class TopTenScore implements TopTenScoreInterface {

	private static final int MAXNUM = 10;
	private List<Score> list;
	
	public TopTenScore() {
		this.list = new LinkedList<>(); 
	}
	
	@Override
	public void addScore(Score score) {
		this.list.add(score);
		this.list.sort((a,b)->a.getPoint()-b.getPoint());
	}

	@Override
	public List<Score> getScores() {
		setBestScore();
		return list;
	}

	@Override
	public void saveOnFile(String fileName) {
		// TODO Auto-generated method stub
	}
	
	private void setBestScore() {
		while(this.list.size() > this.MAXNUM) {
			list.remove(list.size());
		}
	}

	@Override
	public void resetClassific() {
		while(list.size()!=0) {
			list.remove(0);
		}
	}

	
}