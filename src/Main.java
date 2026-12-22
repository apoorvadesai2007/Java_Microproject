import java.util.ArrayList;
import java.util.Scanner;

/** Console-based Student Record Management System. */
public class Main {
    private static final ArrayList<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("====================================");
        System.out.println("     STUDENT RECORD MANAGEMENT");
        System.out.println("====================================");

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewAllStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateCgpa(); break;
                case 5:
                    running = false;
                    System.out.println("Thank you for using the system.");
                    break;
                default: System.out.println("Invalid choice. Please select 1 to 5.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n1. Add student");
        System.out.println("2. View all student records");
        System.out.println("3. Search student by USN");
        System.out.println("4. Update student CGPA");
        System.out.println("5. Exit");
    }

    private static void addStudent() {
        System.out.println("\n--- Add Student ---");
        System.out.print("Enter USN: ");
        String usn = scanner.nextLine().trim();
        if (findStudent(usn) != null) {
            System.out.println("A record with this USN already exists.");
            return;
        }
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        int semester = readInt("Enter semester (1-8): ");
        double cgpa = readDouble("Enter CGPA (0.0-10.0): ");
        try {
            students.add(new Student(usn, name, semester, cgpa));
            System.out.println("Student record added successfully.");
        } catch (IllegalArgumentException exception) {
            System.out.println("Could not add record: " + exception.getMessage());
        }
    }

    private static void viewAllStudents() {
        System.out.println("\n--- Student Records ---");
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }
        printTableHeader();
        for (Student student : students) student.displayRecord();
    }

    private static void searchStudent() {
        System.out.print("\nEnter USN to search: ");
        String usn = scanner.nextLine().trim();
        Student student = findStudent(usn);
        if (student == null) {
            System.out.println("No student found with USN: " + usn);
        } else {
            printTableHeader();
            student.displayRecord();
        }
    }

    private static void updateCgpa() {
        System.out.print("\nEnter USN whose CGPA should be updated: ");
        String usn = scanner.nextLine().trim();
        Student student = findStudent(usn);
        if (student == null) {
            System.out.println("No student found with USN: " + usn);
            return;
        }
        double newCgpa = readDouble("Enter new CGPA (0.0-10.0): ");
        try {
            student.setCgpa(newCgpa);
            System.out.println("CGPA updated successfully.");
        } catch (IllegalArgumentException exception) {
            System.out.println("Update failed: " + exception.getMessage());
        }
    }

    private static Student findStudent(String usn) {
        for (Student student : students) {
            if (student.getUsn().equalsIgnoreCase(usn.trim())) return student;
        }
        return null;
    }

    private static void printTableHeader() {
        System.out.printf("%-15s %-25s %-10s %-8s%n", "USN", "NAME", "SEMESTER", "CGPA");
        System.out.println("--------------------------------------------------------------");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
