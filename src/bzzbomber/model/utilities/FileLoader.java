
package bzzbomber.model.utilities;

import java.awt.Point;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/**
 *
 */
public final class FileLoader {

    private FileLoader() {

    }

    /**
     * @param path to the file
     * @param totalW total width to make calculations from
     * @param totalH total height to make calculations from
     * @param partialW percentage of width of total
     * @param partialH percentage of height of total
     * @param totalRows total rows
     * @param totalCols total cols
     * @return point
     */
    public static Point loadStartPositionBomber(final String path, final int totalW, final int totalH,
            final double partialW, final double partialH, final int totalRows, final int totalCols) {

        final Point position = new Point(0, 0);
        try {
            final InputStream in = FileLoader.class.getResourceAsStream(path);
            final BufferedReader br = new BufferedReader(new InputStreamReader(in));

            Integer startX = Integer.valueOf(br.readLine());
            Integer startY = Integer.valueOf(br.readLine());

            startX = Integer.valueOf((int) (startX * ((totalW * partialW) / totalCols)));
            startY = Integer.valueOf((int) (startY * ((totalH * partialH) / totalRows)));

            position.setLocation(new Point(startX.intValue(), startY.intValue()));
            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return position;
    }

    /**
     * @param path to the file
     * @param totalW total width to make calculations from
     * @param totalH total height to make calculations from
     * @param partialW percentage of width of total
     * @param partialH percentage of height of total
     * @param totalRows total rows
     * @param totalCols total cols
     * @return point
     */
    public static List<Point> loadStartPositionsEntities(final String path, final int totalW, final int totalH,
            final double partialW, final double partialH, final int totalRows, final int totalCols) {
        final List<Point> positions = new ArrayList<>();
        try {
            final InputStream in = FileLoader.class.getResourceAsStream(path);
            final BufferedReader br = new BufferedReader(new InputStreamReader(in));

            final String firstLine = br.readLine(); 
            if (firstLine != null && firstLine.equals("[")) {
                final String delims = "\\,";
                final int pairLen = 2;
                String tmpLine = br.readLine();
                while (!tmpLine.equals("]")) {
                    if (tmpLine != null) {
                        final String[] pairXY = tmpLine.split(delims);
                        if (pairXY != null && pairXY.length == pairLen) {

                            Integer startX = Integer.valueOf(pairXY[0]);
                            Integer startY = Integer.valueOf(pairXY[1]);

                            startX = Integer.valueOf((int) (startX * ((totalW * partialW) / totalCols)));
                            startY = Integer.valueOf((int) (startY * ((totalH * partialH) / totalRows)));

                            positions.add(new Point(startX.intValue(), startY.intValue()));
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
