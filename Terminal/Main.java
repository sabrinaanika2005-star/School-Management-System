
import java.util.Scanner;

public class Main {

    public static Scanner sc = new Scanner(System.in);

    public static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    public static void main(String[] args) {

        Welcome.showWelcome();

        if (!Login.adminLogin()) {
            System.out.println("Login Failed!");
            return;
        }

        StudentManagement studentManagement = new StudentManagement();
        TeacherManagement teacherManagement = new TeacherManagement();
        CourseManagement courseManagement = new CourseManagement();
        ResultManagement resultManagement = new ResultManagement();
        AttendanceManagement attendanceManagement = new AttendanceManagement();
        FeeManagement feeManagement = new FeeManagement();

        while (true) {

            System.out.println("\n===== SCHOOL MANAGEMENT SYSTEM =====");
            System.out.println("1. Student Management");
            System.out.println("2. Teacher Management");
            System.out.println("3. Course Management");
            System.out.println("4. Academic Information");
            System.out.println("5. Attendance Management");
            System.out.println("6. Fees Management");
            System.out.println("7. Exit");

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    while (true) {
                        System.out.println("\n===== STUDENT MANAGEMENT =====");
                        System.out.println("1. Add Student");
                        System.out.println("2. Show All Students");
                        System.out.println("3. Search Student");
                        System.out.println("4. Update Student");
                        System.out.println("5. Delete Student");
                        System.out.println("6. Back");

                        int c = readInt("Enter your choice: ");

                        switch (c) {
                            case 1: studentManagement.addStudent(); break;
                            case 2: studentManagement.showStudents(); break;
                            case 3: studentManagement.searchStudent(); break;
                            case 4: studentManagement.updateStudent(); break;
                            case 5: studentManagement.deleteStudent(); break;
                            case 6: break;
                            default: System.out.println("Invalid choice!");
                        }

                        if (c == 6) break;
                    }
                    break;

                case 2:
                    while (true) {
                        System.out.println("\n===== TEACHER MANAGEMENT =====");
                        System.out.println("1. Add Teacher");
                        System.out.println("2. Show All Teachers");
                        System.out.println("3. Search Teacher");
                        System.out.println("4. Update Teacher");
                        System.out.println("5. Back");

                        int c = readInt("Enter your choice: ");

                        switch (c) {
                            case 1: teacherManagement.addTeacher(); break;
                            case 2: teacherManagement.showTeachers(); break;
                            case 3: teacherManagement.searchTeacher(); break;
                            case 4: teacherManagement.updateTeacher(); break;
                            case 5: break;
                            default: System.out.println("Invalid choice!");
                        }

                        if (c == 5) break;
                    }
                    break;

                case 3:
                    while (true) {
                        System.out.println("\n===== COURSE MANAGEMENT =====");
                        System.out.println("1. Add Course");
                        System.out.println("2. Show All Courses");
                        System.out.println("3. Back");

                        int c = readInt("Enter your choice: ");

                        switch (c) {
                            case 1: courseManagement.addCourse(); break;
                            case 2: courseManagement.showCourses(); break;
                            case 3: break;
                            default: System.out.println("Invalid choice!");
                        }

                        if (c == 3) break;
                    }
                    break;

                case 4:
                    while (true) {
                        System.out.println("\n===== ACADEMIC INFORMATION =====");
                        System.out.println("1. Add Student Result");
                        System.out.println("2. Show All Results");
                        System.out.println("3. Search Student Academic Record");
                        System.out.println("4. Back");

                        int c = readInt("Enter your choice: ");

                        switch (c) {
                            case 1: resultManagement.addResult(); break;
                            case 2: resultManagement.showResults(); break;
                            case 3: resultManagement.searchResult(); break;
                            case 4: break;
                            default: System.out.println("Invalid choice!");
                        }

                        if (c == 4) break;
                    }
                    break;

                case 5:
                    while (true) {
                        System.out.println("\n===== ATTENDANCE MANAGEMENT =====");
                        System.out.println("1. Mark Attendance");
                        System.out.println("2. Show All Attendance");
                        System.out.println("3. Search Attendance");
                        System.out.println("4. Back");

                        int c = readInt("Enter your choice: ");

                        switch (c) {
                            case 1: attendanceManagement.markAttendance(); break;
                            case 2: attendanceManagement.showAttendance(); break;
                            case 3: attendanceManagement.searchAttendance(); break;
                            case 4: break;
                            default: System.out.println("Invalid choice!");
                        }

                        if (c == 4) break;
                    }
                    break;

                case 6:
                    while (true) {
                        System.out.println("\n===== FEES MANAGEMENT =====");
                        System.out.println("1. Add Student Fee");
                        System.out.println("2. Show All Fees");
                        System.out.println("3. Search Fee");
                        System.out.println("4. Back");

                        int c = readInt("Enter your choice: ");

                        switch (c) {
                            case 1: feeManagement.addFee(); break;
                            case 2: feeManagement.showFees(); break;
                            case 3: feeManagement.searchFee(); break;
                            case 4: break;
                            default: System.out.println("Invalid choice!");
                        }

                        if (c == 4) break;
                    }
                    break;

                case 7:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
