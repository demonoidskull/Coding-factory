package gr.aueb.cf.ch2;

import java.util.Scanner;
/**
 *
 *  user input his  age in years and the programm returns his age in days
 *  we suppose that 1 year = 365
 */
public class YearsToDays {

    public static void main(String[] args) {

        // Variable declaration and initialization
        Scanner in = new Scanner(System.in);
        int inputAgeInYears = 0;
        int ageInDays = 0;
        final int DAYS_IN_YEARS = 365;

        // input
        System.out.println("give your age in years");
        inputAgeInYears = in.nextInt();

        //process
        ageInDays = inputAgeInYears * DAYS_IN_YEARS;

        //Print
        System.out.printf("your age in years is: %d, age in days: %d\n",inputAgeInYears, ageInDays);

    }
}
