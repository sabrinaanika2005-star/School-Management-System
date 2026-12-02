
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class LoginFrame extends JFrame {

    private final String FILE_NAME = "users.txt";

    public LoginFrame() {
        setTitle("School Management System - Login");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 1, 12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        panel.setBackground(new Color(235, 245, 255));

        JLabel title = new JLabel("SCHOOL MANAGEMENT LOGIN", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JButton adminButton = new JButton("Admin Login");
        JButton registerButton = new JButton("User Registration");
        JButton userButton = new JButton("User Login");
        JButton exitButton = new JButton("Exit");

        panel.add(title);
        panel.add(adminButton);
        panel.add(registerButton);
        panel.add(userButton);
        panel.add(exitButton);

        adminButton.addActionListener(e -> adminLogin());
        registerButton.addActionListener(e -> registerUser());
        userButton.addActionListener(e -> userLogin());
        exitButton.addActionListener(e -> System.exit(0));

        add(panel);
        setVisible(true);
    }

    private void adminLogin() {
        String username = JOptionPane.showInputDialog(this, "Admin Username:");
        if (username == null) return;

        String password = JOptionPane.showInputDialog(this, "Admin Password:");
        if (password == null) return;

        if (username.equals("admin") && password.equals("1234")) {
            JOptionPane.showMessageDialog(this, "Admin Login Successful!");
            openDashboard();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Admin Username or Password!");
        }
    }

    private void registerUser() {
        String username = JOptionPane.showInputDialog(this, "Create Username:");
        if (username == null) return;

        String password = JOptionPane.showInputDialog(this, "Create Password:");
        if (password == null) return;

        if (username.trim().isEmpty() || password.trim().isEmpty()
                || username.contains("|") || password.contains("|")
                || username.equals("admin")) {
            JOptionPane.showMessageDialog(this, "Invalid Username or Password!");
            return;
        }

        ArrayList<String> users = loadUsers();

        for (String user : users) {
            String[] data = user.split("\\|", -1);
            if (data.length == 2 && data[0].equals(username)) {
                JOptionPane.showMessageDialog(this, "Username already exists!");
                return;
            }
        }

        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write(username + "|" + password + "\n");
            JOptionPane.showMessageDialog(this, "Registration Successful!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving user data!");
        }
    }

    private void userLogin() {
        String username = JOptionPane.showInputDialog(this, "Enter Username:");
        if (username == null) return;

        String password = JOptionPane.showInputDialog(this, "Enter Password:");
        if (password == null) return;

        ArrayList<String> users = loadUsers();

        for (String user : users) {
            String[] data = user.split("\\|", -1);
            if (data.length == 2 && data[0].equals(username)
                    && data[1].equals(password)) {
                JOptionPane.showMessageDialog(this, "User Login Successful!");
                openDashboard();
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Invalid Username or Password!");
    }

    private ArrayList<String> loadUsers() {
        ArrayList<String> users = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) return users;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                users.add(line);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error loading user data!");
        }

        return users;
    }

    private void openDashboard() {
        dispose();
        new DashboardFrame();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}
