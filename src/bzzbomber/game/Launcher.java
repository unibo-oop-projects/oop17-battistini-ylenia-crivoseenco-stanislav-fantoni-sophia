package bzzbomber.game;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;

import bzzbomber.model.Tile;
import bzzbomber.model.TileImg;
import bzzbomber.model.TileImpl;
import bzzbomber.model.TileType;

/**
 *
 */
public class Launcher {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Test image");
        frame.setSize(1024, 500);
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        Canvas canvas = new Canvas();
        canvas.setSize(100, 100);

        frame.add(canvas, BorderLayout.CENTER);
        frame.setVisible(true);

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
}
