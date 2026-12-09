import java.util.ArrayList;

public class StudentManagement {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(101, "John"));
        students.add(new Student(102, "David"));
        students.add(new Student(103, "Alice"));

        System.out.println("Student Records:");
        for(Student s : students) {
            System.out.println(s);
        }
    }
}
