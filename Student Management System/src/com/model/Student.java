package model.modules;
public class Student implements Person {
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String idNumber;
    private String regNumber;
    private Map<String,string> courseGrades;

    public Student(String firstname,String lastName, String email, String phoneNumber, String idNumber, String regNumber,String course) {
       this.firstName = firstname;
       this.lastName = lastName;
       this.email = email;
       this.phoneNumber = phoneNumber;
       this.idNumber = idNumber;
       this.regNumber = regNumber;
        this.courseGrades = 
    }
    // Getters
    @Override
    public String getFirstName() {
        return firstName;
    }
@Override
    public String getLastName() {
        return lastName;
    }
@Override
    public String getEmail() {
        return email;
    }
@Override
    public String getPhoneNumber() {
        return phoneNumber;
    }
@Override
    public String getIdNumber() {
        return idNumber;
    }

    public String getRegNumber() {
        return regNumber;
    }

    public String getCourse() {
        return course;
    }

    // Setters
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    public void setRegNumber(String regNumber) {
        this.regNumber = regNumber;
    }

    public void setCourse(String course) {
        this.course = course;
    }
@Override
public String toString() {
    return "Student{" +
            "firstName='" + firstName + '\'' +
            ", lastName='" + lastName + '\'' +
            ", email='" + email + '\'' +
            ", phoneNumber='" + phoneNumber + '\'' +
            ", idNumber='" + idNumber + '\'' +
            ", regNumber='" + regNumber + '\'' +
            ", course='" + course + '\'' +
            '}';
}
}/**package model;

import java.util.HashMap;
import java.util.Map;

public class Student implements Person {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String idNumber;
    private Map<String, String> courseGrades; // courseCode → grade

    public Student(int id, String firstName, String lastName, String email, String phoneNumber, String idNumber) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.idNumber = idNumber;
        this.courseGrades = new HashMap<>();
    }

    // Person interface methods
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getIdNumber() { return idNumber; }

    public void recordGrade(String courseCode, String grade) {
        courseGrades.put(courseCode, grade);
    }

    public Map<String, String> getCourseGrades() { return courseGrades; }
}package model;

public class Lecture {
    private int id;
    private String lecturerName;
    private String courseCode;
    private int studentId;
    private double cat1;
    private double cat2;
    private double exam;

    public Lecture(int id, String lecturerName, String courseCode, int studentId) {
        this.id = id;
        this.lecturerName = lecturerName;
        this.courseCode = courseCode;
        this.studentId = studentId;
    }

    public int getId() { return id; }
    public String getLecturerName() { return lecturerName; }
    public String getCourseCode() { return courseCode; }
    public int getStudentId() { return studentId; }
    public double getCat1() { return cat1; }
    public double getCat2() { return cat2; }
    public double getExam() { return exam; }

    public void setCat1(double cat1) { this.cat1 = cat1; }
    public void setCat2(double cat2) { this.cat2 = cat2; }
    public void setExam(double exam) { this.exam = exam; }
}package view;

import java.util.Scanner;
import controller.LecturerController;
import model.Student;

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