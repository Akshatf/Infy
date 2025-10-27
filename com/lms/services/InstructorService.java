package com.lms.services;
import com.lms.models.*;
import com.lms.data.DataStore;
import com.lms.utils.*;
import java.util.*;

public class InstructorService {

    public void registerInstructor() {
        ConsoleHelper.printLine("=== Instructor Registration ===");
        String name = ConsoleHelper.prompt("Enter name: ");
        String username = ConsoleHelper.prompt("Enter username: ");
        String password = ConsoleHelper.prompt("Enter password: ");

        if (InputValidator.isUsernameTaken(username)) {
            ConsoleHelper.printLine("Username already taken!");
            return;
        }

        Instructor instructor = new Instructor(UUID.randomUUID().toString(), name, username, password);
        DataStore.instructors.put(username, instructor);
        ConsoleHelper.printLine("Instructor registered successfully!");
    }

    public Instructor loginInstructor() {
        String username = ConsoleHelper.prompt("Enter username: ");
        String password = ConsoleHelper.prompt("Enter password: ");

        Instructor instructor = DataStore.instructors.get(username);
        if (instructor != null && instructor.getPassword().equals(password)) {
            ConsoleHelper.printLine("Login successful! Welcome " + instructor.getName());
            return instructor;
        } else {
            ConsoleHelper.printLine("Invalid credentials!");
            return null;
        }
    }

    public void createCourse(Instructor instructor) {
        String title = ConsoleHelper.prompt("Enter course title: ");
        String id = UUID.randomUUID().toString().substring(0, 5);

        Course course = new Course(id, title, instructor);
        DataStore.courses.put(id, course);
        instructor.getCreatedCourses().add(course);
        ConsoleHelper.printLine("Course created with ID: " + id);
    }

    public void addAssignment(Instructor instructor) {
        String courseId = ConsoleHelper.prompt("Enter course ID: ");
        Course course = DataStore.courses.get(courseId);

        if (course == null) {
            ConsoleHelper.printLine("Course not found!");
            return;
        }

        String title = ConsoleHelper.prompt("Enter assignment title: ");
        String desc = ConsoleHelper.prompt("Enter description: ");
        String due = ConsoleHelper.prompt("Enter due date: ");
    }
}
