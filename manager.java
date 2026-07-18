import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class manager extends JFrame implements ActionListener {
    JButton button1 = new JButton("add new productline");
    JButton button2 = new JButton("productline status");
    JButton button3 = new JButton("show Performance of PL");
    JPanel panel = new JPanel(new GridBagLayout());
    Factory f;

    public manager(Factory f) {
        this.f = f;
        panel.setBackground(new Color(0x6D2932));

        this.getContentPane().setBackground(new Color(0x6D2932));

        button1.setBackground(new Color(0xE8D8C4));

        button2.setBackground(new Color(0xE8D8C4));

        button3.setBackground(new Color(0xE8D8C4));

        button1.setFocusable(false);
        button2.setFocusable(false);
        button3.setFocusable(false);

        button1.addActionListener(this);
        button2.addActionListener(this);
        button3.addActionListener(this);
        setTitle("manager");
        getContentPane().setBackground(new Color(0x561C24));

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.setSize(420, 420);
        setLayout(null);
        add(button1);
        add(button2);
        add(button3);

        Font font = new Font("Arial", Font.BOLD, 30);
        button1.setFont(font);
        button2.setFont(font);
        button3.setFont(font);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new GridBagLayout());

        button1.setPreferredSize(new Dimension(500, 140));
        button2.setPreferredSize(new Dimension(500, 140));
        button3.setPreferredSize(new Dimension(500, 140));
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(20, 0, 20, 0);
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(button1, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(button2, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(button3, gbc);

        setContentPane(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == button1) {
            new Newproductline(f).setVisible(true);
        }
        if (e.getSource() == button2) {
            new Newstatus(f).setVisible(true);
        }
        if (e.getSource() == button3) {
            new Show(f).setVisible(true);
        }
    }
}
