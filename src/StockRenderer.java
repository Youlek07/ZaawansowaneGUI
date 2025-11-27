import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class StockRenderer extends DefaultTableCellRenderer {
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int col) {

        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, col);

        int ilosc = (int) value;
        if (ilosc <= 5)
            c.setBackground(Color.ORANGE);
        else
            c.setBackground(isSelected ? table.getSelectionBackground() : Color.WHITE);

        return c;
    }
}
