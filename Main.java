public class Main {
    public static void main(String[] args) {
        RegistrationSystem system = new RegistrationSystem();

        Student student1 = new Student("Nihal Ali", "1001");
        Student student2 = new Student("Olivia Smith", "1002");

        Course course1 = new Course("CS101", "Intro to Programming");
        Course course2 = new Course("MATH101", "College Algebra");
        Course course3 = new Course("ENG101", "English Composition");

        system.addStudent(student1);
        system.addStudent(student2);

        system.addCourse(course1);
        system.addCourse(course2);
        system.addCourse(course3);

        system.enrollStudentInCourse("1001", "CS101");
        system.enrollStudentInCourse("1001", "MATH101");
        system.enrollStudentInCourse("1001", "CS101");

        system.printStudentSchedule("1001");

        system.dropStudentFromCourse("1001", "MATH101");
        system.printStudentSchedule("1001");
    }
}