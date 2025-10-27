package com.lms.utils;
import java.util.Scanner;

public class ConsoleHelper {
    private static final Scanner scanner = new Scanner(System.in);

    public static String prompt(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    public static void printLine(String message) {
        System.out.println(message);
    }
}
