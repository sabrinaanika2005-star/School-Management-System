
import java.io.*;
import java.util.ArrayList;

public class FeeRegistration {

    private ArrayList<Fee> feeList;
    private final String FILE_NAME = "fees.txt";

    public FeeRegistration() {
        feeList = new ArrayList<>();
        loadFees();
    }

    public void addFee(Fee fee) {
        feeList.add(fee);
        saveFees();
        System.out.println("Fee Record Saved Successfully!");
    }

    private void loadFees() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|", -1);

                if (data.length == 4) {
                    int id = Integer.parseInt(data[0]);
                    double amount = Double.parseDouble(data[1]);

                    Fee fee = new Fee(id, amount, data[2], data[3]);
                    feeList.add(fee);
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading fee records.");
        }
    }

    private void saveFees() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Fee fee : feeList) {
                writer.println(
                    fee.getStudentId() + "|" +
                    fee.getAmount() + "|" +
                    fee.getDate() + "|" +
                    fee.getStatus()
                );
            }

        } catch (IOException e) {
            System.out.println("Error saving fee records.");
        }
    }

    public void showAllFees() {
        if (feeList.isEmpty()) {
            System.out.println("No fee records found.");
            return;
        }

        for (Fee fee : feeList) {
            fee.displayFee();
        }
    }

    public void searchFee(int studentId) {
        boolean found = false;

        for (Fee fee : feeList) {
            if (fee.getStudentId() == studentId) {
                fee.displayFee();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No fee record found.");
        }
    }
}

