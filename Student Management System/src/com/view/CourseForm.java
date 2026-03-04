package view;

import java.util.Scanner;
import service.courseService;
import model.Course;

public class CourseForm {
    private CourseService courseService;
    private Scanner scanner;

    public CourseView(CourseService courseService){
        this.courseService = courseService;
        this.scanner = new scanner(System.in);

    }

    public void displayMenu() {
        while (true) {
            System.out.println("\n== COURSE MANAGEMENT ==");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Update Course");
            System.out.println("4. Delete Course");
            System.out.println("5. Select course");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    viewCourses();
                    break;
                case 3:
                    updateCourse();
                    break;
                case 4:
                    deleteCourse();
                    break;
                case 5:
                   selectCourse();
                    return;
                case 6:
                     System.out.println("Exiting");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
@Override
    private void addCourse() {
        System.out.print("Enter course name: ");
        String name = scanner.nextLine();
        System.out.print("Enter course code: ");
        String code = scanner.nextLine();
        System.out.print("Enter credits: ");
        int credits = scanner.nextInt();
        scanner.nextLine();

        Course course = new Course(name, code, credits);
        courseService.addCourse(course);
        System.out.println("Course added successfully!");
    }
@Override
    private void viewCourses() {
        for (Course c : courseService.getAllCourses()) {
            System.out.println(c.getCourseName() + " (" + c.getCourseCode() + ") - " + c.getCredits() + " credits");
        }
    }

    private void updateCourse() {
        System.out.print("Enter course code to update: ");
        String code = scanner.nextLine();
        Course course = courseService.findCourseByCode(code);

        if (course != null) {
            System.out.print("Enter new name: ");
            String name = scanner.nextLine();
            System.out.print("Enter new credits: ");
            int credits = scanner.nextInt();
            scanner.nextLine();

            course.setCourseName(name);
            course.setCredits(credits);
            courseService.updateCourse(course);
            System.out.println("Course updated successfully!");
        } else {
            System.out.println("Course not found.");
        }
    }
@Override
    private void deleteCourse() {
        System.out.print("Enter course code to delete: ");
        String code = scanner.nextLine();
        courseService.deleteCourse(code);
        System.out.println("Course deleted successfully!");
    }
@Override
    private void selectCourse() {
        System.out.print("Enter course code to select: ");
        String code = scanner.nextLine();
        Course course = courseService.findCourseByCode(code);

        if (course != null) {
            System.out.println("Selected course: " + course.getCourseName() + " (" + course.getCourseCode() + ")");
        } else {
            System.out.println("Course not found.");
        }
    }
}
