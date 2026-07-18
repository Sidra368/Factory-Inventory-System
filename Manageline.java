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

public class Manageline extends JFrame implements ActionListener {
    JButton button1 = new JButton("Add Task");
    JButton button2 = new JButton("Cancel Task");
    JButton button3 = new JButton("tasks for productline");
    JButton button4 = new JButton(" tasks for product");
    JButton button5 = new JButton("Show productline for p");
    JButton button6 = new JButton("Filter & Search Tasks");
    JButton button7 = new JButton("Show products");
    JButton button8 = new JButton("Show products for pl");
    JButton button9 = new JButton("Most Requested Pr");
    JPanel panel = new JPanel(new GridBagLayout());
    Factory f;

    public Manageline(Factory f) {
        this.f = f;

        setTitle("manage lines");
        this.getContentPane().setBackground(new Color(0x6D2932));
        panel.setBackground(new Color(0x6D2932));
        getContentPane().setBackground(new Color(0x561C24));
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(420, 420);
        button1.setBackground(new Color(0xE8D8C4));
        button2.setBackground(new Color(0xE8D8C4));
        button3.setBackground(new Color(0xE8D8C4));
        button4.setBackground(new Color(0xE8D8C4));
        button5.setBackground(new Color(0xE8D8C4));
        button6.setBackground(new Color(0xE8D8C4));
        button7.setBackground(new Color(0xE8D8C4));
        button8.setBackground(new Color(0xE8D8C4));
        button9.setBackground(new Color(0xE8D8C4));
        button1.setFocusable(false);
        button2.setFocusable(false);
        button3.setFocusable(false);
        button4.setFocusable(false);
        button5.setFocusable(false);
        button6.setFocusable(false);
        button7.setFocusable(false);
        button8.setFocusable(false);
        button9.setFocusable(false);
        getContentPane().setBackground(new Color(0x5D292C));
        button1.addActionListener(this);
        button2.addActionListener(this);
        button3.addActionListener(this);
        button4.addActionListener(this);
        button5.addActionListener(this);
        button6.addActionListener(this);
        button7.addActionListener(this);
        button8.addActionListener(this);
        button9.addActionListener(this);
        add(button1);
        add(button2);
        add(button3);
        add(button4);
        add(button5);
        add(button6);
        add(button7);
        add(button8);
        add(button9);
        Font font = new Font("Arial", Font.BOLD, 16);
        button1.setFont(font);
        button2.setFont(font);
        button3.setFont(font);
        button4.setFont(font);
        button5.setFont(font);
        button6.setFont(font);
        button7.setFont(font);
        button8.setFont(font);
        button9.setFont(font);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new GridBagLayout());
        button1.setPreferredSize(new Dimension(220, 110));
        button2.setPreferredSize(new Dimension(220, 110));
        button3.setPreferredSize(new Dimension(220, 110));
        button4.setPreferredSize(new Dimension(220, 110));
        button5.setPreferredSize(new Dimension(220, 110));
        button6.setPreferredSize(new Dimension(220, 110));
        button7.setPreferredSize(new Dimension(220, 110));
        button8.setPreferredSize(new Dimension(220, 110));
        button9.setPreferredSize(new Dimension(220, 110));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        panel.add(button1, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        panel.add(button2, gbc);

        gbc.gridx = 2;
        gbc.gridy = 0;
        panel.add(button3, gbc);

        gbc.gridx = 3;
        gbc.gridy = 0;
        panel.add(button4, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(button5, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(button6, gbc);

        gbc.gridx = 2;
        gbc.gridy = 1;
        panel.add(button7, gbc);

        gbc.gridx = 3;
        gbc.gridy = 1;
        panel.add(button8, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 4;
        panel.add(button9, gbc);

        setContentPane(panel);

        this.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == button1) {
            new Addtask(f).setVisible(true);
        }
        if (e.getSource() == button2) {
            new Canceltask(f).setVisible(true);
        }
        if (e.getSource() == button3) {
            new Showtasksforpl(f).setVisible(true);
        }
        if (e.getSource() == button4) {
            new Showtasksforp(f).setVisible(true);
        }
        if (e.getSource() == button5) {
            new Showproductlineofproduct(f).setVisible(true);
        }
        if (e.getSource() == button6) {
            new Fitertasks(f).setVisible(true);
        }
        if (e.getSource() == button7) {
            new Showproductsforallpl(f).setVisible(true);

        }
        if (e.getSource() == button8) {
            new Showproductsforpl(f).setVisible(true);
        }
        if (e.getSource() == button9) {
            new Mostreqproduct(f).setVisible(true);
        }
    }
}
