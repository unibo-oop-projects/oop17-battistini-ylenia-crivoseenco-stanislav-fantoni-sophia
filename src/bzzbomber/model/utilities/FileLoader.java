
package bzzbomber.model.utilities;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

import bzzbomber.model.Map;
import bzzbomber.model.MapImpl;
import bzzbomber.view.TileImg;
import bzzbomber.view.TileImpl;

/**
 *
 */
public final class FileLoader {

    private FileLoader() {

    }

    /**
     * @param path to the map file
     * @return position
     */
    public static Position<Number> loadStartPositionBomber(final String path) {
        final Position<Number> position = new PositionFloatImpl(0.0f, 0.0f);
        try {
            final InputStream in = FileLoader.class.getResourceAsStream(path);
            final BufferedReader br = new BufferedReader(new InputStreamReader(in));

            // Just ignore first two rows
            br.readLine();
            br.readLine();

            final Float startX = Float.valueOf(br.readLine());
            final Float startY = Float.valueOf(br.readLine());

            position.setX(startX);
            position.setY(startY);
            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return position;
    }

    /**
     * @param path to the map file
     * @return loaded map
     */
    public static Map loadMap(final String path) {
        Map gameMap = null;
        try {
            final InputStream in = FileLoader.class.getResourceAsStream(path);
            final BufferedReader br = new BufferedReader(new InputStreamReader(in));

            final int numRows = Integer.parseInt(br.readLine());
            final int numCols = Integer.parseInt(br.readLine());

            // Skip two lines
            br.readLine();
            br.readLine();

            gameMap = new MapImpl(numRows, numCols);

            final String delims = "\\s+";
            for (int row = 0; row < numRows; row++) {
                final String line = br.readLine();
                if (line != null) {
                    final String[] tokens = line.split(delims);
                    if (tokens != null) {
                        for (int col = 0; col < numCols; col++) {

                            final int tileToDecode = Integer.parseInt(tokens[col]);
                            TileImg tile = null;
                            for (final TileImg tmpTile : TileImg.values()) {
                                if (tmpTile.getVal().getFirst() == tileToDecode) {
                                    tile = tmpTile; 
                                }
                            }

                            final Position<Number> p = new PositionIntImpl(col, row);
                            gameMap.addTile(
                                    p,
                                    new TileImpl(
                                            tile.getVal().getSecond().getFirst(),
                                            tile.getVal().getSecond().getSecond()
                                            )
                                    );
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
