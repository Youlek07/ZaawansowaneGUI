import javax.swing.*;
import java.text.DecimalFormat;

public class PriceEditor extends DefaultCellEditor {

    private final DecimalFormat df = new DecimalFormat("#0.00");

    public PriceEditor() {
        super(new JTextField());
    }

    @Override
    public Object getCellEditorValue() {
        try {
            double val = Double.parseDouble(((JTextField) getComponent()).getText());
            return Double.parseDouble(df.format(val).replace(",", "."));
        } catch (Exception e) {
            return 0.00;
        }
    }
}
