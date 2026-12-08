package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * pocket calculator + = % / *
 * while loop until exit
 */
public class CalculatorApp {
    public static void main(String[] args) {
        final int EXIT = 6;
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        int result = 0;
        int num1 = 0;
        int num2 = 0;

        while (true) {

            printMenu();
            choice = sc.nextInt();

            if (choice == EXIT) {
                System.out.println("exit");
                break;
            }

            if (!isChoiseValid(choice)) {
                System.out.println("choice must be between 1 -5");
                continue;

            }
            System.out.println("input two integer numbers");
            num1 = sc.nextInt();
            num2 = sc.nextInt();

            result = getResultOnChoice(choice, num1, num2);

            System.out.println("the result is: " + result);


        }


    }

    public static void printMenu() {
        System.out.println("1. προσθεση");
        System.out.println("2. αφαιρεση");
        System.out.println("3. πολλαπλασιασμος");
        System.out.println("4. διαιρεση");
        System.out.println("5. υπολοιπο");
        System.out.println("6. εξοδος");

    }

    public static boolean isChoiseValid(int choice) {
        return choice >= 1 && choice <= 5;
    }

    public static int getResultOnChoice(int choice, int num1, int num2) {
        int result = 0;
        return switch (choice) {
            case 1 -> add(num1, num2);
            case 2 -> subtract(num1, num2);
            case 3 -> multiply(num1, num2);
            case 4 -> divide(num1, num2);
            case 5 -> modulo(num1, num2);
            default -> 0;
        };
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;

    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int divide(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a / b;
    }

    public static int modulo(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a % b;
    }
}