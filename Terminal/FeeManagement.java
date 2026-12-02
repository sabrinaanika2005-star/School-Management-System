
import java.time.LocalDate;

public class FeeManagement {

    private FeeRegistration registration;

    public FeeManagement() {
        registration = new FeeRegistration();
    }

    public void addFee() {
        System.out.println("\n===== Add Student Fee =====");

        int studentId = Main.readInt("Enter Student ID: ");

        System.out.print("Enter Fee Amount: ");
        double amount;

        try {
            amount = Double.parseDouble(Main.sc.nextLine());

            if (amount <= 0) {
                System.out.println("Amount must be greater than zero!");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid amount!");
            return;
        }

        System.out.println("1. Paid");
        System.out.println("2. Unpaid");

        int choice = Main.readInt("Enter Payment Status: ");

        String status;

        if (choice == 1) {
            status = "Paid";
        } else if (choice == 2) {
            status = "Unpaid";
        } else {
            System.out.println("Invalid choice!");
            return;
        }

        String date = LocalDate.now().toString();

        Fee fee = new Fee(studentId, amount, date, status);

        registration.addFee(fee);
    }

    public void showFees() {
        System.out.println("\n===== All Fee Records =====");
        registration.showAllFees();
    }

    public void searchFee() {
        System.out.println("\n===== Search Fee Record =====");

        int studentId = Main.readInt("Enter Student ID: ");

        registration.searchFee(studentId);
    }
}
