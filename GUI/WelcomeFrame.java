
import javax.swing.*;
import java.awt.*;

public class WelcomeFrame extends JFrame {

    public WelcomeFrame() {

        setTitle("School Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(235, 245, 255));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 10, 12, 10);

        JLabel title = new JLabel("WELCOME TO OUR SCHOOL");
        title.setFont(new Font("Arial", Font.BOLD, 26));

        JLabel subtitle = new JLabel("School Management System");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 18));

        JLabel description = new JLabel(
            "Manage Students, Teachers and School Information"
        );

        JButton startButton = new JButton("Get Started");

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(title, gbc);

        gbc.gridy = 1;
        panel.add(subtitle, gbc);

        gbc.gridy = 2;
        panel.add(description, gbc);

        gbc.gridy = 3;
        panel.add(startButton, gbc);

        startButton.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WelcomeFrame());
    }
}
