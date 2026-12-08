
package gr.aueb.cf.ch3;

import java.util.Scanner;

public class InPrime {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Give a number:");
        int input = scanner.nextInt();

        boolean actual = inPrime(input);

        // Συγκεκριμένο test case για τον αριθμό 7
        boolean expected = true;

        if (actual) {
            System.out.println("Prime number");
        } else {
            System.out.println("Not prime");
        }

        if (verify(actual, expected)) {
            System.out.println("Pass");
        } else {
            System.out.println("Not pass");
        }

        scanner.close();
    }

    public static boolean inPrime(int n) {

        if (n <= 1) return false;

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static boolean verify(boolean actual, boolean expected) {
        return actual == expected;
    }
}
