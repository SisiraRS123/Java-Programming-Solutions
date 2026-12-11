import java.util.ArrayList;

public class StudentManager {
    private final ArrayList<Student> students = new ArrayList<>();

    public boolean addStudent(Student s) {
        if (findStudent(s.getId()) != null) return false;
        students.add(s);
        return true;
    }
    public Student findStudent(int id) {
        for (Student s : students) if (s.getId() == id) return s;
        return null;
    }
    public boolean updateStudent(int id, String name, String dept, double mark) {
        Student s = findStudent(id);
        if (s == null) return false;
        s.setName(name); s.setDepartment(dept); s.setMark(mark);
        return true;
    }
    public boolean deleteStudent(int id) {
        Student s = findStudent(id);
        if (s == null) return false;
        students.remove(s);
        return true;
    }
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.printf("%-8s %-20s %-18s %s%n", "ID", "Name", "Department", "Mark");
        for (Student s : students) s.display();
    }
}