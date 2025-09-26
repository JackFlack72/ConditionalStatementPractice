package com.pluralsight;

import java.util.*;

public class SimpleConditionals {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your age: ");
        int age = scanner.nextInt();

        if (age >= 18){
            System.out.println("You are an adult.");
        }
        else {
            System.out.println("You are not an adult yet.");
        }

        System.out.println("Enter your grade (A-F): ");
        String grade = scanner.next();

        if (grade.equals("A")){
            System.out.println("Excellent!");
        }
        else if (grade.equals("B")){
            System.out.println("Good job!");
        }
        else if (grade.equals("C")){
            System.out.println("You passed.");
        }
        else if (grade.equals("D")){
            System.out.println("Barely passed.");
        }
        else {
            System.out.println("Failed.");
        }

        String word1 = "hello";
        String word2 = new String("hello");

        //System.out.println(word1 == word2);
        System.out.println(word1.equals(word2));

    }
}
