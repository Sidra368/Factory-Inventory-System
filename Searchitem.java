import javax.swing.event.DocumentListener;
import java.awt.BorderLayout;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.*;

public class Searchitem extends JFrame {
    private JTable table;
    private Factory f;
    private JComboBox<String> combo;
    private JTextField txtSearch;
    private TableRowSorter<DefaultTableModel> sorter;
    private DefaultTableModel model;

    public Searchitem(Factory f) {
        this.f = f;

        setTitle("Search & Filter Items");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);

        String[] columns = {"ID", "Name", "Category", "Price", "Minimum", "Available Quantity"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        loadTable();

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JPanel searchPanel = new JPanel();
        combo = new JComboBox<>(new String[]{
                "Search by Name",
                "Search by Category",
                "Available",
                "Less Than Minimum",
                "Not Available"
        });

        txtSearch = new JTextField(20);

        searchPanel.add(combo);
        searchPanel.add(txtSearch);

        add(searchPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                filterText();
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                filterText();
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                filterText();
            }
        });
        combo.addActionListener(e -> stateFilter());
        setVisible(true);
    }

    private void loadTable() {
        model.setRowCount(0);
        for (Item it : f.getItems()) {
            model.addRow(new Object[]{
                    it.getitem_ID(),
                    it.getName(),
                    it.getCategory(),
                    it.getPrice(),
                    it.getMinimum(),
                    it.getQuantityAv()
            });
        }
    }

    private void filterText() {
        int index = combo.getSelectedIndex();
        if (index >= 2) return;
        String text = txtSearch.getText().trim();
        if (text.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text, index == 0 ? 1 : 2));
        }
    }

    private void stateFilter() {
        int index = combo.getSelectedIndex();
        txtSearch.setText("");
        if (index < 2) return;

        switch (index) {
            case 2:
                sorter.setRowFilter(RowFilter.numberFilter(
                        RowFilter.ComparisonType.AFTER, 0, 5));
                break;
            case 3:
                sorter.setRowFilter(new RowFilter<DefaultTableModel, Integer>() {


                    @Override
                    public boolean include(Entry<? extends DefaultTableModel, ? extends Integer> entry) {
                        try {
                            int min = Integer.parseInt(entry.getStringValue(4)); // Minimum
                            int qty = Integer.parseInt(entry.getStringValue(5)); // Available Quantity
                            return qty < min;//&& qty > 0;
                        } catch (NumberFormatException ex) {
                            return false;
                        }
                    }
                });
                break;
            case 4:
                sorter.setRowFilter(RowFilter.numberFilter(
                        RowFilter.ComparisonType.EQUAL, 0, 5));
                break;
        }
    }
}