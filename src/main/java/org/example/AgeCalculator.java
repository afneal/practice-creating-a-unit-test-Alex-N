package org.example;

import java.util.Scanner;

public class AgeCalculator {
    public int calculate(int max, int age) {
        if (age < 0 || max < 0 || age > max) {
            return -1;
        } else {

            Scanner input = new Scanner(System.in);

            System.out.print("Enter your age: ");


            int yearsLeft = max - age;

            System.out.println("You have " + yearsLeft +
                    " years until you are " + max + " years old.");

            input.close();
            return yearsLeft;
        }
    }
}
