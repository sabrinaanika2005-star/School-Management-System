
public class ResultManagement {

    private ResultRegistration registration = new ResultRegistration();

    // Add Student Result
    public void addResult() {

        System.out.println("\n===== Add Student Result =====");

        System.out.print("Enter Student ID: ");
        int studentId = Main.sc.nextInt();
        Main.sc.nextLine();

        System.out.print("Enter Course ID: ");
        int courseId = Main.sc.nextInt();
        Main.sc.nextLine();

        System.out.print("Enter Marks (0-100): ");
        double marks = Main.sc.nextDouble();
        Main.sc.nextLine();

        Result result = new Result(studentId, courseId, marks);

        registration.addResult(result);
    }

    // Show All Results
    public void showResults() {
        registration.displayResults();
    }

    // Search Academic Record
    public void searchResult() {

        System.out.println("\n===== Search Academic Record =====");

        System.out.print("Enter Student ID: ");
        int studentId = Main.sc.nextInt();
        Main.sc.nextLine();

        registration.searchResult(studentId);
    }
}

