package bzzbomber.model;

import java.io.EOFException;
/**
 * @author Sophia Fantoni
 */
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.StreamCorruptedException;
import java.util.LinkedList;
import java.util.List;

import com.sun.corba.se.impl.io.OptionalDataException;

public class TopTenScore implements TopTenScoreInterface {

    private static final int MAXNUM = 10;
    private final List<Score> list;

    public TopTenScore() {
        this.list = new LinkedList<Score>();
    }

    @Override
    public void addScore(final Score score) {
        this.list.add(score);
    }

    @Override
    public List<Score> getScore() {
        this.list.sort((a, b) -> b.getPoint() - a.getPoint());
        setBestScore();
        return list;
    }

    private void setBestScore() {
        while (this.list.size() > TopTenScore.MAXNUM) {
            list.remove(list.size() - 1);
        }
    }

    @Override
    public void resetClassific() {
        list.clear();
    }

    public boolean isClassificEmpty() {
        return list.isEmpty();
    }

    public String toString() {
        return "\n" + list.get(0).getName() + list.get(0).getPoint();
    }

    public int getMax() {
        return TopTenScore.MAXNUM;
    }

    /**
     * it's OK!
     */
    @Override
    public void saveOnFile(final String fileName) throws IllegalStateException, IOException {
        setBestScore();
        try (ObjectOutputStream os = new ObjectOutputStream(new FileOutputStream(fileName))) {
            for (final Score s : list) {
                os.writeObject(s);
            }
        } catch (InvalidClassException e1) {
            System.out.println("InvalidClassException");
        } catch (StreamCorruptedException e2) {
            System.out.println("StreamCorruptException");
        } catch (OptionalDataException e3) {
            System.out.println("OptionalDataExcception");
        } catch (IOException e4) {
            System.out.println("IOException save on file");
        }

    }

    @Override
    public void readFromFile(final String fileName) {
        try (InputStream in = TopTenScore.class.getResourceAsStream("/saveScore.txt");
                ObjectInputStream is = new ObjectInputStream(in)) {
            for (Object obj = is.readObject(); obj != null; obj = is.readObject()) {
                final Score s = new Score((Score) obj);
                list.add(s);
            }
        } catch (ClassNotFoundException e) {
            System.out.println("ClassNotFound");
        } catch (InvalidClassException e1) {
            System.out.println("InvalidClassException");
        } catch (StreamCorruptedException e2) {
            System.out.println("StreamCorruptException");
        } catch (OptionalDataException e3) {
            System.out.println("OptionalDataExcception");
        } catch (EOFException e4) {
            System.out.println();
        } catch (IOException e4) {
            System.out.println("IOException read from file");
        }
        setBestScore();
    }

}