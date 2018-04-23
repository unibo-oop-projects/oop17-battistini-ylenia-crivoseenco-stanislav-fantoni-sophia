/**
 * 
 */
package bzzbomber.view;

import bzzbomber.model.Score;

/**
 * this class represents one row of the table
 */
public class StatisticsLine {

    private final int position;
    private final String nickName;
    private final int score;

    public StatisticsLine(final int pos, final Score score) {
        this.position = pos;
        this.nickName = score.getName();
        this.score = score.getPoint();
    }

    public String getNickName() {
        return nickName;
    }

    public int getScore() {
        return score;
    }

    public int getPosition() {
        return position;
    }

}
