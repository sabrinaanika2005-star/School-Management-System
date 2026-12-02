
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class TeacherRegistration {

    private ArrayList<Teacher> teachers = new ArrayList<>();

    public TeacherRegistration() {
        loadTeachers();
    }

    // Add Teacher
    public boolean addTeacher(Teacher teacher) {

        for (Teacher t : teachers) {
            if (t.getId() == teacher.getId()) {
                System.out.println("This Teacher ID already exists!");
                return false;
            }
        }

        teachers.add(teacher);
        saveTeachers();

        System.out.println("Teacher Added Successfully!");
        return true;
    }

    // Load Teacher Data from File
    private void loadTeachers() {

        File file = new File("teachers.txt");

        if (!file.exists()) {
            return;
        }

        try {
            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] data = line.split("\\|", -1);

                if (data.length == 5) {
                    try {
                        Teacher teacher = new Teacher(
                            Integer.parseInt(data[0]),
                            data[1],
                            Integer.parseInt(data[2]),
                            data[3],
                            data[4]
                        );

                        teachers.add(teacher);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid teacher record skipped.");
                    }
                }
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error loading teacher data.");
        }
    }

    // Save Teacher Data to File
    private void saveTeachers() {

        try {
            FileWriter writer = new FileWriter("teachers.txt");

            for (Teacher teacher : teachers) {

                writer.write(
                    teacher.getId() + "|" +
                    teacher.getName() + "|" +
                    teacher.getAge() + "|" +
                    teacher.getSubject() + "|" +
                    teacher.getQualification() + "\n"
                );
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving teacher data.");
        }
    }

    // Display All Teachers
    public void displayTeachers() {

        if (teachers.isEmpty()) {
            System.out.println("No teachers found.");
            return;
        }

        System.out.println("\n===== Teacher List =====");

        for (Teacher teacher : teachers) {
            teacher.displayInfo();
            System.out.println("--------------------");
        }
    }

    // Search Teacher by ID
    public void searchTeacher(int id) {

        for (Teacher teacher : teachers) {

            if (teacher.getId() == id) {
                System.out.println("\nTeacher Found!");
                teacher.displayInfo();
                return;
            }
        }

        System.out.println("Teacher Not Found!");
    }

    // Update Teacher
    public boolean updateTeacher(int id, Teacher updatedTeacher) {

        for (int i = 0; i < teachers.size(); i++) {

            if (teachers.get(i).getId() == id) {

                teachers.set(i, updatedTeacher);
                saveTeachers();

                return true;
            }
        }

        return false;
    }
}

