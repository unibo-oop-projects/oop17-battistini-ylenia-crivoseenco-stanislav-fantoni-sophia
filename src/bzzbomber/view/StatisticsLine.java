/**
 * 
 */
package bzzbomber.view;

import bzzbomber.model.Score;

/**
 * @author Sophia Fantoni this class represents one row of the table
 */
public class StatisticsLine {

    private int position;
    private String nickName;
    private int score;

    public StatisticsLine(final int pos, final Score score) {
        this.setPosition(pos);
        this.setNickName(score.getName());
        this.setScore(score.getPoint());
    }

    public String getNickName() {
        return nickName;
    }

    private void setNickName(final String nickName) {
        this.nickName = nickName;
    }

    public int getScore() {
        return score;
    }

    private void setScore(final int score) {
        this.score = score;
    }

    public int getPosition() {
        return position;
    }

    private void setPosition(final int position) {
        this.position = position;
    }

}
