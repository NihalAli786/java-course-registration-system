// Defines the Main class where the program starts running.
public class Main {

    // Java begins execution inside the main method.
    public static void main(String[] args) {

        // Creates the RegistrationSystem object that will manage students and courses.
        RegistrationSystem system = new RegistrationSystem();

        // Creates the first Student object with a name and student ID.
        Student student1 = new Student("Nihal Ali", "1001");

        // Creates a second Student object.
        Student student2 = new Student("Olivia Smith", "1002");

        // Creates a Course object for Intro to Programming.
        Course course1 = new Course("CS101", "Intro to Programming");

        // Creates a Course object for College Algebra.
        Course course2 = new Course("MATH101", "College Algebra");

        // Creates a Course object for English Composition.
        Course course3 = new Course("ENG101", "English Composition");

        // Adds the first student to the registration system.
        system.addStudent(student1);

        // Adds the second student to the registration system.
        system.addStudent(student2);

        // Adds the programming course to the system.
        system.addCourse(course1);

        // Adds the math course to the system.
        system.addCourse(course2);

        // Adds the English course to the system.
        system.addCourse(course3);

        // Enrolls student 1001 in CS101.
        system.enrollStudentInCourse("1001", "CS101");

        // Enrolls student 1001 in MATH101.
        system.enrollStudentInCourse("1001", "MATH101");

        // Tries to enroll the same student in CS101 again.
        // This tests the duplicate-enrollment protection.
        system.enrollStudentInCourse("1001", "CS101");

        // Prints student 1001's schedule before dropping a course.
        system.printStudentSchedule("1001");

        // Removes MATH101 from student 1001's schedule.
        system.dropStudentFromCourse("1001", "MATH101");

        // Prints the student's schedule again to show that MATH101 was removed.
        system.printStudentSchedule("1001");
    }
}
