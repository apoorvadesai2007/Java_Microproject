import java.util.Locale;

/**
 * Represents one student's academic record.
 * Demonstrates constructor overloading, this() constructor chaining,
 * and encapsulation.
 */
public class Student {
    private String usn;
    private String name;
    private int semester;
    private double cgpa;

    // No-argument constructor delegates to the full constructor.
    public Student() {
        this("NOT-SET", "Unknown", 1, 0.0);
    }

    // Two-argument constructor supplies default semester and CGPA.
    public Student(String usn, String name) {
        this(usn, name, 1, 0.0);
    }

    // Full constructor performs initialization through validated setters.
    public Student(String usn, String name, int semester, double cgpa) {
        setUsn(usn);
        setName(name);
        setSemester(semester);
        setCgpa(cgpa);
    }

    public String getUsn() { return usn; }
    public String getName() { return name; }
    public int getSemester() { return semester; }
    public double getCgpa() { return cgpa; }

    public void setUsn(String usn) {
        if (usn == null || usn.trim().isEmpty()) {
            throw new IllegalArgumentException("USN cannot be empty.");
        }
        this.usn = usn.trim().toUpperCase(Locale.ROOT);
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public void setSemester(int semester) {
        if (semester < 1 || semester > 8) {
            throw new IllegalArgumentException("Semester must be between 1 and 8.");
        }
        this.semester = semester;
    }

    public void setCgpa(double cgpa) {
        if (Double.isNaN(cgpa) || Double.isInfinite(cgpa) || cgpa < 0.0 || cgpa > 10.0) {
            throw new IllegalArgumentException("CGPA must be between 0.0 and 10.0.");
        }
        this.cgpa = cgpa;
    }

    public void displayRecord() {
        System.out.printf("%-15s %-25s %-10d %-8.2f%n", usn, name, semester, cgpa);
    }
}
