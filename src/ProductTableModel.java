import javax.swing.table.AbstractTableModel;
import java.util.List;

public class ProductTableModel extends AbstractTableModel {

    private List<Product> produkty;
    private String[] kolumny = {"Nazwa", "Ilość", "Cena", "Kruchliwy"};

    public ProductTableModel(List<Product> produkty) {
        this.produkty = produkty;
    }

    public void addProduct(Product p) {
        produkty.add(p);
        fireTableDataChanged();
    }

    public void removeProduct(int index) {
        produkty.remove(index);
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return produkty.size();
    }

    @Override
    public int getColumnCount() {
        return kolumny.length;
    }

    @Override
    public String getColumnName(int col) {
        return kolumny[col];
    }

    @Override
    public Object getValueAt(int rowIndex, int col) {
        Product p = produkty.get(rowIndex);
        switch (col) {
            case 0: return p.getNazwa();
            case 1: return p.getIlosc();
            case 2: return p.getCena();
            case 3: return p.isKruchliwy();
        }
        return null;
    }

    @Override
    public boolean isCellEditable(int r, int c) {
        return true;
    }

    @Override
    public void setValueAt(Object value, int row, int col) {
        Product p = produkty.get(row);

        switch (col) {
            case 0: p.setNazwa(value.toString());
            break;
            case 1: p.setIlosc(Integer.parseInt(value.toString()));
            break;
            case 2: p.setCena(Double.parseDouble(value.toString()));
            break;
            case 3: p.setKruchliwy((Boolean) value);
            break;
        }
        fireTableCellUpdated(row, col);
    }

    @Override
    public Class<?> getColumnClass(int col) {
        return getValueAt(0, col).getClass();
    }
}
