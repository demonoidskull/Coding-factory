
package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Υπολογίζει τη δύναμη ενός αριθμού.
 * Ο χρήστης εισάγει τη βάση (base) και τον εκθέτη (power)
 * και το πρόγραμμα υπολογίζει το base^power.
 */
public class PowerApp {

    public static void main(String[] args) {

        //Scanner        
        Scanner scanner = new Scanner(System.in);

        // Δήλωση μεταβλητών
        int base;
        int power;
        int result = 1;
        int i =1;

        // Εισαγωγή Base
        System.out.println("Please insert base: and power");
        base = scanner.nextInt();
        power = scanner.nextInt();


        // Υπολογισμός της δύναμης με επαναληπτική διαδικασία
       while (i <= power){
           result *= base;
           i++;
        }

        // Εκτύπωση αποτελέσματος
        System.out.println("Το αποτέλεσμα είναι: " + result);


    }
}