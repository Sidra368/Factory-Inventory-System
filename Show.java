import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.HashMap;
import java.util.Map;

public class Show extends JFrame {
    Factory f;
    JTable table;
    DefaultTableModel model;
    JTextArea txtNotes;
    JComboBox<String> comboRate;
    JLabel lblSelectedLine;
    JButton btnSave;
    String currentLine = null;
    Map<String, String> notesPerLine = new HashMap<>();
    Map<String, String> ratePerLine = new HashMap<>();

    public Show(Factory f) {
        this.f = f;
       getContentPane().setBackground(new Color(0x6D2932));
        setTitle("rarte  off Production Lines");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        String[] columns = {"Line Name", "Tasks", "Performance %"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 18));
        table.setRowHeight(30);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        lblSelectedLine = new JLabel("Selected Line: None");
        lblSelectedLine.setFont(new Font("Arial", Font.BOLD, 22));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        bottomPanel.add(lblSelectedLine, gbc);

        JLabel lblRate = new JLabel("Rate:");
        lblRate.setFont(new Font("Arial", Font.BOLD, 22));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        bottomPanel.add(lblRate, gbc);

        comboRate = new JComboBox<>(new String[]{"Excellent", "Good", "Average", "weak"});
        comboRate.setFont(new Font("Arial", Font.PLAIN, 22));
        comboRate.setEnabled(false);
        gbc.gridx = 1;
        bottomPanel.add(comboRate, gbc);

        JLabel lblNotes = new JLabel("Notes:");
        lblNotes.setFont(new Font("Arial", Font.BOLD, 22));
        gbc.gridx = 0;
        gbc.gridy = 2;
        bottomPanel.add(lblNotes, gbc);

        txtNotes = new JTextArea(4, 20);
        txtNotes.setFont(new Font("Arial", Font.PLAIN, 20));
        txtNotes.setLineWrap(true);
        txtNotes.setWrapStyleWord(true);
        txtNotes.setEnabled(false);
        JScrollPane notesScroll = new JScrollPane(txtNotes);
        gbc.gridx = 1;
        bottomPanel.add(notesScroll, gbc);

        btnSave = new JButton("Save Line Info");
        btnSave.setFont(new Font("Arial", Font.BOLD, 22));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        bottomPanel.add(btnSave, gbc);

        add(bottomPanel, BorderLayout.SOUTH);

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                currentLine = model.getValueAt(row, 0).toString();
                lblSelectedLine.setText("Selected Line: " + currentLine);

                txtNotes.setText(notesPerLine.getOrDefault(currentLine, ""));
                comboRate.setSelectedItem(ratePerLine.getOrDefault(currentLine, "Good"));
                                                                                          
                comboRate.setEnabled(true);
                txtNotes.setEnabled(true);
            }
        });

        btnSave.addActionListener(e -> {
            if (currentLine == null) {
                JOptionPane.showMessageDialog(this,
                        "Please select a production line first");
                return;
            }

            notesPerLine.put(currentLine, txtNotes.getText());
            ratePerLine.put(currentLine, comboRate.getSelectedItem().toString());

            JOptionPane.showMessageDialog(this,
                    "Evaluation saved for " + currentLine);

            txtNotes.setText("");
            comboRate.setSelectedIndex(0);
            comboRate.setEnabled(false);
            txtNotes.setEnabled(false);
            lblSelectedLine.setText("Selected Line: None");
            currentLine = null;
        });

        loadTableData();

        setVisible(true);
    }

    private void loadTableData() {
     
    model.setRowCount(0);
     for (ProductLine pl : f.getProductLines()){
        Object[] row = pl.getReportForTable();
        model.addRow(row);
     }
    }

}