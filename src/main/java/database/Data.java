package database;
import entity.Course;
import entity.Student;
import java.util.ArrayList;
public class Data {
  public static ArrayList<Course> currentCourses = new ArrayList<>();
  public static ArrayList<Student> allStudents = new ArrayList<>();
  public static void loadInitialData() {
    currentCourses.add(new Course(101, "javascript", 3));
    currentCourses.add(new Course(102, "java", 3));
    currentCourses.add(new Course(201, "c++", 4));
    currentCourses.add(new Course(301, "python", 2));
    System.out.println("Database Loaded.");
  }
}
