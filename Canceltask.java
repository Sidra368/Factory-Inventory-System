import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Canceltask extends JFrame {
    Factory f;

    public Canceltask(Factory f) {
        this.f = f;
        this.getContentPane().setBackground(new Color(0x6D2932));
        setTitle("Cancel Task");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTaskId = new JLabel("Task ID:");
        lblTaskId.setFont(new Font("Arial", Font.BOLD, 30));
        lblTaskId.setForeground(Color.LIGHT_GRAY);

        JTextField txtTaskId = new JTextField(20);
        txtTaskId.setFont(new Font("Arial", Font.PLAIN, 28));
        txtTaskId.setForeground(Color.WHITE);
        txtTaskId.setBackground(new Color(50, 50, 50));

        JButton btnCancel = new JButton("Cancel Task");
        btnCancel.setFont(new Font("Arial", Font.BOLD, 30));
        btnCancel.setBackground(Color.BLACK);
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFocusable(false);

        gbc.gridx = 0;
        gbc.gridy = 0;
        add(lblTaskId, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        add(txtTaskId, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        add(btnCancel, gbc);

        btnCancel.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int idT = Integer.parseInt(txtTaskId.getText().trim());

                    boolean success = f.cancelledTask(idT);

                    if (success) {

                        JOptionPane.showMessageDialog(null,
                                "The task has been cancelled successfully!",
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "Task ID not found! Cannot cancel.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }

                    txtTaskId.setText("");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null,
                            "Please enter a valid number for Task ID",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        setVisible(true);
    }
}