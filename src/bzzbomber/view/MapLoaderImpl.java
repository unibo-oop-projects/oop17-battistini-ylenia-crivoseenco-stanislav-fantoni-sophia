
package bzzbomber.view;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

import bzzbomber.model.utilities.Position;
import bzzbomber.model.utilities.PositionImpl;

/**
 *
 */
public class MapLoaderImpl implements MapLoader {
    private GameField gameMap;

    @Override
    public void loadMap(final String path) {
        try {
            final InputStream in = getClass().getResourceAsStream(path);
            final BufferedReader br = new BufferedReader(new InputStreamReader(in));

            int numCols = Integer.parseInt(br.readLine());
            int numRows = Integer.parseInt(br.readLine());
            this.gameMap = new GameFieldImpl(numCols, numRows);

            String delims = "\\s+";
            for (int row = 0; row < numRows; row++) {
                String line = br.readLine();
                String[] tokens = line.split(delims);
                for (int col = 0; col < numCols; col++) {
                    int tileToDecode = Integer.parseInt(tokens[col]);
                    String pathToTile = null;
                    for (TileImg tile : TileImg.values()) {
                        if (tile.getVal().getFirst() == tileToDecode) {
                            pathToTile = tile.getVal().getSecond();
                            break;
                        }
                    }
                    final Tile tileToInsert = new TileImpl(pathToTile, TileType.NONPASSABLE);
                    final Position tilePosition = new PositionImpl(row, col);
                    this.gameMap.addTile(tilePosition, tileToInsert);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public GameField getMap() {
        return this.gameMap;
    }

}
