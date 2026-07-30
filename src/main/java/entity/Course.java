package entity;

import java.util.Objects;

public class Course {

    private Integer courseId;
    private String courseName;
    private Integer creditHours;

    public Course(Integer courseId, String courseName, Integer creditHours) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.creditHours = creditHours;
    }

    public Integer getCourseId() { return this.courseId; }

    public String getCourseName() { return this.courseName; }

    public Integer getCreditHours() { return this.creditHours; }

    // two courses are the same course when they have the same id
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Course other = (Course) obj;
        return Objects.equals(this.courseId, other.courseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }

    @Override
    public String toString() {
        return courseId + " - " + courseName + " (" + creditHours + " hours)";
    }
}
