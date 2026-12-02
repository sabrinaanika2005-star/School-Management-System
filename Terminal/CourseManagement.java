
public class CourseManagement {

    private CourseRegistration registration = new CourseRegistration();

    // Add New Course
    public void addCourse() {

        System.out.println("\n===== Add New Course =====");

        System.out.print("Enter Course ID: ");
        int id = Main.sc.nextInt();
        Main.sc.nextLine();

        System.out.print("Enter Course Name: ");
        String name = Main.sc.nextLine();

        System.out.print("Enter Teacher Name: ");
        String teacherName = Main.sc.nextLine();

        System.out.print("Enter Course Credit: ");
        int credit = Main.sc.nextInt();
        Main.sc.nextLine();

        Course course = new Course(id, name, teacherName, credit);

        registration.addCourse(course);
    }

    // Show All Courses
    public void showCourses() {
        registration.displayCourses();
    }
}

