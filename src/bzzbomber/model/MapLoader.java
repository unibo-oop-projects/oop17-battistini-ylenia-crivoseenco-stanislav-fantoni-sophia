
package bzzbomber.model;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

import bzzbomber.model.utilities.Position;
import bzzbomber.model.utilities.PositionImpl;

/**
 *
 */
public final class MapLoader {

    private MapLoader() {

    }

    /**
     * @param path to the map file
     * @return loaded map
     */
    public static Map loadMap(final String path) {
        Map gameMap = null;
        try {
            final InputStream in = MapLoader.class.getResourceAsStream(path);
            final BufferedReader br = new BufferedReader(new InputStreamReader(in));

            final int numRows = Integer.parseInt(br.readLine());
            final int numCols = Integer.parseInt(br.readLine());
            gameMap = new MapImpl(numRows, numCols);

            final String delims = "\\s+";
            for (int row = 0; row < numRows; row++) {
                final String line = br.readLine();
                final String[] tokens = line.split(delims);
                if (tokens != null) {
                    for (int col = 0; col < numCols; col++) {
                        final int entityToDecode = Integer.parseInt(tokens[col]);
                        final Position p = new PositionImpl(col, row);
                        gameMap.addEntity(p, new Ground(new PositionImpl(col, row)));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return gameMap;
    }

}
