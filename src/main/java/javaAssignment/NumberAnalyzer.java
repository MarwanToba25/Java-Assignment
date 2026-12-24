
package javaAssignment;

import java.util.Scanner;

public class NumberAnalyzer {

    public static void printNumbersDescending() {
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
    }

    public static void printEvenOrOdd() {
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0)
                System.out.println(i + " -> Even");
            else
                System.out.println(i + " -> Odd");
        }
    }

    /**
     * Checks if a number is positive, negative, or zero.
     * @param number the number to check
     * @return the number type
     */
    public static String checkNumberType(int number) {
        if (number > 0)
            return "Positive";
        else if (number < 0)
            return "Negative";
        else
            return "Zero";
    }

    /**
     * Calculates the sum of two numbers.
     * @param number1 first number
     * @param number2 second number
     * @return the sum
     */
    public static int calculateSum(int number1, int number2) {
        return number1 + number2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=========================");
            System.out.println("Number Analyzer Menu");
            System.out.println("=========================");
            System.out.println("1 - Print Numbers 10 to 1");
            System.out.println("2 - Print Even/Odd Report");
            System.out.println("3 - Check Number Type");
            System.out.println("4 - Calculate Sum Between Two Numbers");
            System.out.println("5 - Exit");
            System.out.println("=========================");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            switch (choice) {
                case 1:
                    printNumbersDescending();
                    break;

                case 2:
                    printEvenOrOdd();
                    break;

                case 3:
                    System.out.print("Enter a number: ");
                    System.out.println(checkNumberType(input.nextInt()));
                    break;

                case 4:
                    System.out.print("Enter first number: ");
                    int num1 = input.nextInt();

                    System.out.print("Enter second number: ");
                    int num2 = input.nextInt();

                    System.out.println("Sum = " + calculateSum(num1, num2));
                    break;

                case 5:
                    System.out.println("Thank you for using Number Analyzer.");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);

        input.close();
    }
}
