
public class Student extends Person {

    private String className;
    private String section;

    public Student(int id, String name, int age,
                   String className, String section) {
        super(id, name, age);
        this.className = className;
        this.section = section;
    }

    public String getClassName() {
        return className;
    }

    public String getSection() {
        return section;
    }

    @Override
    public void displayInfo() {
        displayBasicInfo();
        System.out.println("Class: " + className);
        System.out.println("Section: " + section);
    }
}
