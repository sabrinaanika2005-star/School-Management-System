
import javax.swing.*;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class FeeFrame extends JFrame {

    private FeeRegistration registration;

    public FeeFrame() {
        registration = new FeeRegistration();

        setTitle("Fees Management");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 1, 12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JLabel title = new JLabel("FEES MANAGEMENT", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JButton add = new JButton("Add Fee Record");
        JButton show = new JButton("Show All Fees");
        JButton search = new JButton("Search Fee");
        JButton back = new JButton("Back");

        panel.add(title);
        panel.add(add);
        panel.add(show);
        panel.add(search);
        panel.add(back);

        add.addActionListener(e -> addFee());
        show.addActionListener(e -> showFees());
        search.addActionListener(e -> searchFee());
        back.addActionListener(e -> dispose());

        add(panel);
        setVisible(true);
    }

    private void addFee() {
        try {
            String idText = JOptionPane.showInputDialog(this, "Enter Student ID:");
            if (idText == null) return;
            int id = Integer.parseInt(idText);

            String amountText = JOptionPane.showInputDialog(this, "Enter Fee Amount:");
            if (amountText == null) return;
            double amount = Double.parseDouble(amountText);

            String date = JOptionPane.showInputDialog(this, "Enter Date (DD-MM-YYYY):");
            if (date == null) return;

            String[] options = {"Paid", "Unpaid"};
            String status = (String) JOptionPane.showInputDialog(
                this, "Select Fee Status:", "Fee Status",
                JOptionPane.QUESTION_MESSAGE, null, options, options[0]
            );

            if (status == null) return;

            registration.addFee(new Fee(id, amount, date, status));

            JOptionPane.showMessageDialog(this, "Fee Record Saved Successfully!");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
        }
    }

    private void showFees() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream old = System.out;

        try {
            System.setOut(new PrintStream(output));
            registration.showAllFees();
        } finally {
            System.setOut(old);
        }

        JOptionPane.showMessageDialog(this, output.toString());
    }

    private void searchFee() {
        try {
            String idText = JOptionPane.showInputDialog(this, "Enter Student ID:");
            if (idText == null) return;

            int id = Integer.parseInt(idText);

            ByteArrayOutputStream output = new ByteArrayOutputStream();
            PrintStream old = System.out;

            try {
                System.setOut(new PrintStream(output));
                registration.searchFee(id);
            } finally {
                System.setOut(old);
            }

            JOptionPane.showMessageDialog(this, output.toString());

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Student ID!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FeeFrame());
    }
}


