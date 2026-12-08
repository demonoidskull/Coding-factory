package gr.aueb.cf.ch2;

import jdk.swing.interop.SwingInterOpUtils;

import java.util.Scanner;

/**
 * Σε ενα χωρο σταθμεθσης η 1η ωρα κοστιζει 2 ευρω (200 λεπτα)
 * και καθε επιπλεον ωρα κοστιζει 1.5 ευρω (150 λεπτα)
 * ο χρηστης εισαγει τον αριθμο ωρων ποθ σταθμευσε και το
 * προγραμμα επιστρεφει το συνολικο κοστος
 * <p>
 * αν για παραδειγμα ο user εισαγει 6 ωρες  τοτε το κοστος
 * ειναι 9 ευρω και 50 λεπτα
 */
public class ParkingApp {
    public static void main(String[] args) {

        // Variable declaration and initialization
        Scanner in = new Scanner(System.in);
        int inputHours = 0;
        int euros = 0;
        int cents = 0;
        int totalCostInCents = 0;
        final int FIRST_HOUR_PRICE = 200;
        final int EACH_ADDITIONAL_HOUR_COST = 150;
        final int CENTS_PER_EURO = 100;

        //Data input
        System.out.println("εισαγετε ωρες σταθμευσης");
        inputHours = in.nextInt();

        //process
        totalCostInCents = FIRST_HOUR_PRICE + (inputHours - 1) * EACH_ADDITIONAL_HOUR_COST;
        euros = totalCostInCents / CENTS_PER_EURO;
        cents = totalCostInCents % CENTS_PER_EURO;

        //Print
        System.out.printf("Συνολικο κοστος σταθμευσης ειναι: %d ευρω και %d λεπτα\n", euros, cents);


    }
}

