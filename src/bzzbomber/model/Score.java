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

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((nickName == null) ? 0 : nickName.hashCode());
        result = prime * result + point;
        return result;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Score other = (Score) obj;
        if (nickName == null) {
            if (other.nickName != null) {
                return false;
            }
        } else if (!nickName.equals(other.nickName)) {
            return false;
        }
        if (point != other.point) {
            return false;
        } else {
            return true;
        }
    }

}
