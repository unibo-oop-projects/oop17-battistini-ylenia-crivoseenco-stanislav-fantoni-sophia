/**
 * @author Sophia Fantoni
 */
package bzzbomber.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.WindowConstants;
import javax.swing.border.TitledBorder;

import bzzbomber.model.Score;
import bzzbomber.model.TopTenScore;
import bzzbomber.model.TopTenScoreInterface;

public class StatisticMenu extends JFrame {

    /**
     * 
     */
    private static final long serialVersionUID = -7121137179315469193L;
    private static final double WIDTH = 0.4;
    private static final double HEIGHT = 0.35;
    private static final int NUM_COLUMN = 3;

    private final Dimension sizeScreen = Toolkit.getDefaultToolkit().getScreenSize();
    private final Optional<JFrame> frame; /* FORSE NON OPTIONAL */
    private final TopTenScoreInterface topScore = new TopTenScore();

    public StatisticMenu() {

        List<Score> bestScores = new ArrayList<>();
        topScore.readFromFile("testReadWrite.txt"); /* DOVRA' ESSERE saveScore.txt */
        System.out.println(topScore.getScore());
        bestScores = topScore.getScore();

        frame = Optional.of(new JFrame("The best top ten score"));
        this.frame.get().setSize((int) (this.sizeScreen.getWidth() * WIDTH),
                (int) (this.sizeScreen.getHeight() * HEIGHT));
        this.frame.get().setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        /* creo il pannello per mettere la tabella */
        final JPanel panelTTS = new JPanel(new GridLayout(1, StatisticMenu.NUM_COLUMN));
        panelTTS.setBorder(new TitledBorder("Top Ten Player"));

        /* tabella con 3 colonne A B C */

        final List<StatisticsLine> list = new ArrayList<>();
        int i = 1;
        for (final Score s : bestScores) {
            list.add(new StatisticsLine(i, new Score(s)));
            i++;
        }
        System.out.println(list);
        final JTable table = new JTable(new TableStatistics(list));
        final JScrollPane scroll = new JScrollPane(table);
        panelTTS.add(scroll);

        /* creo il pannello per mettere i bottoni */
        final JPanel panelButtons = new JPanel();
        /* creo i bottoni */
        /* inutile ? */
        final JButton readFF = new JButton("READ FROM FILE");
        final JButton returnMenu = new JButton("Return MENU'");
        final JButton exit = new JButton("Exit");
        panelButtons.add(readFF, BorderLayout.CENTER);
        panelButtons.add(returnMenu, BorderLayout.CENTER);
        panelButtons.add(exit, BorderLayout.CENTER);

        readFF.addActionListener(e -> {
            topScore.readFromFile("testReadWrite.txt");
        });
        returnMenu.addActionListener(e -> {
            // VEDIAMO... this.frame.get();
        });
        exit.addActionListener(e -> {
            System.out.println("Bye bye!");
            System.exit(0);
        });

        this.frame.get().add(panelTTS);
        this.frame.get().add(panelButtons, BorderLayout.SOUTH);
        this.frame.get().getContentPane().add(panelTTS, BorderLayout.CENTER);
        this.frame.get().setResizable(true);
        this.frame.get().setLocationRelativeTo(null);
        this.frame.get()
                .setDefaultCloseOperation(WindowConstants.HIDE_ON_CLOSE); /* così chiude solo finestra, non il gioco */
        this.frame.get().setVisible(true);
    }

    /**
     * è meglio perchè così non sei obbligato a rendere visibile.
     */
    /*
     * public void showStatisticMenu() { if (this.frame.isPresent()) {
     * this.frame.get().setVisible(true); } }
     */

    public static void main(String[] args) {
        new StatisticMenu();
    }
}
