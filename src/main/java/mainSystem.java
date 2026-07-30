import MyUtils.InputValidators;
import database.Data;
import entity.Course;
import entity.Student;
import java.util.Scanner;
import java.util.StringTokenizer;
public class mainSystem {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    Data.loadInitialData();
    while (true) {
      System.out.println("=====Systm menu=====");
      System.out.println(
          "1. Add Student and Register Courses \n 2. Display Students \n 3. Exit");
      int choice = InputValidators.readInt(scanner, "enter your choice: ");

      if (choice == 1) {

        String name = InputValidators.readName(scanner, "Enter student name: ");
        int id =InputValidators.getUniqueId(scanner, "Enter unique student id: ");

        Student student = new Student(name, id);
        System.out.println("\n----------- Available Courses -----------");
        int i = 1;
        for (Course course : Data.currentCourses) {
          System.out.println(i + "-"
                             + "Course ID: " + course.getCourseId() + " "
                             + "Course Name: " + course.getCourseName());
          i++;
        }
        while (true) {

          System.out.println(
              "Enter course id and grade separated by comma (or type 'exit' to finish):");
          String input = scanner.nextLine();
          if (input.equals("exit")) {
            break;
          }
          try {

            StringTokenizer tokenizer = new StringTokenizer(input, ",");
            if (tokenizer.countTokens() != 2) {
              System.out.println(
                  "Invalid input. Please enter course id and grade separated by comma.");
              continue;
            }

            Integer courseId = Integer.parseInt(tokenizer.nextToken().trim());
            Double grade = Double.parseDouble(tokenizer.nextToken().trim());

            if (grade < 0 || grade > 100) {
              System.out.println("Error: Grade must be between 0 and 100.");
              continue;
            }
            Course inputCourse = null;
            for (Course course : Data.currentCourses) {
              if (course.getCourseId().equals(courseId)) {
                inputCourse = course;
                break;
              }
            }
            if (inputCourse == null) {
              System.out.print("there is no courses matching this course Id");
              continue;
            }
            if (student.isRegistered(courseId)) {
              System.out.print(
                  "this course is already registerd for this student");
              continue;
            }

            student.registerCourse(inputCourse, grade);
            System.out.println("course added successfully");

          } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
          }
        }
        Data.allStudents.add(student);
        System.out.println("student added successfully");



      } else if (choice == 2) {
        if (Data.allStudents.isEmpty()) {
          System.out.print("\nthere is no students\n");
        } else {
          for (Student student : Data.allStudents) {
            student.printReport();
            System.out.println("----------------------------------------");
          }
        }
      } 
      
      else if (choice == 3) {
        System.out.println("Goodbye!");
        break;
      }
    }
    scanner.close();
  }
}
