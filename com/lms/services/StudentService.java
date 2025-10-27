package com.lms.services;
import com.lms.models.*;
import com.lms.data.DataStore;
import com.lms.utils.*;

import java.util.*;

public class StudentService {

    public void registerStudent() {
        ConsoleHelper.printLine("=== Student Registration ===");
        String name = ConsoleHelper.prompt("Enter name: ");
        String username = ConsoleHelper.prompt("Enter username: ");
        String password = ConsoleHelper.prompt("Enter password: ");

        if (InputValidator.isEmpty(name) || InputValidator.isEmpty(username) || InputValidator.isEmpty(password)) {
            ConsoleHelper.printLine("Fields cannot be empty!");
            return;
        }

        if (InputValidator.isUsernameTaken(username)) {
            ConsoleHelper.printLine("Username already taken!");
            return;
        }

        Student student = new Student(UUID.randomUUID().toString(), name, username, password);
        DataStore.students.put(username, student);
        ConsoleHelper.printLine("Student registered successfully!");
    }

    public Student loginStudent() {
        String username = ConsoleHelper.prompt("Enter username: ");
        String password = ConsoleHelper.prompt("Enter password: ");

        Student student = DataStore.students.get(username);
        if (student != null && student.getPassword().equals(password)) {
            ConsoleHelper.printLine("Login successful! Welcome " + student.getName());
            return student;
        } else {
            ConsoleHelper.printLine(" Invalid credentials!");
            return null;
        }
    }

    public void enrollInCourse(Student student) {
        ConsoleHelper.printLine("=== Available Courses ===");
        for (Course c : DataStore.courses.values()) {
            ConsoleHelper.printLine(c.getCourseId() + " - " + c.getTitle());
        }

        String id = ConsoleHelper.prompt("Enter course ID to enroll: ");
        Course course = DataStore.courses.get(id);

        if (course == null) {
            ConsoleHelper.printLine(" Invalid Course ID!");
            return;
        }

        if (student.getEnrolledCourses().contains(course)) {
            ConsoleHelper.printLine(" Already enrolled!");
            return;
        }

        student.getEnrolledCourses().add(course);
        course.getEnrolledStudents().add(student);
        ConsoleHelper.printLine("Enrolled in course successfully!");
    }
}
