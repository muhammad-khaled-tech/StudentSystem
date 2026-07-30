package entity;

import java.util.ArrayList;

import interfaces.StudentAction;

public class Student implements StudentAction {
private String studentName;
private Integer studentId;
private ArrayList<CourseRegistration> registrationList;
public Student(String name , Integer id){
    this.studentId=id;
    this.studentName=name;
this.registrationList = new ArrayList<>();
}
// inner class:
private class CourseRegistration{
    private Course course ;
    private Double grade ;
    public CourseRegistration(Course course , Double grade){
        this.course = course ;
        this.grade= grade ;
    }
    public Course getCourse() { return course; }
     public Double getGrade() { return grade; }

}
//============================================
// student methods
public Integer getStudentId(){
    return this.studentId;
}
public String getStudentName(){
    return this.studentName;
}
public boolean isRegistered(Integer courseId){
for(CourseRegistration studentRegs : registrationList){
if(studentRegs.getCourse().getCourseId().equals(courseId)){return true;}
}
return false ;
}

 @Override
 public void registerCourse(Course course , Double grade){
    CourseRegistration reg = new CourseRegistration(course, grade) ;
    registrationList.add(reg);
    System.out.println("Added one course successfully: " + course.getCourseName());
 }

@Override
public void printReport(){
StringBuilder textContainer =new StringBuilder();
System.out.println("student report");
System.out.println("=======================");
textContainer.append("student name : ").append(this.studentName).append("\n");
textContainer.append("student id : ").append(this.studentId).append("\n");
textContainer.append("------------------------------------\n");
for(int i = 0 ; i < this.registrationList.size() ; i++){
    textContainer.append(i+1).append("-").append(registrationList.get(i).getCourse().getCourseName())
    .append(" | Grade: ").append(registrationList.get(i).getGrade()).append("\n");
}
System.out.println(textContainer.toString());



}

 
}
