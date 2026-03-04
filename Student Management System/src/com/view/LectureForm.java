package view;
import java.util.Scanner;
import service.CourseService;
import model.Course;


public class LectureForm {
    private CourseService courseService;
    private Scanner scanner;

    public LectureForm(CourseService courseService) {
        this.courseService = courseService;
        this.scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        while (true) {
            System.out.println("\n== LECTURE MANAGEMENT ==");
            System.out.println("1. Assign Lecture to Course");
            System.out.println("2. View Lectures by Course");
            System.out.println("3. Update Lecture");
            System.out.println("4. Delete Lecture");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    assignLecture();
                    break;
                case 2:
                    viewLectures();
                    break;
                case 3:
                    updateLecture();
                    break;
                case 4:
                    deleteLecture();
                    break;
                case 5:
                    System.out.println("Exiting Lecture Management...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void assignLecture() {
        System.out.print("Enter course code: ");
        String code = scanner.nextLine();
        System.out.print("Enter lecture title: ");
        String title = scanner.nextLine();

        // Example: courseService.assignLecture(code, title);
        System.out.println("Lecture assigned successfully!");
    }

    private void viewLectures() {
        System.out.print("Enter course code: ");
        String code = scanner.nextLine();

        // Example: courseService.getLecturesByCourse(code);
        System.out.println("Displaying lectures for course " + code);
    }

    private void updateLecture() {
        System.out.print("Enter lecture ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter new lecture title: ");
        String title = scanner.nextLine();

        // Example: courseService.updateLecture(id, title);
        System.out.println("Lecture updated successfully!");
    }

    private void deleteLecture() {
        System.out.print("Enter lecture ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        // Example: courseService.deleteLecture(id);
        System.out.println("Lecture deleted successfully!");
    }
}
    }
}
}
/**
 * 
import java.util.Scanner;
import controller.LecturerController;
import model.Student;
import model.lecture;

public class LecturerView {
    private LecturerController lecturerController;
    private Scanner scanner;

    public LecturerView(LecturerController lecturerController) {
        this.lecturerController = lecturerController;
        this.scanner = new Scanner(System.in);
    }

    public void displayMenu(Student student) {
        while (true) {
            System.out.println("\n== LECTURER MENU ==");
            System.out.println("1. Assign Course");
            System.out.println("2. Record Grades");
            System.out.println("3. Delete Course");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter lecture ID: ");
                    int id = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Enter lecturer name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter course code: ");
                    String code = scanner.nextLine();
                    System.out.print("Enter student ID: ");
                    int studentId = scanner.nextInt(); scanner.nextLine();
                    lecturerController.assignCourse(id, name, code, studentId);
                    break;
                case 2:
                    System.out.print("Enter lecture ID: ");
                    int lid = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Enter CAT1: ");
                    double cat1 = scanner.nextDouble();
                    System.out.print("Enter CAT2: ");
                    double cat2 = scanner.nextDouble();
                    System.out.print("Enter Exam: ");
                    double exam = scanner.nextDouble(); scanner.nextLine();
                    lecturerController.recordGrades(lid, cat1, cat2, exam, student);
                    break;
                case 3:
                    System.out.print("Enter lecture ID to delete: ");
                    int delId = scanner.nextInt(); scanner.nextLine
 */
 */