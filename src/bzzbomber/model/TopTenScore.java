package bzzbomber.model;

import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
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
	
	
	/**
	 * it's OK!
	 */
	@Override
	public void saveOnFile(final String fileName) throws IllegalStateException, IOException {
		setBestScore();		
		try ( BufferedWriter w = new BufferedWriter(new FileWriter(fileName))){
			for (Score s : this.list) {
				w.write(s.getName());
				w.write("  ");
				w.write(String.valueOf(s.getPoint()));
				w.newLine();
			}
		}
	}
	
	@Override
	public void readFromFile(final String fileName) {
		int c;
		try (DataInputStream in = new DataInputStream(new FileInputStream(fileName))) {
			while((c = in.read()) != -1) {
				final String name = in.readUTF();
				final int score = in.readInt();
				System.out.println(name + score);
				list.add(new Score(name, score));
			}
		} catch (final Exception e) {
			
		}
		setBestScore();
	}
}