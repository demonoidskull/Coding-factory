package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 *τριαδικος τελεστης για τον υπολογισμο του μικροτερου μεταξυ ακεραιων
 */
public class TernaryApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int min = 0;

        //data input
        System.out.println("Insert 2 numbers");
        num1 = sc.nextInt();
        num2 = sc.nextInt();

        //process data

        min = (num1 < num2) ? num1 : num2;

        //print
        System.out.println("the minimum number is :" +min);

    }
}
