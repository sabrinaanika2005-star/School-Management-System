
public class Teacher extends Person {

    private String subject;
    private String qualification;

    public Teacher(int id, String name, int age,
                   String subject, String qualification) {
        super(id, name, age);
        this.subject = subject;
        this.qualification = qualification;
    }

    public String getSubject() {
        return subject;
    }

    public String getQualification() {
        return qualification;
    }

    @Override
    public void displayInfo() {
        displayBasicInfo();
        System.out.println("Subject: " + subject);
        System.out.println("Qualification: " + qualification);
    }
}
