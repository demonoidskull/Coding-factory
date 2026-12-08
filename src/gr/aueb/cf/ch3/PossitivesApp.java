package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * μετραει το πληθος των θετικων ακεραιων ποθ δινει ο χρηστης
 * σταματαει οταν ο χρηστης δωσει αρνητικο ακεραιο(sentinel)
 */

public class PossitivesApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = 0;
        int positivesCount = 0;

//        System.out.println("εισαγετε εναν ακεραιο (αρνητικο για εξοδο)");
//        num = sc.nextInt();

       /* while (num >= 0){

            positivesCount++;
            System.out.println("εισαγετε εναν ακεραιο (αρνητικο για εξοδο)");
            num = sc.nextInt();

        }*/

       while (true) {
           System.out.println("εισαγετε εναν ακεραιο");
           num = sc.nextInt();
           if (num < 0) {
               break;
           }
           positivesCount++;

       }

        System.out.println("το πληθος των θετικων ειναι: " + positivesCount);
    }
}
