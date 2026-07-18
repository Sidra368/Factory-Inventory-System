import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.PrintStream;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Edititem extends JFrame{

    Factory f;

    JTextField txtOldName, txtName, txtCategory, txtPrice, txtQuantity, txtMin;

    public Edititem (Factory f) {
        this.f = f;

        setTitle("Update Item");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Arial", Font.BOLD, 26);
        Font fieldFont = new Font("Arial", Font.PLAIN, 26);

        JLabel lblOldName = new JLabel(" Item Name:");
        lblOldName.setFont(labelFont);
        lblOldName.setForeground(Color.WHITE);

        txtOldName = new JTextField(20);
        txtOldName.setFont(fieldFont);
   


        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setFont(labelFont);
       lblCategory.setForeground(Color.WHITE);

        txtCategory = new JTextField(20);
        txtCategory.setFont(fieldFont);
      
      

        JLabel lblPrice = new JLabel("Price:");
        lblPrice.setFont(labelFont);
        lblPrice.setForeground(Color.WHITE);

        txtPrice = new JTextField(20);
        txtPrice.setFont(fieldFont);
        

        JLabel lblQuantity = new JLabel("Available Quantity:");
        lblQuantity.setFont(labelFont);
        lblQuantity.setForeground(Color.WHITE);

        txtQuantity = new JTextField(20);
        txtQuantity.setFont(fieldFont);
   

        JLabel lblMin = new JLabel("Minimum Quantity:");
        lblMin.setFont(labelFont);
        lblMin.setForeground(Color.WHITE);

        txtMin = new JTextField(20);
        txtMin.setFont(fieldFont);
       

        JButton btnUpdate = new JButton("Update Item");
        btnUpdate.setFont(new Font("Arial", Font.BOLD, 32));
        btnUpdate.setForeground(Color.WHITE);
        btnUpdate.setBackground(Color.DARK_GRAY);
        btnUpdate.setFocusable(false);
        
        int y = 0;
        gbc.gridx = 0; gbc.gridy = y;
        add(lblOldName, gbc);
        gbc.gridx = 1;
        add(txtOldName, gbc);

        gbc.gridx = 0; gbc.gridy = ++y;
        add(lblCategory, gbc);
        gbc.gridx = 1;
        add(txtCategory, gbc);

        gbc.gridx = 0; gbc.gridy = ++y;
        add(lblPrice, gbc);
        gbc.gridx = 1;
        add(txtPrice, gbc);

        gbc.gridx = 0; gbc.gridy = ++y;
        add(lblQuantity, gbc);
        gbc.gridx = 1;
        add(txtQuantity, gbc);

        gbc.gridx = 0; gbc.gridy = ++y;
        add(lblMin, gbc);
        gbc.gridx = 1;
        add(txtMin, gbc);

        gbc.gridx = 0; gbc.gridy = ++y; gbc.gridwidth = 2;
        add(btnUpdate, gbc);

      this.getContentPane().setBackground(new Color(0x6D2932));

        btnUpdate.addActionListener(e -> {
    try {
       
        if ( txtOldName.getText().trim().isEmpty() || txtCategory.getText().trim().isEmpty()||txtPrice.getText().trim().isEmpty()||txtQuantity.getText().trim().isEmpty()||txtMin.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    null,
                    "Please fill all fields",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
          String name = txtOldName.getText().trim(); 
        String category = txtCategory.getText().trim();
       Float price = Float.parseFloat(txtPrice.getText().trim());
        int quantity = Integer.parseInt(txtQuantity.getText().trim());
        int min = Integer.parseInt(txtMin.getText().trim());

        Item item = new Item(name, category, price, quantity, min);

        f.updateItem(item);

       
        JOptionPane.showMessageDialog(
                null,
                "Update process finished",
                "Info",
                JOptionPane.INFORMATION_MESSAGE
        );

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(
                null,
                "Price, Quantity and Minimum must be numbers",
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}); 
setVisible(true);}}