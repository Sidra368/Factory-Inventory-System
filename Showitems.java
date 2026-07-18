import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.io.OutputStream;
import java.io.PrintStream;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class Showitems extends JFrame {
    Factory f;
    JTextArea textArea;

    public Showitems(Factory f) {
        this.f = f;
        setTitle("All items");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel();
        JButton btnShow = new JButton("Show All Items");
        btnShow.setFont(new Font("Arial", Font.BOLD, 26));
        btnShow.setBackground(Color.WHITE);
        btnShow.setForeground(Color.black);
        btnShow.setFocusable(false);
        topPanel.add(btnShow);
        topPanel.setBackground(new Color(0x6D2932));
        add(topPanel, BorderLayout.NORTH);

        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 22));
        textArea.setEditable(false);
        textArea.setForeground(Color.BLACK);
        textArea.setBackground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        PrintStream printStream = new PrintStream(new OutputStream() {
            StringBuilder sb = new StringBuilder();

            @Override
            public void write(int b) {
                char c = (char) b;
                sb.append(c);
                if (c == '\n') {
                    textArea.append(sb.toString());
                    sb.setLength(0);
                }
            }
        });

        btnShow.addActionListener(e -> {
            textArea.setText("");
            System.setOut(printStream);

            f.printer();
        });
        setVisible(true);
    }
}