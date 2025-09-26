package com.pluralsight;
import java.util.*;

public class ComplexConditionals {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter username: ");
        String username = scanner.next();

        System.out.println("Enter password: ");
        String password = scanner.next();

        if (username.equals("admin") && password.equals("1234")){
            System.out.println("Access granted.");
        }
        else if (username.equals("guest") || password.equals("letmein")){
            System.out.println("Access granted.");
        }
        else {
            System.out.println("Access denied.");
        }
    }
}
