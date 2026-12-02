
import javax.swing.*;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class AttendanceFrame extends JFrame {

    private AttendanceRegistration registration;

    public AttendanceFrame() {
        registration = new AttendanceRegistration();

        setTitle("Attendance Management");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 1, 12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JLabel title = new JLabel("ATTENDANCE MANAGEMENT", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 21));

        JButton mark = new JButton("Mark Attendance");
        JButton show = new JButton("Show All Attendance");
        JButton search = new JButton("Search Attendance");
        JButton back = new JButton("Back");

        panel.setLayout(new GridLayout(5, 1, 12, 12));
        panel.add(title);
        panel.add(mark);
        panel.add(show);
        panel.add(search);
        panel.add(back);

        mark.addActionListener(e -> markAttendance());
        show.addActionListener(e -> showAttendance());
        search.addActionListener(e -> searchAttendance());
        back.addActionListener(e -> dispose());

        add(panel);
        setVisible(true);
    }

    private void markAttendance() {
        try {
            String idText = JOptionPane.showInputDialog(this, "Enter Student ID:");
            if (idText == null) return;
            int id = Integer.parseInt(idText);

            String date = JOptionPane.showInputDialog(this, "Enter Date (DD-MM-YYYY):");
            if (date == null || date.trim().isEmpty()) return;

            String[] options = {"Present", "Absent"};
            String status = (String) JOptionPane.showInputDialog(
                this, "Select Attendance Status:", "Attendance",
                JOptionPane.QUESTION_MESSAGE, null, options, options[0]
            );

            if (status == null) return;

            ByteArrayOutputStream output = new ByteArrayOutputStream();
            PrintStream old = System.out;

            try {
                System.setOut(new PrintStream(output));
                registration.markAttendance(new Attendance(id, date, status));
            } finally {
                System.setOut(old);
            }

            JOptionPane.showMessageDialog(this, output.toString());

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Student ID!");
        }
    }

    private void showAttendance() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream old = System.out;

        try {
            System.setOut(new PrintStream(output));
            registration.showAllAttendance();
        } finally {
            System.setOut(old);
        }

        JOptionPane.showMessageDialog(this, output.toString());
    }

    private void searchAttendance() {
        try {
            String idText = JOptionPane.showInputDialog(this, "Enter Student ID:");
            if (idText == null) return;

            int id = Integer.parseInt(idText);

            ByteArrayOutputStream output = new ByteArrayOutputStream();
            PrintStream old = System.out;

            try {
                System.setOut(new PrintStream(output));
                registration.searchAttendance(id);
            } finally {
                System.setOut(old);
            }

            JOptionPane.showMessageDialog(this, output.toString());

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Student ID!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AttendanceFrame());
    }
}
