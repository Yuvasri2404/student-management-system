
import java.util.ArrayList;

public class StudentService {

    ArrayList<Student> students = new ArrayList<>();

    // Add student
    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully!");
    }

    // View students
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            System.out.println(
                s.id + " " + s.name + " " +
                s.age + " " + s.department + " " + s.email
            );
        }
    }

    // Search student
    public void searchStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                System.out.println("Student found: " + s.name);
                return;
            }
        }
        System.out.println("Student not found.");
    }

    
    public void updateStudent(int id, String newName) {
        for (Student s : students) {
            if (s.id == id) {
                s.name = newName;
                System.out.println("Student updated!");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    
    public void deleteStudent(int id) {
        boolean removed = students.removeIf(s -> s.id == id);

        if (removed) {
            System.out.println("Student deleted!");
        } else {
            System.out.println("Student not found.");
        }
    }
}
