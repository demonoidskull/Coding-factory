package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * the user inserts 2 numbers to execute a diversion
 * if  bystander = 0 then the diversion cannot execute
 * and he has to try again also if the numerator is 0 then this means exit
 */
public class DivistionApp {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        int numerator = 0;
        int denumerator = 0;
        int result = 0;

        while (true) {
            // data validation
            System.out.println("give the numerator");
            numerator = sc.nextInt();

            if (numerator == 0) {
                System.out.println("exit of programm");
                break;
            }
            System.out.println("give the bystander");
            denumerator = sc.nextInt();

            if (denumerator == 0) {
                System.out.println("give another mumber that is not 0");
                continue;
            }
            //process
            result = numerator / denumerator;

            //print
            System.out.println("the result is \n" + result);
        }
    }
}
