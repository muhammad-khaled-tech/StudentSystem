package entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import interfaces.StudentAction;

public class Student implements StudentAction {

    private String studentName;
    private Integer studentId;
    private List<CourseRegistration> registrationList;

    public Student(String name, Integer id) {
        this.studentId = id;
        this.studentName = name;
        this.registrationList = new ArrayList<>();
    }

    // holds a course together with the grade the student got in it.
    // static because it does not need anything from the Student instance
    private static class CourseRegistration {

        private Course course;
        private Double grade;

        public CourseRegistration(Course course, Double grade) {
            this.course = course;
            this.grade = grade;
        }

        public Course getCourse() { return course; }

        public Double getGrade() { return grade; }
    }

    // ============================================
    // student methods

    public Integer getStudentId() { return this.studentId; }

    public String getStudentName() { return this.studentName; }

    public boolean isRegistered(Integer courseId) {
        return registrationList.stream()
                .anyMatch(reg -> reg.getCourse().getCourseId().equals(courseId));
    }

    @Override
    public void registerCourse(Course course, Double grade) {
        registrationList.add(new CourseRegistration(course, grade));
    }

    @Override
    public void printReport() {
        System.out.println(buildReport());
    }

    // building is separated from printing so the same report can be
    // reused later (write it to a file, show it in a ui, ...)
    public String buildReport() {
        StringBuilder textContainer = new StringBuilder();
        textContainer.append("student report\n");
        textContainer.append("=======================\n");
        textContainer.append("student name : ").append(this.studentName).append("\n");
        textContainer.append("student id : ").append(this.studentId).append("\n");
        textContainer.append("------------------------------------\n");

        for (int i = 0; i < registrationList.size(); i++) {
            CourseRegistration reg = registrationList.get(i);
            textContainer.append(i + 1).append("-").append(reg.getCourse().getCourseName())
                    .append(" | Grade: ").append(reg.getGrade()).append("\n");
        }
        return textContainer.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student other = (Student) obj;
        return Objects.equals(this.studentId, other.studentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }
}
