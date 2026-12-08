package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * user inserts one number and the programm calculate the abs of the integer
 * the abs of the integer is always possitive number
 * for example the ultimate of  -5 is 5
 */
public class AbsApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 0;
        int abs = 0;

        System.out.println("give a number");
         num = sc.nextInt();

         abs = (num >=0) ? num : -num;

        System.out.println("the ultimate is " +abs);
    }
}
