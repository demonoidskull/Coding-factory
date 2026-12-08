package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Ο χρήστης δινει ενα ακέραιο ποσό σε ευρώ και
 * το πρόγραμμα το μετατρέπει σε δολάρια ΗΠΑ
 * με βάσει μια ισοτιμία. Έστω 1 ευρώ = 99 USA cents.
 *
 * Για παράδειφμα, ο χρήστης δ;vσει 100 ευρώ, τότε
 * τα συνολικά USA cents είναι 9900 και αυτόι αντιστοιχεί σε
 * 99 USA dollars και 0 USA cents
 */
public class EuroToUsdConverter {

    public static void main(String[] args) {

        // Variable declaration and initialization
        final int USD_CENTS_PER_EURO = 99;
        final int CENTS_PER_DOLLAR = 100;

        Scanner in = new Scanner(System.in);
        int totalUsaCents = 0;
        int inputEuros = 0;
        int usaDollars = 0;
        int usaCents = 0;

        // Data input
        System.out.print("Εισάγετε ευρώ: ");
        inputEuros = in.nextInt();

        // DataProcessing
        totalUsaCents =  inputEuros * USD_CENTS_PER_EURO;

        usaDollars = totalUsaCents / CENTS_PER_DOLLAR;
        usaCents = totalUsaCents % CENTS_PER_DOLLAR;

        // Print results
        System.out.printf("Tα %d ευρώ αντιστοιχούν σε %d USΑ δολάρια και %d USA cents", inputEuros, usaDollars, usaCents);

    }
}