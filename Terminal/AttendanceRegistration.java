
import java.io.*;
import java.util.ArrayList;

public class AttendanceRegistration {

    private ArrayList<Attendance> attendanceList;
    private final String FILE_NAME = "attendance.txt";

    public AttendanceRegistration() {
        attendanceList = new ArrayList<>();
        loadAttendance();
    }

    public void markAttendance(Attendance attendance) {

        for (Attendance record : attendanceList) {
            if (record.getStudentId() == attendance.getStudentId()
                    && record.getDate().equals(attendance.getDate())) {

                System.out.println("Attendance already recorded today!");
                return;
            }
        }

        attendanceList.add(attendance);
        saveAttendance();

        System.out.println("Attendance Saved Successfully!");
    }

    private void loadAttendance() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 3) {
                    int id = Integer.parseInt(data[0]);

                    Attendance attendance =
                            new Attendance(id, data[1], data[2]);

                    attendanceList.add(attendance);
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading attendance data.");
        }
    }

    private void saveAttendance() {

        try (PrintWriter writer =
                new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Attendance attendance : attendanceList) {

                writer.println(
                    attendance.getStudentId() + "|"
                    + attendance.getDate() + "|"
                    + attendance.getStatus()
                );
            }

        } catch (IOException e) {
            System.out.println("Error saving attendance data.");
        }
    }

    public void showAllAttendance() {

        if (attendanceList.isEmpty()) {
            System.out.println("No attendance records found.");
            return;
        }

        for (Attendance attendance : attendanceList) {
            attendance.displayAttendance();
        }
    }

    public void searchAttendance(int studentId) {

        boolean found = false;

        for (Attendance attendance : attendanceList) {

            if (attendance.getStudentId() == studentId) {
                attendance.displayAttendance();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No attendance record found.");
        }
    }
}
