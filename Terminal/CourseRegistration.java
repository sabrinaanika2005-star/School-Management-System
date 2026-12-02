
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CourseRegistration {

    private ArrayList<Course> courses = new ArrayList<>();

    public CourseRegistration() {
        loadCourses();
    }

    // Add Course
    public boolean addCourse(Course course) {

        for (Course c : courses) {
            if (c.getCourseId() == course.getCourseId()) {
                System.out.println("This Course ID already exists!");
                return false;
            }
        }

        courses.add(course);
        saveCourses();

        System.out.println("Course Added Successfully!");
        return true;
    }

    // Load Courses from File
    private void loadCourses() {

        File file = new File("courses.txt");

        if (!file.exists()) {
            return;
        }

        try {
            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] data = line.split("\\|", -1);

                if (data.length == 4) {
                    try {
                        Course course = new Course(
                            Integer.parseInt(data[0]),
                            data[1],
                            data[2],
                            Integer.parseInt(data[3])
                        );

                        courses.add(course);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid course record skipped.");
                    }
                }
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error loading course data.");
        }
    }

    // Save Courses to File
    private void saveCourses() {

        try {
            FileWriter writer = new FileWriter("courses.txt");

            for (Course course : courses) {

                writer.write(
                    course.getCourseId() + "|" +
                    course.getCourseName() + "|" +
                    course.getTeacherName() + "|" +
                    course.getCredit() + "\n"
                );
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving course data.");
        }
    }

    // Display All Courses
    public void displayCourses() {

        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        System.out.println("\n===== Course List =====");

        for (Course course : courses) {
            course.displayCourse();
            System.out.println("--------------------");
        }
    }
}

