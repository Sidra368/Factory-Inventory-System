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

public class Showproductsforpl extends JFrame {

    Factory f;
    JTextField txtPLName;
    JTextArea textArea;

    public Showproductsforpl(Factory f) {
        this.f = f;

        setTitle("Show Products for a ProductionLine");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));


        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setBackground(new Color(0x6D2932));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblPLName = new JLabel("ProductLine Name:");
        lblPLName.setFont(new Font("Arial", Font.BOLD, 26));
        lblPLName.setForeground(Color.LIGHT_GRAY);

        txtPLName = new JTextField(20);
        txtPLName.setFont(new Font("Arial", Font.PLAIN, 24));

        JButton btnShow = new JButton("Show Products");
        btnShow.setFont(new Font("Arial", Font.BOLD, 26));
        btnShow.setFocusable(false);

        gbc.gridx = 0;
        gbc.gridy = 0;
        topPanel.add(lblPLName, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        topPanel.add(txtPLName, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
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
                textArea.append(String.valueOf((char) b));
            }
        });


        btnShow.addActionListener(e -> {
            String plName = txtPLName.getText().trim();

            if (plName.isEmpty()) {
                JOptionPane.showMessageDialog(
                        null,
                        "Please enter ProductLine name",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            textArea.setText("");
            System.setOut(printStream);
            f.showProductForPL(plName);
        });

        setVisible(true);
    }
}