
import javax.swing.*;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class TeacherFrame extends JFrame {

    private TeacherRegistration registration;

    public TeacherFrame() {
        registration = new TeacherRegistration();

        setTitle("Teacher Management");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 1, 12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JLabel title = new JLabel("TEACHER MANAGEMENT", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JButton add = new JButton("Add Teacher");
        JButton show = new JButton("Show All Teachers");
        JButton search = new JButton("Search Teacher");
        JButton back = new JButton("Back");

        panel.add(title);
        panel.add(add);
        panel.add(show);
        panel.add(search);
        panel.add(back);

        add.addActionListener(e -> addTeacher());
        show.addActionListener(e -> showTeachers());
        search.addActionListener(e -> searchTeacher());
        back.addActionListener(e -> dispose());

        add(panel);
        setVisible(true);
    }

    private void addTeacher() {
        try {
            String idText = JOptionPane.showInputDialog(this, "Enter Teacher ID:");
            if (idText == null) return;

            int id = Integer.parseInt(idText);

            String name = JOptionPane.showInputDialog(this, "Enter Name:");
            if (name == null) return;

            String ageText = JOptionPane.showInputDialog(this, "Enter Age:");
            if (ageText == null) return;

            int age = Integer.parseInt(ageText);

            String subject = JOptionPane.showInputDialog(this, "Enter Subject:");
            if (subject == null) return;

            String qualification = JOptionPane.showInputDialog(this, "Enter Qualification:");
            if (qualification == null) return;

            Teacher teacher = new Teacher(id, name, age, subject, qualification);

            boolean added = registration.addTeacher(teacher);

            JOptionPane.showMessageDialog(
                this,
                added ? "Teacher Added Successfully!" : "Teacher ID already exists!"
            );

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number!");
        }
    }

    private void showTeachers() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream old = System.out;

        try {
            System.setOut(new PrintStream(output));
            registration.displayTeachers();
        } finally {
            System.setOut(old);
        }

        JOptionPane.showMessageDialog(this, output.toString());
    }

    private void searchTeacher() {
        try {
            String idText = JOptionPane.showInputDialog(this, "Enter Teacher ID:");
            if (idText == null) return;

            int id = Integer.parseInt(idText);

            ByteArrayOutputStream output = new ByteArrayOutputStream();
            PrintStream old = System.out;

            try {
                System.setOut(new PrintStream(output));
                registration.searchTeacher(id);
            } finally {
                System.setOut(old);
            }

            JOptionPane.showMessageDialog(this, output.toString());

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Teacher ID!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TeacherFrame());
    }
}
