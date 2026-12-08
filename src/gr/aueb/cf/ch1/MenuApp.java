package gr.aueb.cf.ch1;

import java.util.Scanner;

/**
 * Εμφανίστε επαναληπτικά ένα μενού με τις παρακάτω
 * επιλογές, το οποίο να επαναλαμβάνεται μέχρι ο χρήστης να
 * δώσει τον αριθμό 5. Για κάθε επιλογή από 1 – 4 θα πρέπει
 * να εμφανίζεται feedback, για παράδειγμα αν ο χρήστης
 * δώσει 1, θα εμφανίζεται το μήνυμα “Επιλέξατε Εισαγωγή».
 * Θα πρέπει επίσης να ελέγχετε αν ο χρήστης δώσει αριθμό
 * < 1 ή > 5 και να δίνετε κατάλληλο μήνυμα.
 */
public class MenuApp {
    public static void main(String[] args) {
        //variables
        Scanner sc = new Scanner(System.in);
        int inputNum = 0;

        //data proccess and results
        while (true) {
            System.out.println("1. insert");
            System.out.println("2.delete");
            System.out.println("3. update");
            System.out.println("4 search");
            System.out.println("5.exit");
            System.out.println("choose on of the following\n");
            inputNum = sc.nextInt();
            if ((inputNum > 5) || (inputNum < 1)) {
                System.out.println("please input numbers from 1-5\n");
                continue;
            }
            if (inputNum == 1) {
                System.out.println("you have choose insert");
                continue;
            }
            if (inputNum == 2) {
                System.out.println("you have choose delete");
                continue;
            }
            if (inputNum == 3) {
                System.out.println("you have choose update");
                continue;
            }
            if (inputNum == 4){
                System.out.println("you have choose search");
                continue;
            }
            if (inputNum == 5){
                System.out.println("you have choose to exit have a nice day");
                break;
            }
        }
    }
}