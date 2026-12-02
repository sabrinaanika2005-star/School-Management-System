
import javax.swing.*;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class StudentFrame extends JFrame {

    private Registration registration;

    public StudentFrame() {

        registration = new Registration();

        setTitle("Student Management");
        setSize(550, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(6, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        JLabel title = new JLabel("STUDENT MANAGEMENT", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 23));

        JButton addButton = new JButton("Add Student");
        JButton showButton = new JButton("Show All Students");
        JButton searchButton = new JButton("Search Student");
        JButton updateButton = new JButton("Update Student");
        JButton deleteButton = new JButton("Delete Student");

        panel.add(title);
        panel.add(addButton);
        panel.add(showButton);
        panel.add(searchButton);
        panel.add(updateButton);
        panel.add(deleteButton);

        addButton.addActionListener(e -> addStudent());
        showButton.addActionListener(e -> showStudents());
        searchButton.addActionListener(e -> searchStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());

        add(panel);
        setVisible(true);
    }

    private void addStudent() {
        try {
            int id = Integer.parseInt(
                JOptionPane.showInputDialog(this, "Enter Student ID:")
            );

            String name = JOptionPane.showInputDialog(this, "Enter Name:");
            int age = Integer.parseInt(
                JOptionPane.showInputDialog(this, "Enter Age:")
            );

            String className = JOptionPane.showInputDialog(this, "Enter Class:");
            String section = JOptionPane.showInputDialog(this, "Enter Section:");

            if (name == null || className == null || section == null) return;

            registration.registerStudent(
                new Student(id, name, age, className, section)
            );

            JOptionPane.showMessageDialog(this, "Student added. Check result in terminal.");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input.");
        }
    }

    private void showStudents() {
        showOutput(() -> registration.displayStudents());
    }

    private void searchStudent() {
        try {
            String value = JOptionPane.showInputDialog(this, "Enter Student ID:");
            if (value == null) return;

            int id = Integer.parseInt(value);
            showOutput(() -> registration.searchStudent(id));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Student ID.");
        }
    }

    private void updateStudent() {
        try {
            String value = JOptionPane.showInputDialog(this, "Enter Student ID:");
            if (value == null) return;

            int id = Integer.parseInt(value);

            String name = JOptionPane.showInputDialog(this, "Enter New Name:");
            if (name == null) return;

            int age = Integer.parseInt(
                JOptionPane.showInputDialog(this, "Enter New Age:")
            );

            String className = JOptionPane.showInputDialog(this, "Enter New Class:");
            if (className == null) return;

            String section = JOptionPane.showInputDialog(this, "Enter New Section:");
            if (section == null) return;

            Student student = new Student(id, name, age, className, section);

            if (registration.updateStudent(id, student)) {
                JOptionPane.showMessageDialog(this, "Student Updated Successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Student Not Found!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
        }
    }

    private void deleteStudent() {
        try {
            String value = JOptionPane.showInputDialog(this, "Enter Student ID:");
            if (value == null) return;

            int id = Integer.parseInt(value);

            if (registration.deleteStudent(id)) {
                JOptionPane.showMessageDialog(this, "Student Deleted Successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Student Not Found!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Student ID.");
        }
    }

    private void showOutput(Runnable task) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;

        try {
            System.setOut(new PrintStream(output));
            task.run();
        } finally {
            System.setOut(original);
        }

        JTextArea area = new JTextArea(output.toString());
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JOptionPane.showMessageDialog(
            this,
            new JScrollPane(area),
            "Student Information",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentFrame());
    }
}

