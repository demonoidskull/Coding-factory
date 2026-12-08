package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * ο χρηστης εισαγει ακεραιο και το προγραμμα υπολογιζει τον πολλαπλασιασμο
 */

public class Mulapp {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int num = 0;
        int mul = 1;
        int i = 1;

        System.out.println("δωσε εναν αριθμο");
        num = in.nextInt();

        while (i <= num) {
            mul *= i;
            i++;
        }
        //print

        System.out.println("Το απολεσμα ειναι: " + mul);

    }
}
