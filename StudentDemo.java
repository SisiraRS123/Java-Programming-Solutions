class Student {
    String name;
    int mark;

    Student(String name, int mark) {
        this.name = name;
        this.mark = mark;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Mark: " + mark);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student student = new Student("Arun", 85);
        student.display();
    }
}
