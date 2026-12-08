
package gr.aueb.cf.ch3;

import java.util.Scanner;

public class elsiusToFahrenheit {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Δώσε βαθμούς Κελσίου:");

        double input = scanner.nextDouble();

        // Κλήση της μεθόδου
        double result = celsiusToFahrenheit(input);

        // Υπολογισμός αναμενόμενου αποτελέσματος
        double expected = input * 9.0 / 5.0 + 32;

        // Επιτρεπόμενη απόκλιση
        double epsilon = 0.000001;

        // Έλεγχος αποτελέσματος
        if (Math.abs(result - expected) < epsilon) {
            System.out.println("Test passed!");
        } else {
            System.out.println("Test failed!");
        }

        // Εμφάνιση αποτελέσματος
        System.out.println("Celsius: " + input);
        System.out.println("Fahrenheit: " + result);

        scanner.close();
    }

    // Μέθοδος μετατροπής Celsius σε Fahrenheit
    public static double celsiusToFahrenheit(double n) {

        double result = n * (9.0 / 5.0) + 32;

        return result;
    }
}
