package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * υπολογιζει το παραγοντικο του n! = 1 *2*3*n
 * to n το εισαγει ο χρηστης και ειναι ακεραιο
 * παραδειγμα  3!= 1*2*3=6
 */
public class FactorialApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int factorial = 0;
        int i = 1;
        int result = 1;

        System.out.println("give a factorial number");
        factorial = sc.nextInt();

        while (i <= factorial) {
            result *= i;
            i++;
        }
        System.out.println("the result is : " + result);
    }
}
