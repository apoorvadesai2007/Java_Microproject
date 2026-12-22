
class Student {
    private int id;
    private String name;
    private int age;

    // Default constructor
    Student() {
        this(101, "Unknown");
    }

    // Parameterized constructor 1
    Student(int id, String name) {
        this(id, name, 18);
    }

    // Parameterized constructor 2
    Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Setter methods
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Display student details
    void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
    }
}

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student(102, "Apoorva");
        Student s3 = new Student(103, "Rahul", 20);

        System.out.println("Student 1:");
        s1.display();

        System.out.println("\nStudent 2:");
        s2.display();

        System.out.println("\nStudent 3:");
        s3.display();
    }
}


//output
/*Student 1:
Student ID: 101
Student Name: Unknown
Student Age: 18

Student 2:
Student ID: 102
Student Name: Apoorva
Student Age: 18

Student 3:
Student ID: 103
Student Name: Rahul
Student Age: 20
  */
