import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Password Strength Checker");
        frame.setSize(450, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1, 10, 10));

        JLabel label = new JLabel("Enter Password:");
        JPasswordField passwordField = new JPasswordField(20);
        JButton checkButton = new JButton("Check Strength");
        JLabel resultLabel = new JLabel("", SwingConstants.CENTER);

        panel.add(label);
        panel.add(passwordField);
        panel.add(checkButton);
        panel.add(resultLabel);

        frame.add(panel);
        frame.setVisible(true);

        checkButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String password = new String(passwordField.getPassword());
                String strength = PasswordValidator.checkStrength(password);
                resultLabel.setText("Strength: " + strength);

                // Color coding
                switch(strength) {
                    case "Weak": resultLabel.setForeground(Color.RED); break;
                    case "Medium": resultLabel.setForeground(Color.ORANGE); break;
                    case "Strong": resultLabel.setForeground(Color.GREEN); break;
                }
            }
        });
    }
}
