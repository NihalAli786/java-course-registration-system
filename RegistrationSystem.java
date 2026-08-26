// Imports ArrayList so the system can store multiple students and courses.
import java.util.ArrayList;

// Defines the main registration system that manages students and courses.
public class RegistrationSystem {

    // Stores every Student object that has been added to the system.
    private ArrayList<Student> students;

    // Stores every Course object that has been added to the system.
    private ArrayList<Course> courses;

    // Constructor used to create a new RegistrationSystem object.
    public RegistrationSystem() {
        // Creates an empty ArrayList for students.
        students = new ArrayList<>();

        // Creates an empty ArrayList for courses.
        courses = new ArrayList<>();
    }

    // Adds a Student object to the system.
    public void addStudent(Student student) {
        // Places the student into the students ArrayList.
        students.add(student);
    }

    // Adds a Course object to the system.
    public void addCourse(Course course) {
        // Places the course into the courses ArrayList.
        courses.add(course);
    }

    // Searches for a student using their student ID.
    public Student findStudentById(String studentId) {
        // Loops through every Student object stored in the system.
        for (Student student : students) {
            // Compares the current student's ID with the ID being searched for.
            if (student.getStudentId().equals(studentId)) {
                // Returns the matching Student object immediately.
                return student;
            }
        }

        // Returns null if no student with that ID was found.
        return null;
    }

    // Searches for a course using its course code.
    public Course findCourseByCode(String courseCode) {
        // Loops through every Course object stored in the system.
        for (Course course : courses) {
            // Compares course codes while ignoring uppercase/lowercase differences.
            if (course.getCourseCode().equalsIgnoreCase(courseCode)) {
                // Returns the matching Course object immediately.
                return course;
            }
        }

        // Returns null if no matching course was found.
        return null;
    }

    // Enrolls a student in a course using the student's ID and course code.
    public void enrollStudentInCourse(String studentId, String courseCode) {
        // Searches for the Student object with the requested ID.
        Student student = findStudentById(studentId);

        // Searches for the Course object with the requested course code.
        Course course = findCourseByCode(courseCode);

        // Checks whether the student search failed.
        if (student == null) {
            // Displays an error message if the student does not exist.
            System.out.println("Student not found.");

            // Stops the method so no enrollment attempt is made.
            return;
        }

        // Checks whether the course search failed.
        if (course == null) {
            // Displays an error message if the course does not exist.
            System.out.println("Course not found.");

            // Stops the method so no enrollment attempt is made.
            return;
        }

        // Calls the Student object's enrollCourse method.
        // It returns true if the course was added successfully.
        if (student.enrollCourse(course)) {
            // Tells the user that the student was enrolled.
            System.out.println("Student enrolled successfully.");
        } else {
            // Runs when enrollCourse returns false because the course is already enrolled.
            System.out.println("Student is already enrolled in this course.");
        }
    }

    // Drops a student from a course using the student's ID and course code.
    public void dropStudentFromCourse(String studentId, String courseCode) {
        // Searches for the student using the supplied ID.
        Student student = findStudentById(studentId);

        // Searches for the course using the supplied course code.
        Course course = findCourseByCode(courseCode);

        // Checks whether the requested student exists.
        if (student == null) {
            // Displays an error if the student could not be found.
            System.out.println("Student not found.");

            // Stops the method.
            return;
        }

        // Checks whether the requested course exists.
        if (course == null) {
            // Displays an error if the course could not be found.
            System.out.println("Course not found.");

            // Stops the method.
            return;
        }

        // Calls the student's dropCourse method.
        // dropCourse returns true if the course was removed.
        if (student.dropCourse(course)) {
            // Tells the user that the course was successfully removed.
            System.out.println("Course dropped successfully.");
        } else {
            // Runs when the course was not in the student's schedule.
            System.out.println("Student is not enrolled in this course.");
        }
    }

    // Finds a student and prints their current class schedule.
    public void printStudentSchedule(String studentId) {
        // Searches for the Student object with the requested ID.
        Student student = findStudentById(studentId);

        // Checks whether the student could not be found.
        if (student == null) {
            // Displays an error message when there is no matching student.
            System.out.println("Student not found.");

            // Stops the method.
            return;
        }

        // Calls the Student object's printSchedule method.
        student.printSchedule();
    }
}
