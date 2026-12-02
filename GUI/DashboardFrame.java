
import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("School Management System - Dashboard");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        panel.setBackground(new Color(235, 245, 255));

        JLabel title = new JLabel(
            "SCHOOL MANAGEMENT DASHBOARD",
            JLabel.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 23));

        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        buttonPanel.setBackground(new Color(235, 245, 255));

        JButton studentButton = new JButton("Student Management");
        JButton teacherButton = new JButton("Teacher Management");
        JButton courseButton = new JButton("Course Management");
        JButton academicButton = new JButton("Academic Information");
        JButton attendanceButton = new JButton("Attendance Management");
        JButton feesButton = new JButton("Fees Management");

        JButton[] buttons = {
            studentButton, teacherButton, courseButton,
            academicButton, attendanceButton, feesButton
        };

        for (JButton button : buttons) {
            button.setFont(new Font("Arial", Font.BOLD, 15));
            buttonPanel.add(button);
        }

        studentButton.addActionListener(e -> new StudentFrame());
        teacherButton.addActionListener(e -> new TeacherFrame());
        courseButton.addActionListener(e -> new CourseFrame());
        academicButton.addActionListener(e -> new AcademicFrame());
        attendanceButton.addActionListener(e -> new AttendanceFrame());
        feesButton.addActionListener(e -> new FeeFrame());

        JButton logoutButton = new JButton("Logout");

        logoutButton.addActionListener(e -> {
            new WelcomeFrame();
            dispose();
        });

        panel.add(title, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(logoutButton, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DashboardFrame());
    }
}
