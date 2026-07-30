package interfaces;
import entity.Course;

public interface StudentAction {
    void registerCourse (Course course , Double grade);
    void printReport();
} 
