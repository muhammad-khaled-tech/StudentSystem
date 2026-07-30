package database;

import entity.Course;
import entity.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// in memory storage for now, later it can be replaced by a real database
public class Data {

    private static final List<Course> currentCourses = new ArrayList<>();
    private static final List<Student> allStudents = new ArrayList<>();

    public static void loadInitialData() {
        currentCourses.add(new Course(101, "javascript", 3));
        currentCourses.add(new Course(102, "java", 3));
        currentCourses.add(new Course(201, "c++", 4));
        currentCourses.add(new Course(301, "python", 2));
        System.out.println("Database Loaded.");
    }

    // returned read only so no one outside can modify the lists directly
    public static List<Course> getCourses() {
        return Collections.unmodifiableList(currentCourses);
    }

    public static List<Student> getStudents() {
        return Collections.unmodifiableList(allStudents);
    }

    public static void addStudent(Student student) {
        allStudents.add(student);
    }

    public static Course findCourseById(Integer courseId) {
        for (Course course : currentCourses) {
            if (course.getCourseId().equals(courseId)) {
                return course;
            }
        }
        return null;
    }

    public static boolean isStudentIdTaken(Integer studentId) {
        for (Student student : allStudents) {
            if (student.getStudentId().equals(studentId)) {
                return true;
            }
        }
        return false;
    }
}
