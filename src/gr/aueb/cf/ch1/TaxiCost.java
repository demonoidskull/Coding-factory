package gr.aueb.cf.ch1;

import java.util.Scanner;

/**
 * Υπολογίζει το κόστος μιας διαδρομής με ταξί.
 * Διαβάζει την απόσταση σε ακέραια χιλιόμετρα και εκτυπώνει
 * το συνολικό κόστος σε ευρώ και λεπτά. Όλοι οι υπολογισμοί
 * γίνονται σε λεπτά (int).
 *
 * @author Το όνομά σου
 */
public class TaxiCost {
    public static void main(String[] args) {
        // Δήλωση και αρχικοποίηση μεταβλητών
        Scanner input = new Scanner(System.in);
        final int START_COST = 300;
        final int COST_PER_KM = 74;
        int km = 0;
        int totalCost = 0;
        int euros = 0;
        int cents = 0;

        // Εισαγωγή και επεξεργασία δεδομένων
        System.out.print("Δώσε τα χιλιόμετρα: ");
        km = input.nextInt();
        totalCost = START_COST + COST_PER_KM * km;
        euros = totalCost / 100;
        cents = totalCost % 100;

        // Εκτύπωση αποτελεσμάτων
        System.out.printf("Το συνολικό κόστος είναι %d ευρώ και %d λεπτά%n", euros, cents);
    }
}