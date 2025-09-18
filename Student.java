import java.util.ArrayList;
import java.util.List;

public class Student {
    private String name;
    private String grade;
    private List<String> courses;
    public Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
        this.courses = new ArrayList<>();
    }
    
    public void addCourse(String course) {
        if (!courses.contains(course)) {
            courses.add(course);
            System.out.println("Added course: " + course);
        } else {
            System.out.println("Course already exists: " + course);
        }
    }
    
    public void removeCourse(String course) {
        if (courses.remove(course)) {
            System.out.println("Removed course: " + course);
        } else {
            System.out.println("Course not found: " + course);
        }
    }
    
    public void displayStudentInfo() {
        System.out.println("\nStudent: " + name);
        System.out.println("Grade: " + grade);
        System.out.println("Courses: " + courses);
    }
    
    public static void main(String[] args) {
        Student student = new Student("Mike Brown", "A");
        
        student.addCourse("Mathematics");
        student.addCourse("Physics");
        student.addCourse("Computer Science");
        student.displayStudentInfo();
        
        student.removeCourse("Physics");
        student.removeCourse("Biology");
        student.displayStudentInfo();
    }
}
