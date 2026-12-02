
public class Result {

    private int studentId;
    private int courseId;
    private double marks;

    public Result(int studentId, int courseId, double marks) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public double getMarks() {
        return marks;
    }

    public void displayResult() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Course ID: " + courseId);
        System.out.println("Marks: " + marks);
    }
}
