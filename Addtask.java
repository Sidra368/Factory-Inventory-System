import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Addtask extends JFrame implements ActionListener {
    private JTextField txtQuantity;
    private JTextField txtCustomer;
    private JTextField txtDate;
    private JTextField txtProduct;
    private JTextField txtLine;
    private JButton btnAddTask;
    JTextField txtName, txtQuantity1;

    private Factory f;

    public Addtask(Factory f) {
        this.f = f;
        this.getContentPane().setBackground(new Color(0x6D2932));
        setTitle("Add Task");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;


        txtQuantity = new JTextField(10);
        txtCustomer = new JTextField(10);
        txtDate = new JTextField(10);
        txtProduct = new JTextField(10);
        txtLine = new JTextField(10);
        txtQuantity1 = new JTextField(10);
        txtName = new JTextField(10);
        Font labelFont = new Font("Arial", Font.BOLD, 26);
        Font fieldFont = new Font("Arial", Font.PLAIN, 26);

        JTextField[] fields = {txtQuantity, txtCustomer, txtDate, txtProduct, txtLine, txtName, txtQuantity1};
        for (JTextField field : fields) {
            field.setFont(new Font("Arial", Font.PLAIN, 24));
            field.setForeground(Color.WHITE);
            field.setBackground(new Color(30, 30, 30));
            field.setMargin(new Insets(5, 10, 5, 10));
        }

        JLabel lblQuantity = new JLabel("Quantity:");
        JLabel lblCustomer = new JLabel("Customer:");
        JLabel lblDate = new JLabel("Date:");
        JLabel lblProduct = new JLabel("Product:");
        JLabel lblLine = new JLabel("Product Line:");
        ///
        JLabel lblName = new JLabel("Item Name:");
        lblName.setForeground(Color.white);
        lblName.setFont(labelFont);
        txtName = new JTextField(20);
        txtName.setFont(fieldFont);
        JLabel lblQuantity1 = new JLabel(" Quantity of item:");
        lblQuantity.setFont(labelFont);
        txtQuantity1 = new JTextField(20);
        txtQuantity1.setFont(fieldFont);
        lblQuantity.setForeground(Color.white);
        ///
        JLabel[] labels = {lblQuantity, lblCustomer, lblDate, lblProduct, lblLine, lblName, lblQuantity1};
        for (JLabel label : labels) {
            label.setFont(new Font("Arial", Font.BOLD, 24));
            label.setForeground(Color.white);
        }

        gbc.gridx = 0;
        gbc.gridy = 0;
        add(lblQuantity, gbc);
        gbc.gridx = 1;
        add(txtQuantity, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        add(lblCustomer, gbc);
        gbc.gridx = 1;
        add(txtCustomer, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(lblDate, gbc);
        gbc.gridx = 1;
        add(txtDate, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        add(lblProduct, gbc);
        gbc.gridx = 1;
        add(txtProduct, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        add(lblLine, gbc);
        gbc.gridx = 1;
        add(txtLine, gbc);
/// ///////////////
        gbc.gridx = 0;
        gbc.gridy = 5;
        add(lblName, gbc);
        gbc.gridx = 1;
        add(txtName, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        add(lblQuantity1, gbc);
        gbc.gridx = 1;
        add(txtQuantity1, gbc);


/// ///////////

        btnAddTask = new JButton("Add Task");
        btnAddTask.setFont(new Font("Arial", Font.BOLD, 28));
        btnAddTask.setBackground(Color.white);
        btnAddTask.setForeground(Color.black);
        btnAddTask.setFocusable(false);
        btnAddTask.addActionListener(this);

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        add(btnAddTask, gbc);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == btnAddTask) {
                int quantity = Integer.parseInt(txtQuantity.getText());
                String customer = txtCustomer.getText();
                LocalDate date = LocalDate.parse(txtDate.getText());
                String productName = txtProduct.getText();
                ///
                String name = txtName.getText().trim();
                int q = Integer.parseInt(txtQuantity1.getText());
                /// /
                String productLineName = txtLine.getText();

                Task task = new Task(quantity, customer, date, productName, productLineName, name, q);
                boolean added = f.addTasks(task);

                if (added) {
                    JOptionPane.showMessageDialog(null, "Task added succesfully!", "success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "eeeee", "error", JOptionPane.INFORMATION_MESSAGE);
                }
                txtQuantity.setText("");
                txtCustomer.setText("");
                txtDate.setText("");
                txtProduct.setText("");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "failed", "error", JOptionPane.ERROR_MESSAGE);
            ExceptionLogger.logException(ex);
        }
    }
}