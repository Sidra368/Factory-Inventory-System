import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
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

public class Showtasksforp extends JFrame {

    Factory f;
    JTextField txtProduct;
    JTextArea textArea;

    public Showtasksforp(Factory f) {
        this.f = f;

        setTitle("Show Tasks For Product");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(20, 20));


        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        topPanel.setBackground(new Color(0x6D2932));

        JLabel lbl = new JLabel("Product Name:");
        lbl.setFont(new Font("Arial", Font.BOLD, 26));
        lbl.setForeground(Color.LIGHT_GRAY);

        txtProduct = new JTextField(20);
        txtProduct.setFont(new Font("Arial", Font.PLAIN, 24));

        JButton btnShow = new JButton("Show Tasks");
        btnShow.setFont(new Font("Arial", Font.BOLD, 24));
        btnShow.setFocusable(false);

        topPanel.add(lbl);
        topPanel.add(txtProduct);
        topPanel.add(btnShow);

        add(topPanel, BorderLayout.NORTH);


        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 22));
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);


        PrintStream printStream = new PrintStream(new OutputStream() {
            @Override
            public void write(int b) {
                textArea.append(String.valueOf((char) b));
            }
        });


        btnShow.addActionListener(e -> {
            textArea.setText("");

            String productName = txtProduct.getText().trim();

            if (productName.isEmpty()) {
                JOptionPane.showMessageDialog(
                        null,
                        "Please enter product name",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            System.setOut(printStream);
            f.showTasksForProduct(productName);
        });

        setVisible(true);
    }
}