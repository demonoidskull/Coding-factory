package gr.aueb.cf.ch1;

import java.util.Scanner;

/**
 * Μοιράζει ισομερώς τις ώρες ενός project σε μια ομάδα εργαζομένων.
 * Διαβάζει τις συνολικές ώρες εργασίας και τον αριθμό των εργαζομένων,
 * και εκτυπώνει πόσες ώρες αναλογούν σε κάθε εργαζόμενο
 * και πόσες ώρες περισσεύουν.
 *
 * @author Demonoid Skull
 */
public class WorkDistribution {
    public static void main(String[] args) {
        // Δήλωση και αρχικοποίηση μεταβλητών
        Scanner input = new Scanner(System.in);
        int totalHours = 0;
        int workers = 0;
        int hoursPerWorker = 0;
        int remainingHours = 0;

        // Εισαγωγή και επεξεργασία δεδομένων
        System.out.print("Δώσε τις συνολικές ώρες εργασίας: ");
        totalHours = input.nextInt();
        System.out.print("Δώσε τον αριθμό των εργαζομένων: ");
        workers = input.nextInt();
        hoursPerWorker = totalHours / workers;
        remainingHours = totalHours % workers;

        // Εκτύπωση αποτελεσμάτων
        System.out.printf("Κάθε εργαζόμενος: %d ώρες. Ώρες που περισσεύουν: %d.%n", hoursPerWorker, remainingHours);
    }

}