
import java.time.LocalDate;

public class AttendanceManagement {

    private AttendanceRegistration registration;

    public AttendanceManagement() {
        registration = new AttendanceRegistration();
    }

    public void markAttendance() {

        System.out.println("\n===== Mark Attendance =====");

        int studentId = Main.readInt("Enter Student ID: ");

        System.out.println("1. Present");
        System.out.println("2. Absent");

        int choice = Main.readInt("Enter attendance status: ");

        String status;

        if (choice == 1) {
            status = "Present";
        } else if (choice == 2) {
            status = "Absent";
        } else {
            System.out.println("Invalid status choice!");
            return;
        }

        String date = LocalDate.now().toString();

        Attendance attendance =
                new Attendance(studentId, date, status);

        registration.markAttendance(attendance);
    }

    public void showAttendance() {

        System.out.println("\n===== All Attendance Records =====");

        registration.showAllAttendance();
    }

    public void searchAttendance() {

        System.out.println("\n===== Search Attendance =====");

        int studentId = Main.readInt("Enter Student ID: ");

        registration.searchAttendance(studentId);
    }
}
