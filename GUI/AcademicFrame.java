
import javax.swing.*;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class AcademicFrame extends JFrame {

    private ResultRegistration registration;

    public AcademicFrame() {
        registration = new ResultRegistration();

        setTitle("Academic Information");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 1, 12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JLabel title = new JLabel("ACADEMIC INFORMATION", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JButton add = new JButton("Add Student Result");
        JButton show = new JButton("Show All Results");
        JButton search = new JButton("Search Student Record");
        JButton back = new JButton("Back");

        panel.setLayout(new GridLayout(5, 1, 12, 12));
        panel.add(title);
        panel.add(add);
        panel.add(show);
        panel.add(search);
        panel.add(back);

        add.addActionListener(e -> addResult());
        show.addActionListener(e -> showResults());
        search.addActionListener(e -> searchResult());
        back.addActionListener(e -> dispose());

        add(panel);
        setVisible(true);
    }

    private void addResult() {
        try {
            String studentText = JOptionPane.showInputDialog(this, "Enter Student ID:");
            if (studentText == null) return;
            int studentId = Integer.parseInt(studentText);

            String courseText = JOptionPane.showInputDialog(this, "Enter Course ID:");
            if (courseText == null) return;
            int courseId = Integer.parseInt(courseText);

            String marksText = JOptionPane.showInputDialog(this, "Enter Marks (0-100):");
            if (marksText == null) return;
            double marks = Double.parseDouble(marksText);

            Result result = new Result(studentId, courseId, marks);
            boolean added = registration.addResult(result);

            JOptionPane.showMessageDialog(
                this,
                added ? "Result Added Successfully!" : "Marks must be between 0 and 100!"
            );

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
        }
    }

    private void showResults() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream old = System.out;

        try {
            System.setOut(new PrintStream(output));
            registration.displayResults();
        } finally {
            System.setOut(old);
        }

        JOptionPane.showMessageDialog(this, output.toString());
    }

    private void searchResult() {
        try {
            String idText = JOptionPane.showInputDialog(this, "Enter Student ID:");
            if (idText == null) return;

            int id = Integer.parseInt(idText);

            ByteArrayOutputStream output = new ByteArrayOutputStream();
            PrintStream old = System.out;

            try {
                System.setOut(new PrintStream(output));
                registration.searchResult(id);
            } finally {
                System.setOut(old);
            }

            JOptionPane.showMessageDialog(this, output.toString());

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Student ID!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AcademicFrame());
    }
}
