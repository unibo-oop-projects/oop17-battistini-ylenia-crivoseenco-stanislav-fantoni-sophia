package bzzbomber.model;

/**
 * @author Sophia Fantoni
 */
import java.io.Serializable;

public class Score implements Serializable {

    /**
     * this is a Serializable class, it doesn't need other method because it must
     * write on a file i don't use Pair because it is not serializable
     */
    private static final long serialVersionUID = -6829807389711146996L;

    final private String nickName;
    final private int point;

    public Score(final String name, final int score) throws IllegalArgumentException {
        if (score <= 0 || name.isEmpty()) {
            throw new IllegalArgumentException("Score or Name not vaild");
        }
        this.nickName = name;
        this.point = score;
    }

    public Score(final Score sc) {
        this.nickName = sc.getName();
        this.point = sc.getPoint();
    }

    public int getPoint() {
        return this.point;
    }

    public String getName() {
        return this.nickName;
    }

    public String toString() {
        return this.nickName + " " + this.point + "\n";
    }
}
