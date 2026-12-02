
public class Attendance {

    private int studentId;
    private String date;
    private String status;

    public Attendance(int studentId, String date, String status) {
        this.studentId = studentId;
        this.date = date;
        this.status = status;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public void displayAttendance() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Date: " + date);
        System.out.println("Status: " + status);
        System.out.println("--------------------");
    }
}
