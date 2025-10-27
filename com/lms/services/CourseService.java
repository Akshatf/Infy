package com.lms.services;
import com.lms.models.*;
import com.lms.data.DataStore;
import com.lms.utils.*;

public class CourseService {
    public void listCourses() {
        ConsoleHelper.printLine("=== All Courses ===");
        if (DataStore.courses.isEmpty()) {
            ConsoleHelper.printLine("No courses available.");
            return;
        }

        for (Course c : DataStore.courses.values()) {
            ConsoleHelper.printLine(c.getCourseId() + " - " + c.getTitle() + " (Instructor: " + c.getInstructor().getName() + ")");
        }
    }
}
