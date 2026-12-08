package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * the user inputs an int number for the hours and the programm
 * converts it to minutes and seconds and prints them
 */
public class HoursToMinSec {

    public static void main(String[] args) {

        // var
        Scanner scanner = new Scanner(System.in);
        int hours = 0;
        int minutes = 0;
        int seconds = 0;
        final int MINUTES_PER_HOUR = 60;
        final int SECOND_PER_HOUR = 3600;

        //Data input
        System.out.println("give the hours");
         hours = scanner.nextInt();

        //process
        minutes = hours * MINUTES_PER_HOUR;
        seconds = hours * SECOND_PER_HOUR;

        //print
        System.out.printf("the hours is %d , the min is %d , the seconds is %d\n",hours ,minutes ,seconds);


    }

}
