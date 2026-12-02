
public class Fee {

    private int studentId;
    private double amount;
    private String date;
    private String status;

    public Fee(int studentId, double amount, String date, String status) {
        this.studentId = studentId;
        this.amount = amount;
        this.date = date;
        this.status = status;
    }

    public int getStudentId() {
        return studentId;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public void displayFee() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Fee Amount: " + amount);
        System.out.println("Payment Date: " + date);
        System.out.println("Payment Status: " + status);
        System.out.println("-------------------------");
    }
}

