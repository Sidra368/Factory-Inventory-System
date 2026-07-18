import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class supervisor extends JFrame implements ActionListener {

    JButton button1 = new JButton("manage the storage");
    JButton button2 = new JButton("manage the productlines");


    JPanel panel = new JPanel(new GridBagLayout());

    Factory f;

    public supervisor(Factory f) {
        this.f = f;

        panel.setBackground(new Color(0x6D2932));


        this.getContentPane().setBackground(new Color(0x6D2932));
        button1.setBackground(new Color(0xE8D8C4));

        button2.setBackground(new Color(0xE8D8C4));
        button1.setFocusable(false);
        button2.setFocusable(false);
        getContentPane().setBackground(new Color(0x5D292C));
        setTitle("supervisor");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(420, 420);

        button1.addActionListener(this);
        button2.addActionListener(this);
        add(button1);
        add(button2);

        Font font = new Font("Arial", Font.BOLD, 30);
        button1.setFont(font);
        button2.setFont(font);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new GridBagLayout());


        button1.setPreferredSize(new Dimension(500, 140));
        button2.setPreferredSize(new Dimension(500, 140));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 0, 20, 0);
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(button1, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(button2, gbc);

        setContentPane(panel);


        setVisible(true);

    }


    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == button1) {

            new Managestorage(f).setVisible(true);
        }

        if (e.getSource() == button2) {
            new Manageline(f).setVisible(true);

        }
    }
}