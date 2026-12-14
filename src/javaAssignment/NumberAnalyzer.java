package javaAssignment;

import java.util.Scanner;

/**
 * A menu-driven application that performs basic
 * number analysis and arithmetic operations.
 */
public class NumberAnalyzer {

    /**
     * Displays integers from ten down to one,
     * with each number on a separate line.
     */
    public static void printNumbersDescending() {
        for (int number = 10; number >= 1; number--) {
            System.out.println(number);
        }
    }

    /**
     * Prints numbers from 1 to 10 and identifies
     * whether each number is even or odd.
     */
    public static void printEvenOrOdd() {
        for (int number = 1; number <= 10; number++) {
            if (number % 2 == 0) {
                System.out.println(number + " -> Even");
            } else {
                System.out.println(number + " -> Odd");
            }
        }
    }

    /**
     * Determines whether an integer is positive,
     * negative, or zero.
     *
     * @param number the integer to be checked
     * @return the type of the entered number
     */
    public static String checkNumberType(int number) {
        if (number > 0) {
            return "Positive";
        } else if (number < 0) {
            return "Negative";
        } else {
            return "Zero";
        }
    }

    /**
     * Calculates the total of two integer values.
     *
     * @param number1 the first integer
     * @param number2 the second integer
     * @return the sum of both numbers
     */
    public static int calculateSum(int number1, int number2) {
        int sum = number1 + number2;
        return sum;
    }

    /**
     * Displays the menu and executes the selected
     * operation until the user chooses to exit.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("=========================");
            System.out.println("Number Analyzer Menu");
            System.out.println("=========================");
            System.out.println("1 - Print Numbers 10 to 1");
            System.out.println("2 - Print Even/Odd Report");
            System.out.println("3 - Check Number Type");
            System.out.println("4 - Calculate Sum Between Two Numbers");
            System.out.println("5 - Exit");
            System.out.println("=========================");

            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid Choice");
                scanner.next();
                choice = 0;
                continue;
            }

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    printNumbersDescending();
                    break;

                case 2:
                    printEvenOrOdd();
                    break;

                case 3:
                    System.out.print("Enter a number: ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid Number");
                        scanner.next();
                        break;
                    }

                    int number = scanner.nextInt();
                    System.out.println(checkNumberType(number));
                    break;

                case 4:
                    System.out.print("Enter first number: ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid Number");
                        scanner.next();
                        break;
                    }

                    int number1 = scanner.nextInt();

                    System.out.print("Enter second number: ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid Number");
                        scanner.next();
                        break;
                    }

                    int number2 = scanner.nextInt();

                    System.out.println("Sum = " +
                            calculateSum(number1, number2));
                    break;

                case 5:
                    System.out.println("Thank you for using Number Analyzer.");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);

        scanner.close();
    }
}
