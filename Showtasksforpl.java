import java.io.OutputStream;
import java.io.PrintStream;
import javax.swing.*;
import java.awt.*;
import java.io.PrintStream;
import java.io.OutputStream;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class Showtasksforpl extends JFrame {

    Factory f;

    public Showtasksforpl(Factory f) {
        this.f = f;

        setTitle("Show Tasks for Product Line");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());


        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(0x6D2932));

        JLabel lbl = new JLabel("Product Line Name:");
        lbl.setFont(new Font("Arial", Font.BOLD, 26));
        lbl.setForeground(Color.LIGHT_GRAY);

        JTextField txtLineName = new JTextField(20);
        txtLineName.setFont(new Font("Arial", Font.PLAIN, 24));

        JButton btnShow = new JButton("Show Tasks");
        btnShow.setFont(new Font("Arial", Font.BOLD, 24));
        btnShow.setFocusable(false);

        topPanel.add(lbl);
        topPanel.add(txtLineName);
        topPanel.add(btnShow);

        add(topPanel, BorderLayout.NORTH);


        JTextArea textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 20));
        textArea.setEditable(false);

        JScrollPane scroll = new JScrollPane(textArea);
        add(scroll, BorderLayout.CENTER);


        PrintStream ps = new PrintStream(new OutputStream() {
            @Override
            public void write(int b) {
                textArea.append(String.valueOf((char) b));
            }
        });
        System.setOut(ps);


        btnShow.addActionListener(e -> {
            textArea.setText("");
            String name = txtLineName.getText().trim();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(
                        null,
                        "Please enter product line name",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }


            f.showTasksForProductLine(name);
        });

        setVisible(true);
    }
}