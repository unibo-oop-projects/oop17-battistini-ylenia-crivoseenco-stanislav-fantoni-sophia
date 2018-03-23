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

    private final MenuFactory menuFactory;
    private final JFrame frame; /* ABBIAMO ESCLUSO OPTIONAL */
    private final TopTenScoreInterface topScore = new TopTenScore();

    public StatisticMenu() {

        menuFactory = new MenuFactory();
        frame = menuFactory.createBasicFrame();
        List<Score> bestScores = new ArrayList<>();
        topScore.readFromFile("testReadWrite.txt"); /* DOVRA' ESSERE saveScore.txt */
        System.out.println(topScore.getScore()); /*da togliere*/
        bestScores = topScore.getScore();

        /* creo il pannello per mettere la tabella */
        final JPanel panelTTS = new JPanel(new GridLayout(1, TableStatistics.NUM_COLUMN)); /*MEGLIO METTERLO COME CAMPO ??*/
        panelTTS.setBorder(new TitledBorder("Top Ten Player"));

        /* tabella con 3 colonne A B C */
        final List<StatisticsLine> list = new ArrayList<>();
        int i = 1;
        for (final Score s : bestScores) {
            list.add(new StatisticsLine(i, new Score(s)));
            i++;
        }
        System.out.println(list); //Evito
        final JTable table = new JTable(new TableStatistics(list));
        final JScrollPane scroll = new JScrollPane(table);
        panelTTS.add(scroll);

        /* creo il pannello per mettere i bottoni */
        final JPanel panelButtons = new JPanel();
        /* creo i bottoni */
        /* inutile ? */
       // final JButton readFF = this.menuFactory.createButton("Read ", "res/Menu", 100, 80);
        final JButton returnMenu = this.menuFactory.createBackButton();
        final JButton exit = this.menuFactory.createButton("Exit", "res/exit.png", 80, 60);
       // panelButtons.add(readFF, BorderLayout.CENTER);
        panelButtons.add(returnMenu, BorderLayout.CENTER);
        panelButtons.add(exit, BorderLayout.CENTER);

     /*   readFF.addActionListener(e -> {
            topScore.readFromFile("testReadWrite.txt");
        });*/
        returnMenu.addActionListener(e -> {
        	//// SE POSSIBILE DA METTERE IN GUI FACTORY TANTO è = PER TUTTI!!
        	this.frame.setVisible(false);
        });
        exit.addActionListener(e -> {
            System.out.println("Bye bye!");
            System.exit(0);
        });

        this.frame.add(panelButtons, BorderLayout.SOUTH);
        this.frame.add(panelTTS, BorderLayout.CENTER);
    }

    /**
     * è meglio perchè così non sei obbligato a rendere visibile.
     */

    public void show() {
        this.frame.setVisible(true);

    }

}
