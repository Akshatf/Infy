package com.lms.models;
import java.util.*;

public class Course {
    private String courseId;
    private String title;
    private Instructor instructor;
    private List<Student> enrolledStudents = new ArrayList<>();

    public Course(String courseId, String title, Instructor instructor) {
        this.courseId = courseId;
        this.title = title;
        this.instructor = instructor;
    }

    public String getCourseId() {
        return courseId;
    }
    public String getTitle() {
        return title;
    }
    public Instructor getInstructor() {
        return instructor;
    }
    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }
}
