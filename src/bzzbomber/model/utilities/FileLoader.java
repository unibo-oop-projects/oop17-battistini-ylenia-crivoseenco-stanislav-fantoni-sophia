
package bzzbomber.model.utilities;

import java.awt.geom.Point2D;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 *
 */
public final class FileLoader {

    private FileLoader() {

    }

    /**
     * @param path
     *            to the map file
     * @return position
     */
    public static Point2D loadStartPositionBomber(final String path) {
        final Point2D position = new Point2D.Float(0.0f, 0.0f);
        try {
            final InputStream in = FileLoader.class.getResourceAsStream(path);
            final BufferedReader br = new BufferedReader(new InputStreamReader(in));

            final Float startX = Float.valueOf(br.readLine());
            final Float startY = Float.valueOf(br.readLine());

            position.setLocation(new Point2D.Float(startX, startY));
            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return position;
    }

    /**
     * @param path
     *            to the map file
     * @return loaded map
     */
    public static int[][] loadMap(final String path) {
        int[][] gameMap = null;
        try {
            final InputStream in = FileLoader.class.getResourceAsStream(path);
            final BufferedReader br = new BufferedReader(new InputStreamReader(in));

            final int numRows = Integer.parseInt(br.readLine());
            final int numCols = Integer.parseInt(br.readLine());

            gameMap = new int[numRows][numCols];

            final String delims = "\\s+";
            for (int row = 0; row < numRows; row++) {
                final String line = br.readLine();
                if (line != null) {
                    final String[] tokens = line.split(delims);
                    if (tokens != null) {
                        for (int col = 0; col < numCols; col++) {
                            final int value = Integer.parseInt(tokens[col]);
                            gameMap[row][col] = value;
                        }
                    }
                }
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return gameMap;
    }

}
