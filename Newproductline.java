import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
public class Newproductline extends JFrame {

    JTextField txtLine ;
    Factory f;
    public Newproductline (Factory f) {
        this.f=f;
        getContentPane().setBackground(new Color(0x561C24));
        setTitle("Add Production Line");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        JLabel lblLine = new JLabel("productline name:");
        lblLine.setFont(new Font("Arial", Font.BOLD, 36));
        lblLine.setForeground(Color.LIGHT_GRAY);
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(lblLine, gbc);

        txtLine = new JTextField(20);
        txtLine.setFont(new Font("Arial", Font.PLAIN, 32));
        gbc.gridx = 1;
        gbc.gridy = 0;
        add(txtLine, gbc);

        JButton btnAdd = new JButton("ADD");

        btnAdd.setFocusable(false);
        btnAdd.setFont(new Font("Arial", Font.PLAIN, 32));

        gbc.gridx = 0;

        gbc.gridy = 1;
        gbc.gridwidth = 2;

        gbc.ipadx=45;
        gbc.ipady=30;

        add(btnAdd, gbc);

        setVisible(true);

        btnAdd.addActionListener(e -> {
            String lineName = txtLine.getText().trim();
            if (lineName.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter the productline name");
                return;
            }
            boolean exists = false;
            for (ProductLine pl : f.getProductLines()) {
                if (pl.getNameOfLine().equalsIgnoreCase(lineName)) {
                    exists = true;
                    break;
                }
            }
            if (exists) {
                JOptionPane.showMessageDialog(null, "This product line already exists!");
                return;
            }
            ProductLine newLine = new ProductLine(lineName);
            f.addProductLine(newLine);

            JOptionPane.showMessageDialog(null, "The product line is added: " + lineName);
            txtLine.setText("");
        });

    }}