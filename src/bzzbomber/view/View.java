
package bzzbomber.view;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;

/**
 *
 */
public class View {

    private JFrame frame;
    private String title;
    private int width;
    private int heigth;

    /**
     * @param title 
     * @param w 
     * @param h 
     */
    public View(final String title, final int w, final int h) {
        this.title = title;
        this.width = w;
        this.heigth = h;

        this.initView();

        Canvas canvas = new Canvas();
        canvas.setSize(100, 100);

        frame.add(canvas, BorderLayout.CENTER);

        Tile wall = new TileImpl(TileImg.WALL.getVal().getSecond(), TileType.NONPASSABLE);
        Tile ground = new TileImpl(TileImg.GROUND.getVal().getSecond(), TileType.NONPASSABLE);
        Tile stone = new TileImpl(TileImg.STONE.getVal().getSecond(), TileType.NONPASSABLE);
        Tile door = new TileImpl(TileImg.DOOR.getVal().getSecond(), TileType.NONPASSABLE);

        List<Tile> tileList = new ArrayList<>();
        tileList.add(wall);
        tileList.add(ground);
        tileList.add(stone);
        tileList.add(door);

        Graphics g = canvas.getGraphics();
        g.setColor(new Color(255,0,0));
        tileList.stream().forEach(tile -> {
            int index = tileList.indexOf(tile);
            g.drawImage(tile.getImage(), index * TileImpl.WIDTH, 0, TileImpl.WIDTH, TileImpl.HEIGHT, null);
        });
    }

    private void initView() {
        frame = new JFrame(this.title);
        frame.setSize(this.width, this.heigth); 
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());
        frame.setVisible(true);
    }

}
