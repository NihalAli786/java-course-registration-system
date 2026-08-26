// Defines the Course class, which represents one course in the registration system.
public class Course {

    // Stores the course code, such as "CS101".
    private String courseCode;

    // Stores the full course name, such as "Intro to Programming".
    private String courseName;

    // Constructor used to create a new Course object.
    public Course(String courseCode, String courseName) {
        // Saves the course code passed into the constructor.
        this.courseCode = courseCode;

        // Saves the course name passed into the constructor.
        this.courseName = courseName;
    }

    // Getter method that returns the course code.
    public String getCourseCode() {
        // Sends the stored course code back to whoever called this method.
        return courseCode;
    }

    // Getter method that returns the course name.
    public String getCourseName() {
        // Sends the stored course name back to whoever called this method.
        return courseName;
    }
}
