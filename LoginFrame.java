import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class LoginFrame extends JFrame implements ActionListener {

    JFrame frame = new JFrame();

    JButton loginButton = new JButton("Login");
    JButton resetButton = new JButton("Reset");
    JTextField userIDField = new JTextField(20);
    JPasswordField userPasswordField = new JPasswordField(20);
    JLabel userIDLabel = new JLabel("user name:");
    JLabel userPasswordLabel = new JLabel("password:");
    JLabel messageLabel = new JLabel();

    JPanel panel = new JPanel(new GridBagLayout());


    HashMap<String, String> logininfo;

    Factory f;

    public LoginFrame(HashMap<String, String> loginInfoOriginal, Factory f) {

        this.f = f;

        frame.getContentPane().setBackground(new Color(0x6D2932));
        logininfo = loginInfoOriginal;

        userPasswordLabel.setBounds(50, 150, 75, 25);
        userIDLabel.setBounds(50, 150, 75, 25);
        messageLabel.setBounds(125, 250, 250, 35);
        messageLabel.setOpaque(false);
        messageLabel.setFont(new Font(null, Font.ITALIC, 25));

        userIDField.setBounds(125, 100, 200, 25);
        userPasswordField.setBounds(125, 150, 200, 25);

        Dimension btnsize = new Dimension(180, 50);
        loginButton.setPreferredSize(btnsize);
        loginButton.setFocusable(false);
        loginButton.addActionListener(this);

        resetButton.setPreferredSize(btnsize);
        resetButton.setFocusable(false);
        resetButton.addActionListener(this);

        userIDLabel.setFont(new Font("Arial", Font.BOLD, 20));

        panel.setBackground(new Color(0x6D2932));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.fill = new GridBagConstraints().HORIZONTAL;
        userIDLabel.setForeground(Color.white);
        userIDField.setFont(new Font("Arial", Font.BOLD, 20));
        userIDField.setFont(new Font("Arial", Font.BOLD, 18));
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        panel.add(userIDLabel, c);
        c.gridy = 1;
        panel.add(userIDField, c);
        userPasswordLabel.setForeground(Color.white);
        userPasswordLabel.setFont(new Font("Arial", Font.BOLD, 20));
        c.gridy = 2;
        panel.add(userPasswordLabel, c);
        userPasswordField.setFont(new Font("Arial", Font.BOLD, 18));
        c.gridy = 3;
        panel.add(userPasswordField, c);
        c.gridwidth = 1;
        c.gridy = 4;
        c.gridx = 0;
        panel.add(loginButton, c);
        c.gridx = 1;
        panel.add(resetButton, c);
        frame.add(panel);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);

        frame.setLayout(new GridBagLayout());
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == resetButton) {
            userIDField.setText("");
            userPasswordField.setText("");
        }
        if (e.getSource() == loginButton) {
            String userID = userIDField.getText();
            String password = String.valueOf(userPasswordField.getPassword());
            if (logininfo.containsKey(userID)) {
                if (logininfo.get(userID).equals(password)) {
                    JOptionPane.showConfirmDialog(this, "login succefully", "success", JOptionPane.INFORMATION_MESSAGE);
                    messageLabel.setText("Login successful");

                    ChooseFrame choose = new ChooseFrame(userID, f);
                } else {
                    JOptionPane.showMessageDialog(this, "wrong password", "wrong", JOptionPane.ERROR_MESSAGE);
                }

            } else {
                JOptionPane.showMessageDialog(this, "username not found", "warning", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}
























   





















