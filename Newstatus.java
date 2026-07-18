import javax.swing.*;
import java.awt.*;

public class Newstatus extends JFrame {
    JLabel lblStatus;
    JLabel lblLine;
    JTextField linenum;
    JButton btnUpdate;
    Factory f;
    JComboBox<String> comboStatus;

    public Newstatus(Factory f) {
        this.f = f;

        setTitle("تعديل حالة خط الإنتاج");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        Font font = new Font("Arial", Font.PLAIN, 30);

        lblLine = new JLabel("ProductLine name:");
        lblLine.setFont(font);
        lblLine.setForeground(Color.LIGHT_GRAY);
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(lblLine, gbc);

        linenum = new JTextField(15);
        linenum.setFont(font);
        gbc.gridx = 1;
        add(linenum, gbc);

        lblStatus = new JLabel("ProductLine Status:");
        lblStatus.setFont(font);
        lblStatus.setForeground(Color.LIGHT_GRAY);
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(lblStatus, gbc);

        comboStatus = new JComboBox<>(new String[]{"Active", "Maintenance", "Stopped"});
        comboStatus.setFont(font);
        gbc.gridx = 1;
        add(comboStatus, gbc);

        btnUpdate = new JButton("Update Status");
        btnUpdate.setFont(font);
        btnUpdate.setFocusable(false);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        add(btnUpdate, gbc);

        getContentPane().setBackground(new Color(0x561C24));

        btnUpdate.addActionListener(e -> {
            String lineName = linenum.getText().trim();

            if (lineName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter product line name");
                return;
            }
            int choice = comboStatus.getSelectedIndex();
            boolean exists;
            if (choice == 0) {
                exists = f.statusPlActive(lineName);
            } else if (choice == 1) {
                exists = f.statusPlMaintenance(lineName);
            } else {
                exists = f.statusPlStopped(lineName);
            }
            if (exists)
                JOptionPane.showMessageDialog(this, "Status updated successfully");
            else
                JOptionPane.showMessageDialog(this, "this name does not exist", "Error", choice);
        });
        setVisible(true);
    }
}