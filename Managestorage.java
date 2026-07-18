import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.*;
import java.awt.*;

public class Managestorage extends JFrame {
    JButton button1 = new JButton("manage the items");
    JButton button2 = new JButton("save into files");
    Factory f;

    public Managestorage(Factory f) {
        this.f = f;

        JPanel panel = new JPanel(new GridBagLayout());
        setTitle("manage the storage");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(420, 420);

        panel.setBackground(new Color(0x6D2932));
        this.getContentPane().setBackground(new Color(0x6D2932));
        button1.setBackground(new Color(0xE8D8C4));

        button2.setBackground(new Color(0xE8D8C4));
        button1.setFocusable(false);
        button2.setFocusable(false);
        getContentPane().setBackground(new Color(0x5D292C));

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(420, 420);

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

        button1.addActionListener(e -> {
            new Manageitems(f).setVisible(true);
        });
        button2.addActionListener(e -> {
                    InventoryWriting writerI = new InventoryWriting("items.csv");
                    writerI.saveFileItems(f);

                    InventoryWriting writerPL = new InventoryWriting("product lines.csv");
                    writerPL.saveFileProductLines(f);

                    InventoryWriting writerT = new InventoryWriting("tasks.csv");
                    writerT.saveFileTasks(f);

                    JOptionPane.showMessageDialog(this, "Inventory saved successfully!");
                }
        );
    }
}