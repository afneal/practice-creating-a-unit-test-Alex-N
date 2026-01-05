package org.example;

import java.util.Scanner;

public class AgeCalculator {
    public int calculate(int max, int age) {

        if (age <= max) {
            Scanner input = new Scanner(System.in);

            System.out.print("Enter your age: ");


            int yearsLeft = max - age;

            System.out.println("You have " + yearsLeft +
                    " years until you are " + max + " years old.");

            input.close();
            return yearsLeft;
        } else {
            return -1;
        }
    }
}
