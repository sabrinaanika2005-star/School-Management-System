
public class Course {

    private int courseId;
    private String courseName;
    private String teacherName;
    private int credit;

    public Course(int courseId, String courseName, String teacherName, int credit) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.teacherName = teacherName;
        this.credit = credit;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public int getCredit() {
        return credit;
    }

    public void displayCourse() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Teacher Name: " + teacherName);
        System.out.println("Credit: " + credit);
    }
}

