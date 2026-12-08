package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * o χρηστης εισαγει εναν ακεραιο αριθμο
 * υπολογιζει το αθροισμα των ακεραιων απο το 1 εως το 10.
 */

public class SumApp {

    public static void main(String[] args) {

        int i = 1;
        int sum = 0;
        int num = 0;
        Scanner in = new Scanner(System.in);

    //data input

        System.out.println("εισαγετε εναν ακεραιο");
        num = in.nextInt();

        //process

        while (i <= num){
            sum += i;
            i++;
        }

        System.out.println("τι αθροισμα ειναι:" + sum);


        // print
        System.out.println("το αθροισμα ειναι: " + sum);
    }
}
