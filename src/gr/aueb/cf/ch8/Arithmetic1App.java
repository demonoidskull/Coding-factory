package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * to programma zitaei apo ton user duo int numbers
 * ektelenite h
 * creates a {@link ArithmeticException}
 * xwris na to xeiristoume
 *
 */
public class Arithmetic1App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        int num1 = 0;
        int result = 0;
        System.out.println("enter twi=ow number");
        num = scanner.nextInt();
        num1 = scanner.nextInt();

        result = num / num1; // an o num 2 einai 0 pairnoume sfalma
        System.out.println("the result is: " + result);
    }
}
