/**
 *@author Sophia Fantoni
 */
package bzzbomber.view.menu;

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
import bzzbomber.view.StatisticsLine;
import bzzbomber.view.TableStatistics;
import bzzbomber.view.utilities.MenuFactory;

public class StatisticMenu implements Menu {

    /**
     * 
     */
    private static final long serialVersionUID = -7121137179315469193L;

    private static final int NUM_COLUMN = 3; /* NON SERVE ??? */

    private final MenuFactory menu;
    private final JFrame frame; /* ABBIAMO ESCLUSO OPTIONAL */
    private final TopTenScoreInterface topScore = new TopTenScore();

    public StatisticMenu() {

        menu = new MenuFactory();
        frame = menu.createBasicFrame();
        List<Score> bestScores = new ArrayList<>();
        topScore.readFromFile("testReadWrite.txt"); /* DOVRA' ESSERE saveScore.txt */
        System.out.println(topScore.getScore());
        bestScores = topScore.getScore();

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

        this.frame.add(panelTTS);
        this.frame.add(panelButtons, BorderLayout.SOUTH);
        this.frame.getContentPane().add(panelTTS, BorderLayout.CENTER);
        this.frame.setResizable(true);
        this.frame.setLocationRelativeTo(null);
        // this.frame.setDefaultCloseOperation(WindowConstants.HIDE_ON_CLOSE); /* così
        // chiude solo finestra, non il gioco */ this.frame.get().setVisible(true);
        /* valuto! */
    }

    /**
     * è meglio perchè così non sei obbligato a rendere visibile.
     */

    public void show() {

        this.frame.setVisible(true);

    }

}
