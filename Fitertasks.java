import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;

public class Fitertasks extends JFrame {
    Factory f;
    JTable table;
    DefaultTableModel model;

    JComboBox<String> comboStatus;
    TableRowSorter<DefaultTableModel> sorter;

    public Fitertasks(Factory f) {
        this.f = f;

        setTitle("Show Tasks");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));


        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;


        JLabel lblStatus = new JLabel("Status:");
        lblStatus.setFont(new Font("Arial", Font.BOLD, 22));

        comboStatus = new JComboBox<>(new String[]{
                "Running", "Completed"
        });
        comboStatus.setFont(new Font("Arial", Font.PLAIN, 22));

        gbc.gridx = 0;
        gbc.gridy = 0;
        topPanel.add(lblStatus, gbc);

        gbc.gridx = 1;
        topPanel.add(comboStatus, gbc);


        add(topPanel, BorderLayout.NORTH);


        String[] columns = {
                "ID",
                "Customer",
                "Start Date",
                "Final Date",
                "Status",
                "Product",
                "Product Line"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 18));
        table.setRowHeight(30);

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        loadTasks();


        comboStatus.addActionListener(e -> {
            String status = comboStatus.getSelectedItem().toString();

            sorter.setRowFilter(RowFilter.regexFilter(status, 4));

        });

        setVisible(true);
    }


    private void loadTasks() {
        model.setRowCount(0);

        ArrayList<Task> allTasks = new ArrayList<>();

        for (ProductLine pl : f.getProductLines()) {
            allTasks.addAll(pl.getTasks());
        }

        for (Task t : allTasks) {

            String status = "";
            if (t.isRunning()) status = "Running";
            else if (t.isCompleted()) status = "Completed";
            else if (t.isCancelled()) status = "Cancelled";
            else if (t.isWaiting()) status = "Waiting";


            model.addRow(new Object[]{
                    t.gettask_ID(),
                    t.getCustomer(),
                    t.getStartDate(),
                    t.getFinalDate(),
                    status,
                    t.getProduct().getName(),
                    t.getProductLine().getNameOfLine()
            });
        }
    }
}