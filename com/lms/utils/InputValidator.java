package com.lms.utils;
import com.lms.data.DataStore;

public class InputValidator {

    public static boolean isUsernameTaken(String username) {
        return DataStore.students.containsKey(username) || DataStore.instructors.containsKey(username);
    }

    public static boolean isEmpty(String input) {
        return input == null || input.trim().isEmpty();
    }
}
