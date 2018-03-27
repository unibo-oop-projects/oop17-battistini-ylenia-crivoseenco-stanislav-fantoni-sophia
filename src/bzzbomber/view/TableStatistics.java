/**
 * 
 */
package bzzbomber.view;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

/**
 * @author Sophia Fantoni
 *
 */

public class TableStatistics extends AbstractTableModel {

    /**
     * I use this class to change the name and value of the column and row
     */
    private static final long serialVersionUID = 7501339001517090629L;
    public static final int NUM_COLUMN = 3;
    private static final int NUM_ROW = 10;
    private final List<StatisticsLine> lines;

    public TableStatistics(final List<StatisticsLine> list) {
        super();
        this.lines = new ArrayList<>(list);
    }

    /**
     * I must implements these method because the class extends AbstractTableModel
     */
    @Override
    public int getRowCount() {
        return NUM_ROW;
    }

    @Override
    public int getColumnCount() {
        return NUM_COLUMN;
    }

    @Override
    public Object getValueAt(final int rowIndex, final int columnIndex) {

        final StatisticsLine s = this.lines.get(rowIndex);

        switch (columnIndex) {
        case 0:
            return rowIndex + 1;
        case 1:
            return s.getNickName();
        case 2:
            return s.getScore();
        default:
        }
        return null;
    }

    /**
     * I had implements this mathod to be able to change the name of column, their
     * value and their type of value
     */
    @Override
    public String getColumnName(final int column) {

        switch (column) {
        case 0:
            return "Position";
        case 1:
            return "NickName";
        case 2:
            return "Score";
        default:
        }

        return "";
    }

    @Override
    public Class<?> getColumnClass(final int column) {

        switch (column) {
        case 0:
            return Integer.class;
        case 1:
            return String.class;
        case 2:
            return Integer.class;
        default:
        }
        return Object.class;
    }

}