package app;

import database.Data;
import entity.Course;
import entity.Student;
import utils.InputValidators;

import java.util.Scanner;

public class MainSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Data.loadInitialData();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = InputValidators.readInt(scanner, "enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent(scanner);
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice, please enter 1, 2 or 3.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== System menu =====");
        System.out.println("1. Add Student and Register Courses");
        System.out.println("2. Display Students");
        System.out.println("3. Exit");
    }

    private static void addStudent(Scanner scanner) {
        String name = InputValidators.readName(scanner, "Enter student name: ");
        int id = InputValidators.getUniqueId(scanner, "Enter unique student id: ");
        Student student = new Student(name, id);

        printAvailableCourses();
        registerCourses(scanner, student);

        Data.addStudent(student);
        System.out.println("student added successfully");
    }

    private static void printAvailableCourses() {
        System.out.println("\n----------- Available Courses -----------");
        int i = 1;
        for (Course course : Data.getCourses()) {
            System.out.println(i + "- Course ID: " + course.getCourseId()
                    + " Course Name: " + course.getCourseName());
            i++;
        }
    }

    private static void registerCourses(Scanner scanner, Student student) {
        while (true) {
            System.out.println("Enter course id and grade separated by comma (or type 'exit' to finish):");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            String[] parts = input.split(",");
            if (parts.length != 2) {
                System.out.println("Invalid input. Please enter course id and grade separated by comma.");
                continue;
            }

            Integer courseId;
            Double grade;
            try {
                courseId = Integer.parseInt(parts[0].trim());
                grade = Double.parseDouble(parts[1].trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Course id and grade must be numbers.");
                continue;
            }

            if (!InputValidators.isValidGrade(grade)) {
                System.out.println("Error: Grade must be between 0 and 100.");
                continue;
            }

            Course course = Data.findCourseById(courseId);
            if (course == null) {
                System.out.println("there is no course matching this course Id");
                continue;
            }

            if (student.isRegistered(courseId)) {
                System.out.println("this course is already registered for this student");
                continue;
            }

            student.registerCourse(course, grade);
            System.out.println("course added successfully: " + course.getCourseName());
        }
    }

    private static void displayStudents() {
        if (Data.getStudents().isEmpty()) {
            System.out.println("\nthere is no students\n");
            return;
        }
        for (Student student : Data.getStudents()) {
            student.printReport();
            System.out.println("----------------------------------------");
        }
    }
}
