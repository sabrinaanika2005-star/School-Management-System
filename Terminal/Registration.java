
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Registration {

    private ArrayList<Student> students = new ArrayList<>();

    public Registration() {
        loadStudents();
    }

    // Register Student
    public void registerStudent(Student student) {

        for (Student s : students) {
            if (s.getId() == student.getId()) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        students.add(student);
        saveStudents();
        System.out.println("\nStudent Registered Successfully!");
    }

    // Load Students
    private void loadStudents() {
        try {
            File file = new File("students.txt");

            if (!file.exists()) {
                return;
            }

            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                String[] data = reader.nextLine().split("\\|", -1);

                if (data.length == 5) {
                    try {
                        Student student = new Student(
                            Integer.parseInt(data[0]),
                            data[1],
                            Integer.parseInt(data[2]),
                            data[3],
                            data[4]
                        );

                        students.add(student);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid student data skipped.");
                    }
                }
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error loading student data.");
        }
    }

    // Save Students
    private void saveStudents() {
        try {
            FileWriter writer = new FileWriter("students.txt");

            for (Student student : students) {
                writer.write(
                    student.getId() + "|" +
                    student.getName() + "|" +
                    student.getAge() + "|" +
                    student.getClassName() + "|" +
                    student.getSection() + "\n"
                );
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving student data.");
        }
    }

    // Display Students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("\nNo students registered yet.");
            return;
        }

        System.out.println("\n===== Student List =====");

        for (Student student : students) {
            student.displayInfo();
            System.out.println("--------------------");
        }
    }

    // Search Student
    public void searchStudent(int id) {

        boolean found = false;

        for (Student student : students) {
            if (student.getId() == id) {
                System.out.println("\n===== Student Found =====");
                student.displayInfo();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\nStudent Not Found!");
        }
    }

    // Update Student
    public boolean updateStudent(int id, Student updatedStudent) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId() == id) {
                students.set(i, updatedStudent);
                saveStudents();
                return true;
            }
        }

        return false;
    }

    // Delete Student
    public boolean deleteStudent(int id) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId() == id) {
                students.remove(i);
                saveStudents();
                return true;
            }
        }

        return false;
    }
}
