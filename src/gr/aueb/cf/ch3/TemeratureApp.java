package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρηστης εισαγει ενα ακαιρο που
 * αναπαριστα θερμοκρασια το προγραμμα
 * αποφασιζει αν η θερμοκρασια ειναι < 0 η οχι
 * και αποθηκευει το απολλεμσα σε μια μεταβλητη
 * boolean εστω isTempBelowZero
 */

public class TemeratureApp {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int temperature = 0;
        boolean isTempBelowZero = false;

        System.out.printf("insert temperature (integer)");
        temperature = in.nextInt();

        isTempBelowZero = temperature < 0 ;

        System.out.println("το απολεσμα ειναι κατω απο το μηδεν " + isTempBelowZero);
    }
}