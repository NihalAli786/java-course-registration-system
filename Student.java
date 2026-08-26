// Imports ArrayList so each student can store a list of enrolled courses.
import java.util.ArrayList;

// Defines the Student class, which represents one student in the system.
public class Student {

    // Stores the student's name.
    private String studentName;

    // Stores the student's unique ID number.
    private String studentId;

    // Stores all Course objects that the student is currently enrolled in.
    private ArrayList<Course> enrolledCourses;

    // Constructor used to create a new Student object.
    public Student(String studentName, String studentId) {
        // Saves the student's name.
        this.studentName = studentName;

        // Saves the student's ID.
        this.studentId = studentId;

        // Creates an empty list that will hold the student's courses.
        this.enrolledCourses = new ArrayList<>();
    }

    // Getter method that returns the student's name.
    public String getStudentName() {
        // Returns the value stored in studentName.
        return studentName;
    }

    // Getter method that returns the student's ID.
    public String getStudentId() {
        // Returns the value stored in studentId.
        return studentId;
    }

    // Getter method that returns the list of courses the student is enrolled in.
    public ArrayList<Course> getEnrolledCourses() {
        // Returns the ArrayList containing the student's Course objects.
        return enrolledCourses;
    }

    // Tries to enroll the student in a course.
    public boolean enrollCourse(Course course) {
        // Checks whether this exact Course object is already in the student's list.
        if (enrolledCourses.contains(course)) {
            // Returns false so the system knows the student was already enrolled.
            return false;
        }

        // Adds the course to the student's list.
        enrolledCourses.add(course);

        // Returns true to show that enrollment was successful.
        return true;
    }

    // Tries to remove a course from the student's schedule.
    public boolean dropCourse(Course course) {
        // remove() deletes the course if it exists and returns true;
        // otherwise, it returns false.
        return enrolledCourses.remove(course);
    }

    // Prints the student's current class schedule.
    public void printSchedule() {
        // Prints a heading containing the student's name.
        System.out.println("Schedule for " + studentName + ":");

        // Checks whether the student currently has no enrolled courses.
        if (enrolledCourses.isEmpty()) {
            // Tells the user that the student's schedule is empty.
            System.out.println("No courses enrolled.");

            // Ends the method early because there are no courses to print.
            return;
        }

        // Loops through every Course object in the student's enrolled course list.
        for (Course course : enrolledCourses) {
            // Prints the course code and course name for each class.
            System.out.println(course.getCourseCode() + " - " + course.getCourseName());
        }
    }
}
