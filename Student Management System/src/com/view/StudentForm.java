package view;
import model.service.StudentService;
import mvc.model.Student;
import java.util.Scanner;
import java.util.list;


public class StudentView {
    private StudentService studentService;
    private Scanner scanner;

    public StudentView(StudentService studentService) {
        this.studentService = studentService;
        this.scanner = new Scanner(System.in);
    }

    // Display student menu
    public void displayStudentMenu() {
        while (true) {
            System.out.println("\n== STUDENT MANAGEMENT ==");
            System.out.println("1. Register Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. View All Students");
            System.out.println("5. Main Menu");
            System.out.print("Enter Your Choice: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1: registerStudent(); break;
                case 2: updateStudent(); break;
                case 3: deleteStudent(); break;
                case 4: viewAllStudents(); break;
                case 5:
                    System.out.println("Returning to Main Menu...");
                    return; // exit loop
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Register student
    private void registerStudent() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter age: ");
        int age = Integer.parseInt(scanner.nextLine());

        Student student = new Student(name, email, id, age);
        studentService.registerStudent(student);
    }

    // Update student
    private void updateStudent() {
        System.out.print("Enter student ID to update: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter new name: ");
        String newName = scanner.nextLine();
        System.out.print("Enter new email: ");
        String newEmail = scanner.nextLine();
        System.out.print("Enter new age: ");
        int newAge = Integer.parseInt(scanner.nextLine());

        studentService.updateStudent(id, newName, newEmail, newAge);
    }

    // Delete student
    private void deleteStudent() {
        System.out.print("Enter student ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        studentService.deleteStudent(id);
    }

    // View all students
    private void viewAllStudents() {
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students registered.");
        } else {
            System.out.println("Registered Students:");
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }
}
/**- name == null → Checks if the variable name has not been assigned any value (i.e., it’s null).
- name.trim() → Removes leading and trailing spaces from the string. For example, "   Collins   ".trim() becomes "Collins".
- name.trim().isEmpty() → Checks if the trimmed string is empty (""). This catches cases where the user only entered spaces.
- || (logical OR) → Means “either condition is true.” So if name is null or it’s just empty/whitespace, the whole condition is true.
 */
