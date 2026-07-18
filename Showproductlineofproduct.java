import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.OutputStream;
import java.io.PrintStream;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class Showproductlineofproduct extends JFrame {

    Factory f;
    JTextField txtProductName;
    JTextField txtTaskId;
    JTextArea textArea;

    public Showproductlineofproduct(Factory f) {
        this.f = f;

        setTitle("Show Production Lines Of Product");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(20, 20));


        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setBackground(new Color(0x6D2932));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblProduct = new JLabel("Product Name:");
        lblProduct.setFont(new Font("Arial", Font.BOLD, 26));
        lblProduct.setForeground(Color.LIGHT_GRAY);

        txtProductName = new JTextField(20);
        txtProductName.setFont(new Font("Arial", Font.PLAIN, 24));

        JLabel lblTaskId = new JLabel("Task ID:");
        lblTaskId.setFont(new Font("Arial", Font.BOLD, 26));
        lblTaskId.setForeground(Color.LIGHT_GRAY);

        txtTaskId = new JTextField(10);
        txtTaskId.setFont(new Font("Arial", Font.PLAIN, 24));

        JButton btnShow = new JButton("Show Product Lines");
        btnShow.setFont(new Font("Arial", Font.BOLD, 26));
        btnShow.setFocusable(false);

        gbc.gridx = 0;
        gbc.gridy = 0;
        topPanel.add(lblProduct, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        topPanel.add(txtProductName, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        topPanel.add(lblTaskId, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        topPanel.add(txtTaskId, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        topPanel.add(btnShow, gbc);

        add(topPanel, BorderLayout.NORTH);


        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 22));
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);


        PrintStream printStream = new PrintStream(new OutputStream() {
            @Override
            public void write(int b) {
                if ((char) b == '\r') return;

                if ((char) b == '\n') {
                    textArea.append("\n");
                } else
                    textArea.append(String.valueOf((char) b));

            }
        });


        btnShow.addActionListener(e -> {
            textArea.setText("");

            String productName = txtProductName.getText().trim();
            String taskIdText = txtTaskId.getText().trim();

            if (productName.isEmpty() || taskIdText.isEmpty()) {
                JOptionPane.showMessageDialog(
                        null,
                        "Please enter product name and task ID",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            try {
                int taskId = Integer.parseInt(taskIdText);

                System.setOut(printStream);
                f.showProductLinesOfProduct(productName, taskId);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        null,
                        "Task ID must be a number",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        setVisible(true);
    }
}



























