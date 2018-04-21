/**
 *@author Sophia Fantoni
 */
package bzzbomber.view.menu;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.TitledBorder;

import bzzbomber.controller.Controller;
import bzzbomber.controller.GameState;
import bzzbomber.model.Score;
import bzzbomber.model.TopTenScore;
import bzzbomber.model.TopTenScoreInterface;
import bzzbomber.view.GenericView;
import bzzbomber.view.StatisticsLine;
import bzzbomber.view.TableStatistics;

/**
 *
 */
public class StatisticMenuView implements GenericView {

    private final JFrame frame; /* ABBIAMO ESCLUSO OPTIONAL */
    private final TopTenScoreInterface topScore = new TopTenScore();
    private final JButton returnMenu;

    private final Controller controller;

    /**
     * 
     */
    public StatisticMenuView(final Controller controller) {
        this.controller = controller;

        final GUIFactory menuFactory;
        menuFactory = new GUIFactoryImpl();
        frame = menuFactory.createBasicFrame();
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.frame.setSize((int) (this.frame.getWidth() * 0.6), (int) (this.frame.getHeight() * 0.6));

        List<Score> bestScores = new ArrayList<>();
        topScore.readFromFile("saveScore.txt"); /* DOVRA' ESSERE saveScore.txt */
        System.out.println(topScore.getScore()); /* da togliere */
        bestScores = topScore.getScore();

        /* creo il pannello per mettere la tabella */
        final JPanel panelTTS = new JPanel(
                new GridLayout(1, TableStatistics.NUM_COLUMN)); /* MEGLIO METTERLO COME CAMPO ?? */
        panelTTS.setBorder(new TitledBorder("Top Ten Player"));

        /* tabella con 3 colonne A B C */
        final List<StatisticsLine> list = new ArrayList<>();
        int i = 1;
        for (final Score s : bestScores) {
            list.add(new StatisticsLine(i, new Score(s)));
            i++;
        }
        System.out.println(list); // Evito
        final JTable table = new JTable(new TableStatistics(list));
        final JScrollPane scroll = new JScrollPane(table);
        panelTTS.add(scroll);

        /* creo il pannello per mettere i bottoni */
        final JPanel panelButtons = new JPanel();
        /* creo i bottoni */
        returnMenu = menuFactory.createBackButton();
        final JButton exit = menuFactory.createButton("Exit", "res/exit.png");
        panelButtons.add(returnMenu, BorderLayout.CENTER);
        panelButtons.add(exit, BorderLayout.CENTER);

        returnMenu.addActionListener(e -> {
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
     * Ã¨ meglio perchÃ¨ cosÃ¬ non sei obbligato a rendere visibile.
     */

    @Override
    public void show() {
        this.frame.setLocationRelativeTo(null);
        this.frame.setVisible(true);
        System.out.println("Show Statistic Menu...");
        if (controller.getGameState().equals(GameState.WON)) {
            this.returnMenu.setEnabled(false);
        }
    }
    
    public void updateTopScore() {
        this.topScore.readFromFile("saveScore.txt");
        this.topScore.getScore();
    }

    @Override
    public void draw() {
        // It's an optional method, can be used if needed
    }

    @Override
    public void addKeyListener(final KeyListener l) {
        // It's an optional method, can be used if needed
    }
}
