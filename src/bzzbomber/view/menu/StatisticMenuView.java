package bzzbomber.view.menu;

import java.awt.BorderLayout;
import java.awt.GridLayout;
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
import bzzbomber.model.TopScoreImpl;
import bzzbomber.model.TopScore;
import bzzbomber.view.GenericView;
import bzzbomber.view.StatisticsLine;
import bzzbomber.view.TableStatistics;

/**
 * create a table with the top ten score on the line.
 */
public class StatisticMenuView implements GenericView {

    private static final double PROPORTION = 0.6;
    private final JFrame frame;
    private final TopScore topScore;
    private List<Score> selectedScore;
    private final JButton returnMenu;
    private final List<StatisticsLine> list;
    private final JPanel panelTTS;
    private JScrollPane scroll;

    private JTable table;
    private final Controller controller;

    /**
     * constructor builds the frame and two buttons.
     * 
     * @param controller
     *            the controller of the game.
     */
    public StatisticMenuView(final Controller controller) {
        this.controller = controller;

        final GUIFactory menuFactory;
        menuFactory = new GUIFactoryImpl();
        frame = menuFactory.createBasicFrame();
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.frame.setSize((int) (this.frame.getWidth() * StatisticMenuView.PROPORTION),
                (int) (this.frame.getHeight() * StatisticMenuView.PROPORTION));

        this.topScore = new TopScoreImpl();
        this.selectedScore = new ArrayList<>();

        /* creo il pannello per mettere la tabella */
        this.panelTTS = new JPanel(new GridLayout(1, TableStatistics.NUM_COLUMN));
        panelTTS.setBorder(new TitledBorder("Top Ten Player"));

        /* tabella con 3 colonne */
        this.list = new ArrayList<>();
        this.update();
        /* creo il pannello per mettere i bottoni e i bottoni */
        final JPanel panelButtons = new JPanel();
        returnMenu = menuFactory.createBackButton();
        final JButton exit = menuFactory.createButton("Exit", "/exit.png");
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
     * show StatisticMenu.
     */
    @Override
    public void show() {
        this.update();
        this.frame.setLocationRelativeTo(null);
        this.frame.setVisible(true);
        System.out.println("Show Statistic Menu...");
        if (controller.getGameState().equals(GameState.WON)) {
            this.returnMenu.setEnabled(false);
        }
    }

    /**
     * update the best 10 score. It reads from file all the Score and it sets the
     * top ten score
     */
    public void update() {
        this.topScore.readFromFile(TopScoreImpl.PATH);
        this.selectedScore.clear();
        this.selectedScore = topScore.getScore();
        this.list.clear();
        int i = 1;
        for (final Score s : selectedScore) {
            this.list.add(new StatisticsLine(i, new Score(s)));
            i++;
        }
        System.out.println(list);
        this.table = new JTable(new TableStatistics(list));
        this.scroll = new JScrollPane(this.table);
        panelTTS.removeAll();
        panelTTS.add(scroll);

        this.topScore.getScore();
    }

}
