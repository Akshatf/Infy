import com.lms.models.*;
import com.lms.services.*;
import com.lms.utils.*;

public class Main {
    public static void main(String[] args) {
        StudentService studentService = new StudentService();
        InstructorService instructorService = new InstructorService();
        CourseService courseService = new CourseService();

        while (true) {
            ConsoleHelper.printLine("\n=== Welcome to LMS CLI ===");
            ConsoleHelper.printLine("1. Register Student");
            ConsoleHelper.printLine("2. Login Student");
            ConsoleHelper.printLine("3. Register Instructor");
            ConsoleHelper.printLine("4. Login Instructor");
            ConsoleHelper.printLine("5. View All Courses");
            ConsoleHelper.printLine("6. Exit");

            String choice = ConsoleHelper.prompt("Enter choice: ");
            switch (choice) {
                case "1" -> studentService.registerStudent();
                case "2" -> {
                    Student s = studentService.loginStudent();
                    if (s != null) {
                        studentMenu(studentService, s);
                    }
                }
                case "3" -> instructorService.registerInstructor();
                case "4" -> {
                    Instructor i = instructorService.loginInstructor();
                    if (i != null) {
                        instructorMenu(instructorService, i);
                    }
                }
                case "5" -> courseService.listCourses();
                case "6" -> {
                    ConsoleHelper.printLine("Exiting... Bye!");
                    System.exit(0);
                }
                default -> ConsoleHelper.printLine("Invalid choice!");
            }
        }
    }

    private static void studentMenu(StudentService ss, Student student) {
        while (true) {
            ConsoleHelper.printLine("\n=== Student Menu ===");
            ConsoleHelper.printLine("1. Enroll in Course");
            ConsoleHelper.printLine("2. View Enrolled Courses");
            ConsoleHelper.printLine("3. Logout");

            String choice = ConsoleHelper.prompt("Enter choice: ");
            switch (choice) {
                case "1" -> ss.enrollInCourse(student);
                case "2" -> {
                    for (Course c : student.getEnrolledCourses()) {
                        ConsoleHelper.printLine(c.getCourseId() + " - " + c.getTitle());
                    }
                }
                case "3" -> { return; }
                default -> ConsoleHelper.printLine("Invalid choice!");
            }
        }
    }

    private static void instructorMenu(InstructorService is, Instructor instructor) {
        while (true) {
            ConsoleHelper.printLine("\n=== Instructor Menu ===");
            ConsoleHelper.printLine("1. Create Course");
            ConsoleHelper.printLine("2. Add Assignment");
            ConsoleHelper.printLine("3. View My Courses");
            ConsoleHelper.printLine("4. Logout");

            String choice = ConsoleHelper.prompt("Enter choice: ");
            switch (choice) {
                case "1" -> is.createCourse(instructor);
                case "2" -> is.addAssignment(instructor);
                case "3" -> {
                    for (Course c : instructor.getCreatedCourses()) {
                        ConsoleHelper.printLine(c.getCourseId() + " - " + c.getTitle());
                    }
                }
                case "4" -> { return; }
                default -> ConsoleHelper.printLine("Invalid choice!");
            }
        }
    }
}
