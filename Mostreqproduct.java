import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.OutputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class Mostreqproduct extends JFrame {

    Factory f;
    JTextField txtDateFrom, txtDateTo;
    JTextArea textArea;

    public Mostreqproduct(Factory f) {
        this.f = f;

        setTitle("Most Requested Prod");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setBackground(new Color(0x6D2932));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblFrom = new JLabel("From date");
        lblFrom.setFont(new Font("Arial", Font.BOLD, 22));
        lblFrom.setForeground(Color.LIGHT_GRAY);

        txtDateFrom = new JTextField(12);
        txtDateFrom.setFont(new Font("Arial", Font.PLAIN, 22));

        JLabel lblTo = new JLabel("To date");
        lblTo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTo.setForeground(Color.LIGHT_GRAY);

        txtDateTo = new JTextField(12);
        txtDateTo.setFont(new Font("Arial", Font.PLAIN, 22));

        JButton btnShow = new JButton("Show Most Requested Products");
        btnShow.setFont(new Font("Arial", Font.BOLD, 24));
        btnShow.setBackground(Color.LIGHT_GRAY);
        btnShow.setForeground(Color.BLACK);
        btnShow.setFocusable(false);

        gbc.gridx = 0;
        gbc.gridy = 0;
        topPanel.add(lblFrom, gbc);
        gbc.gridx = 1;
        topPanel.add(txtDateFrom, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        topPanel.add(lblTo, gbc);
        gbc.gridx = 1;
        topPanel.add(txtDateTo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        topPanel.add(btnShow, gbc);

        add(topPanel, BorderLayout.NORTH);

        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 20));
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
            try {
                LocalDate dateFrom = LocalDate.parse(txtDateFrom.getText().trim());
                LocalDate dateTo = LocalDate.parse(txtDateTo.getText().trim());

                System.setOut(printStream);
                f.mostRequestedProduct(dateFrom, dateTo);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        null,
                        "Please enter correct dates ",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        setVisible(true);
    }
}