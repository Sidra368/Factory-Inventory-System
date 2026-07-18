import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Manageitems extends JFrame implements ActionListener {

    JButton button1 = new JButton("Add");
    JButton button2 = new JButton("Show items");

    JButton button3 = new JButton("Edit");
    JButton button4 = new JButton("Delete");

    JButton button5 = new JButton("Search & Filter");

    JPanel panel = new JPanel(new GridBagLayout());

    Factory f = new Factory();

    public Manageitems(Factory f) {
        this.f = f;
        panel.setBackground(new Color(0x6D2932));

        this.getContentPane().setBackground(new Color(0x6D2932));
        button1.setBackground(new Color(0xE8D8C4));
        button2.setBackground(new Color(0xE8D8C4));
        button3.setBackground(new Color(0xE8D8C4));
        button4.setBackground(new Color(0xE8D8C4));
        button5.setBackground(new Color(0xE8D8C4));

        button1.setFocusable(false);
        button2.setFocusable(false);
        button3.setFocusable(false);
        button4.setFocusable(false);
        button5.setFocusable(false);

        getContentPane().setBackground(new Color(0x5D292C));
        setTitle("items");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(420, 420);
        button1.addActionListener(this);
        button2.addActionListener(this);
        button3.addActionListener(this);
        button4.addActionListener(this);
        button5.addActionListener(this);
        add(button1);
        add(button2);
        add(button3);
        add(button4);
        add(button5);

        Font font = new Font("Arial", Font.BOLD, 30);
        button1.setFont(font);
        button2.setFont(font);
        button3.setFont(font);
        button4.setFont(font);
        button5.setFont(font);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new GridBagLayout());
        button1.setPreferredSize(new Dimension(500, 140));
        button2.setPreferredSize(new Dimension(500, 140));
        button3.setPreferredSize(new Dimension(500, 140));
        button4.setPreferredSize(new Dimension(500, 140));
        button5.setPreferredSize(new Dimension(500, 140));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(button1, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        panel.add(button2, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(button3, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(button4, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panel.add(button5, gbc);

        setContentPane(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == button1) {
            new Additem(f).setVisible(true);
        }
        if (e.getSource() == button2) {
            new Showitems(f).setVisible(true);
        }
        if (e.getSource() == button3) {
            new Edititem(f).setVisible(true);
        }
        if (e.getSource() == button4) {
            Deleteitem d = new Deleteitem(f);
        }
        if (e.getSource() == button5) {
            try {
                new Searchitem(f).setVisible(true);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
