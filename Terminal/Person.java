
public abstract class Person {

    private int id;
    private String name;
    private int age;

    public Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
    // Encapsulation
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Method Overloading$$
    public void displayBasicInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public void displayBasicInfo(String heading) {
        System.out.println("\n===== " + heading + " =====");
        displayBasicInfo();
    }

    // Runtime Polymorphism
    public static void displayPerson(Person person) {
        person.displayInfo();
    }

    // Abstraction
    public abstract void displayInfo();
}
