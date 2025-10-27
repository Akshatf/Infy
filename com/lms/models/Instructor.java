package com.lms.models;
import java.util.*;

public class Instructor {
    private String id;
    private String name;
    private String username;
    private String password;
    private List<Course> createdCourses = new ArrayList<>();

    public Instructor(String id, String name, String username, String password) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.password = password;
    }

    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }
    public List<Course> getCreatedCourses() {
        return createdCourses;
    }
}
