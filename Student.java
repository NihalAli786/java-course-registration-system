import java.util.ArrayList;

public class Student {
    private String studentName;
    private String studentId;
    private ArrayList<Course> enrolledCourses;

    public Student(String studentName, String studentId) {
        this.studentName = studentName;
        this.studentId = studentId;
        this.enrolledCourses = new ArrayList<>();
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentId() {
        return studentId;
    }

    public ArrayList<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public boolean enrollCourse(Course course) {
        if (enrolledCourses.contains(course)) {
            return false;
        }
        enrolledCourses.add(course);
        return true;
    }

    public boolean dropCourse(Course course) {
        return enrolledCourses.remove(course);
    }

    public void printSchedule() {
        System.out.println("Schedule for " + studentName + ":");
        if (enrolledCourses.isEmpty()) {
            System.out.println("No courses enrolled.");
            return;
        }

        for (Course course : enrolledCourses) {
            System.out.println(course.getCourseCode() + " - " + course.getCourseName());
        }
    }
}