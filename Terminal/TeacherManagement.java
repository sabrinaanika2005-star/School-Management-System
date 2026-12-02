
public class TeacherManagement {

    private TeacherRegistration registration = new TeacherRegistration();

    // Add Teacher
    public void addTeacher() {

        System.out.println("\n===== Add New Teacher =====");

        System.out.print("Enter Teacher ID: ");
        int id = Main.sc.nextInt();
        Main.sc.nextLine();

        System.out.print("Enter Teacher Name: ");
        String name = Main.sc.nextLine();

        System.out.print("Enter Age: ");
        int age = Main.sc.nextInt();
        Main.sc.nextLine();

        System.out.print("Enter Subject: ");
        String subject = Main.sc.nextLine();

        System.out.print("Enter Qualification: ");
        String qualification = Main.sc.nextLine();

        Teacher teacher = new Teacher(
            id, name, age, subject, qualification
        );

        registration.addTeacher(teacher);
    }

    // Show All Teachers
    public void showTeachers() {
        registration.displayTeachers();
    }

    // Search Teacher
    public void searchTeacher() {

        System.out.println("\n===== Search Teacher =====");

        System.out.print("Enter Teacher ID: ");
        int id = Main.sc.nextInt();
        Main.sc.nextLine();

        registration.searchTeacher(id);
    }

    // Update Teacher
    public void updateTeacher() {

        System.out.println("\n===== Update Teacher =====");

        System.out.print("Enter Teacher ID to Update: ");
        int id = Main.sc.nextInt();
        Main.sc.nextLine();

        System.out.print("Enter New Name: ");
        String name = Main.sc.nextLine();

        System.out.print("Enter New Age: ");
        int age = Main.sc.nextInt();
        Main.sc.nextLine();

        System.out.print("Enter New Subject: ");
        String subject = Main.sc.nextLine();

        System.out.print("Enter New Qualification: ");
        String qualification = Main.sc.nextLine();

        Teacher updatedTeacher = new Teacher(
            id, name, age, subject, qualification
        );

        if (registration.updateTeacher(id, updatedTeacher)) {
            System.out.println("Teacher Updated Successfully!");
        } else {
            System.out.println("Teacher ID Not Found!");
        }
    }
}
