
public class StudentManagement {

    private Registration registration;

    public StudentManagement() {
        registration = new Registration();
    }

    // Add Student
    public void addStudent() {

        System.out.println("\n===== Add New Student =====");

        int id = Main.readInt("Enter Student ID: ");

        System.out.print("Enter Student Name: ");
        String name = Main.sc.nextLine();

        int age = Main.readInt("Enter Student Age: ");

        System.out.print("Enter Class Name: ");
        String className = Main.sc.nextLine();

        System.out.print("Enter Section: ");
        String section = Main.sc.nextLine();

        Student student = new Student(id, name, age, className, section);

        registration.registerStudent(student);
    }

    // Show All Students
    public void showStudents() {
        registration.displayStudents();
    }

    // Search Student
    public void searchStudent() {

        System.out.println("\n===== Search Student =====");

        int id = Main.readInt("Enter Student ID: ");

        registration.searchStudent(id);
    }

    // Update Student
    public void updateStudent() {

        System.out.println("\n===== Update Student =====");

        int id = Main.readInt("Enter Student ID: ");

        System.out.print("Enter New Student Name: ");
        String name = Main.sc.nextLine();

        int age = Main.readInt("Enter New Age: ");

        System.out.print("Enter New Class: ");
        String className = Main.sc.nextLine();

        System.out.print("Enter New Section: ");
        String section = Main.sc.nextLine();

        Student updatedStudent =
            new Student(id, name, age, className, section);

        if (registration.updateStudent(id, updatedStudent)) {
            System.out.println("Student Updated Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }
    }

    // Delete Student
    public void deleteStudent() {

        System.out.println("\n===== Delete Student =====");

        int id = Main.readInt("Enter Student ID: ");

        if (registration.deleteStudent(id)) {
            System.out.println("Student Deleted Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }
    }
}
