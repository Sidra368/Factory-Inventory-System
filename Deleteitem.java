import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Deleteitem extends JFrame {

    private Factory f;
    private JTextField txtName;
    private JButton btnDelete;

    public Deleteitem(Factory f) {

        this.f = f;
        setTitle("delete item");
        this.getContentPane().setBackground(new Color(0x6D2932));
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);

        JLabel lbl = new JLabel("name of item :");
        lbl.setForeground(Color.white);
        lbl.setFont(new Font("Arial", Font.BOLD, 28));
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(lbl, gbc);

        txtName = new JTextField(20);
        txtName.setFont(new Font("Arial", Font.PLAIN, 24));
        gbc.gridx = 1;
        gbc.gridy = 0;
        add(txtName, gbc);

        btnDelete = new JButton("Delete");
        btnDelete.setFocusable(false);
        btnDelete.setFont(new Font("Arial", Font.BOLD, 28));
        btnDelete.setPreferredSize(new Dimension(250, 80));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        add(btnDelete, gbc);
        setVisible(true);

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = txtName.getText().trim();
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "please enter the item's name ", "warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                boolean exist = f.findItem(name);
                if (exist) {
                    f.deleteItem(name);
                    JOptionPane.showMessageDialog(null, "the item is deleted ", "done succeffuly", JOptionPane.INFORMATION_MESSAGE);
                    f.printer();
                } else {
                    JOptionPane.showMessageDialog(null, "this item does not exist", "error", JOptionPane.ERROR_MESSAGE);
                }
                txtName.setText("");
            }
        });
        setVisible(true);
    }
}