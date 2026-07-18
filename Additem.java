import javax.swing.*;
import java.awt.*;

public class Additem extends JFrame {
    Factory f;
    JTextField txtName, txtCategory, txtPrice, txtQuantity, txtMin;

    public Additem(Factory f) {
        this.f = f;
        this.getContentPane().setBackground(new Color(0x6D2932));
        setTitle("Add Item");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Arial", Font.BOLD, 26);
        Font fieldFont = new Font("Arial", Font.PLAIN, 26);

        JLabel lblName = new JLabel("Item Name:");
        lblName.setForeground(Color.white);
        lblName.setFont(labelFont);
        txtName = new JTextField(20);
        txtName.setFont(fieldFont);

        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setForeground(Color.white);
        lblCategory.setFont(labelFont);
        txtCategory = new JTextField(20);
        txtCategory.setFont(fieldFont);

        JLabel lblPrice = new JLabel("Price:");
        lblPrice.setForeground(Color.white);
        lblPrice.setFont(labelFont);
        txtPrice = new JTextField(20);
        txtPrice.setFont(fieldFont);

        JLabel lblQuantity = new JLabel("Available Quantity:");
        lblQuantity.setFont(labelFont);
        txtQuantity = new JTextField(20);
        txtQuantity.setFont(fieldFont);
        lblQuantity.setForeground(Color.white);
        JLabel lblMin = new JLabel("Minimum Quantity:");
        lblMin.setForeground(Color.white);
        lblMin.setFont(labelFont);
        txtMin = new JTextField(20);
        txtMin.setFont(fieldFont);

        JButton btnAdd = new JButton("Add Item");
        btnAdd.setFont(new Font("Arial", Font.BOLD, 30));
        btnAdd.setFocusable(false);
        //  btnAdd.setForeground(Color.white);

        gbc.gridx = 0;
        gbc.gridy = 0;
        add(lblName, gbc);
        gbc.gridx = 1;
        add(txtName, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        add(lblCategory, gbc);
        gbc.gridx = 1;
        add(txtCategory, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(lblPrice, gbc);
        gbc.gridx = 1;
        add(txtPrice, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        add(lblQuantity, gbc);
        gbc.gridx = 1;
        add(txtQuantity, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        add(lblMin, gbc);
        gbc.gridx = 1;
        add(txtMin, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        add(btnAdd, gbc);

        btnAdd.addActionListener(e -> {
            try {
                String name = txtName.getText().trim();
                String category = txtCategory.getText().trim();
                float price = Float.parseFloat(txtPrice.getText().trim());
                int quantity = Integer.parseInt(txtQuantity.getText().trim());
                int min = Integer.parseInt(txtMin.getText().trim());

                if (name.isEmpty() || category.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Please fill all fields",
                            "Warning",
                            JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }
                boolean exists = false;
                for (Item pl : f.getItems()) {
                    if (pl.getName().equalsIgnoreCase(name)) {
                        exists = true;
                        break;
                    }
                }

                if (exists) {
                    JOptionPane.showMessageDialog(null, "This item already exists!");
                    return;
                } else {
                    Item it = new Item(name, category, price, quantity, min);
                    f.addItem(it);

                    JOptionPane.showMessageDialog(
                            null,
                            "Item added successfully",
                            "Done",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    txtName.setText("");
                    txtCategory.setText("");
                    txtPrice.setText("");
                    txtQuantity.setText("");
                    txtMin.setText("");

                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        null,
                        "Failed",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        setVisible(true);
    }
}