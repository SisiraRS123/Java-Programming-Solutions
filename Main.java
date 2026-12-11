import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final StudentManager manager = new StudentManager();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student\n2. Display All Students\n3. Search Student");
            System.out.println("4. Update Student\n5. Delete Student\n6. Exit");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: addStudent(); break;
                case 2: manager.displayAllStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateStudent(); break;
                case 5: deleteStudent(); break;
                case 6: System.out.println("Exiting Student Management System."); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 6);
        sc.close();
    }

    private static void addStudent() {
        int id = readInt("Enter student ID: ");
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter department: ");
        String dept = sc.nextLine().trim();
        double mark = readDouble("Enter mark (0-100): ");
        if (name.isEmpty() || dept.isEmpty() || mark < 0 || mark > 100) {
            System.out.println("Invalid details."); return;
        }
        System.out.println(manager.addStudent(new Student(id, name, dept, mark))
                ? "Student added successfully." : "That student ID already exists.");
    }

    private static void searchStudent() {
        Student s = manager.findStudent(readInt("Enter student ID: "));
        if (s == null) System.out.println("Student not found.");
        else { System.out.printf("%-8s %-20s %-18s %s%n", "ID", "Name", "Department", "Mark"); s.display(); }
    }

    private static void updateStudent() {
        int id = readInt("Enter student ID to update: ");
        System.out.print("Enter new name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter new department: ");
        String dept = sc.nextLine().trim();
        double mark = readDouble("Enter new mark (0-100): ");
        if (name.isEmpty() || dept.isEmpty() || mark < 0 || mark > 100) {
            System.out.println("Invalid details."); return;
        }
        System.out.println(manager.updateStudent(id, name, dept, mark)
                ? "Student updated successfully." : "Student not found.");
    }

    private static void deleteStudent() {
        System.out.println(manager.deleteStudent(readInt("Enter student ID to delete: "))
                ? "Student deleted successfully." : "Student not found.");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid whole number."); }
        }
    }
    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Double.parseDouble(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid number."); }
        }
    }
}