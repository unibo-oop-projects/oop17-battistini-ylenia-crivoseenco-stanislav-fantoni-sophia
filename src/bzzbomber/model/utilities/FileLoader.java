
package bzzbomber.model.utilities;

import java.awt.Point;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/**
 * This class load a bomber's position and entity's position. Also loading map
 * and set map's columns and rows.
 */

public final class FileLoader {

    private FileLoader() {

    }

    /**
     * This method set bomber's position'll reading to file.
     * 
     * @param path
     *            file's path.
     * @param tileW
     *            tile width
     * @param tileH
     *            tile height
     * @return position of tile
     */
    public static Point loadStartPositionBomber(final String path, final int tileW, final int tileH) {

        final Point position = new Point(0, 0);
        try {
            final InputStream in = FileLoader.class.getResourceAsStream(path);
            final BufferedReader br = new BufferedReader(new InputStreamReader(in));

            Integer startX = Integer.valueOf(br.readLine());
            Integer startY = Integer.valueOf(br.readLine());

            startX = Integer.valueOf((int) (startX * tileW));
            startY = Integer.valueOf((int) (startY * tileH));

            position.setLocation(new Point(startX.intValue(), startY.intValue()));
            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return position;
    }

    /**
     * This method read an entities's positions and set that.
     * 
     * @param path
     *            is the path of file
     * @param tileW
     *            tile width
     * @param tileH
     *            tile height
     * @return position of tile
     */
    public static List<Point> loadStartPositionsEntities(final String path, final int tileW, final int tileH) {
        final List<Point> positions = new ArrayList<>();
        try {
            final InputStream in = FileLoader.class.getResourceAsStream(path);
            final BufferedReader br = new BufferedReader(new InputStreamReader(in));

            final String firstLine = br.readLine();
            if (firstLine != null && firstLine.equals("[")) {
                final String delims = "\\,";
                final int pairLen = 2;
                String tmpLine = br.readLine();
                while (tmpLine != null && !tmpLine.equals("]")) {
                    if (tmpLine != null) {
                        final String[] pairXY = tmpLine.split(delims);
                        if (pairXY != null && pairXY.length == pairLen) {

                            Integer startX = Integer.valueOf(pairXY[0]);
                            Integer startY = Integer.valueOf(pairXY[1]);

                            startX = Integer.valueOf((int) (startX * tileW));
                            startY = Integer.valueOf((int) (startY * tileH));

                            final Point p = new Point(startX.intValue(), startY.intValue());
                            positions.add(p);
                        }
                    }
                    tmpLine = br.readLine();
                }
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return positions;
    }

    /**
     * This method read a file and create a new map.
     * 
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

    /**
     * This method read a file and set map's columns and rows.
     * 
     * @param path
     *            path to file
     * @return map dimension
     */
    public static Pair<Integer, Integer> loadMapDimension(final String path) {
        Pair<Integer, Integer> mapDimension = null;
        try {
            final InputStream in = FileLoader.class.getResourceAsStream(path);
            final BufferedReader br = new BufferedReader(new InputStreamReader(in));

            final int numRows = Integer.parseInt(br.readLine());
            final int numCols = Integer.parseInt(br.readLine());

            mapDimension = new Pair<>(Integer.valueOf(numRows), Integer.valueOf(numCols));

            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return mapDimension;
    }

}
