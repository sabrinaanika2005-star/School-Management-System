
import javax.swing.*;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class CourseFrame extends JFrame {

    private CourseRegistration registration;

    public CourseFrame() {
        registration = new CourseRegistration();

        setTitle("Course Management");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 1, 12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JLabel title = new JLabel("COURSE MANAGEMENT", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JButton add = new JButton("Add Course");
        JButton show = new JButton("Show All Courses");
        JButton back = new JButton("Back");

        panel.add(title);
        panel.add(add);
        panel.add(show);
        panel.add(back);

        add.addActionListener(e -> addCourse());
        show.addActionListener(e -> showCourses());
        back.addActionListener(e -> dispose());

        add(panel);
        setVisible(true);
    }

    private void addCourse() {
        try {
            String idText = JOptionPane.showInputDialog(this, "Enter Course ID:");
            if (idText == null) return;
            int id = Integer.parseInt(idText);

            String name = JOptionPane.showInputDialog(this, "Enter Course Name:");
            if (name == null) return;

            String teacher = JOptionPane.showInputDialog(this, "Enter Teacher Name:");
            if (teacher == null) return;

            String creditText = JOptionPane.showInputDialog(this, "Enter Course Credit:");
            if (creditText == null) return;
            int credit = Integer.parseInt(creditText);

            Course course = new Course(id, name, teacher, credit);

            boolean added = registration.addCourse(course);

            JOptionPane.showMessageDialog(
                this,
                added ? "Course Added Successfully!" : "Course ID already exists!"
            );

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
        }
    }

    private void showCourses() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream old = System.out;

        try {
            System.setOut(new PrintStream(output));
            registration.displayCourses();
        } finally {
            System.setOut(old);
        }

        JOptionPane.showMessageDialog(this, output.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CourseFrame());
    }
}
