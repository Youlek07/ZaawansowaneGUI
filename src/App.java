import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class App extends JFrame {

    private JTable table;
    private ProductTableModel model;
    private JButton btnDodaj, btnUsun;

    public App() {
        super("Menedżer Inwentarza Magazynowego");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane zakladki = new JTabbedPane();
        JPanel przegladPnl = new JPanel(new BorderLayout());

        List<Product> lista = new ArrayList<>();

        lista.add(new Product("Jabłka", 2.99, 3, false));
        lista.add(new Product("Czekolada", 4.50, 20, false));
        lista.add(new Product("Mleko", 3.19, 10, false));
        lista.add(new Product("Makaron", 2.39, 15, false));
        lista.add(new Product("Ryż", 4.99, 8, false));
        lista.add(new Product("Szkło", 12.50, 10, true));
        lista.add(new Product("Wazon", 22.79, 4, true));
        lista.add(new Product("Talerz", 7.99, 6, true));
        lista.add(new Product("Kubek porcelanowy", 15.40, 2, true));
        lista.add(new Product("Bombka świąteczna", 9.90, 3, true));
        lista.add(new Product("Chipsy", 6.20, 5, false));
        lista.add(new Product("Ciastka", 5.70, 9, false));
        lista.add(new Product("Bułka", 0.80, 50, false));
        lista.add(new Product("Banany", 3.49, 12, false));
        lista.add(new Product("Pomarańcze", 4.10, 7, false));
        lista.add(new Product("Szampon", 11.99, 14, false));
        lista.add(new Product("Mydło", 2.30, 22, false));
        lista.add(new Product("Płyn do mycia naczyń", 5.99, 5, false));
        lista.add(new Product("Papier toaletowy", 12.60, 18, false));
        lista.add(new Product("Baterie AA", 9.50, 11, false));


        model = new ProductTableModel(lista);
        table = new JTable(model);
        table.setAutoCreateRowSorter(true);

        table.getColumnModel().getColumn(1).setCellRenderer(new StockRenderer());
        table.getColumnModel().getColumn(2).setCellEditor(new PriceEditor());

        JScrollPane scroll = new JScrollPane(table);
        przegladPnl.add(scroll, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        btnDodaj = new JButton("Dodaj produkt");
        btnUsun = new JButton("Usuń wybrany");
        btnPanel.add(btnDodaj);
        btnPanel.add(btnUsun);
        przegladPnl.add(btnPanel, BorderLayout.SOUTH);

        btnDodaj.addActionListener(e -> model.addProduct(new Product("Nowy", 0.00, 1, false)));
        btnUsun.addActionListener(e -> {
            int index = table.getSelectedRow();
            if (index >= 0) model.removeProduct(index);
        });

        JPanel raportPnl = new JPanel();
        raportPnl.add(new JLabel("Miejsce na przyszłe wykresy/statystyki"));
        zakladki.add("Przegląd Produktów", przegladPnl);
        zakladki.add("Raporty", raportPnl);
        add(zakladki);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new App();
    }
}
