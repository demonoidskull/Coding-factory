package gr.aueb.cf.ch1;

import java.util.Scanner;

/**
 * here the user will give a year and the programm will deside if its leap or no
 */
public class LeapYear {

    public static void main(String[] args) {
        //variable
        final int MODULE1 = 4;
        final int MODULE2 = 100;
        final int MODULE3 = 400;

        Scanner sc = new Scanner(System.in);

        //data process and print results
        System.out.println("please give a year");
        int inputNum = sc.nextInt();

        if ((inputNum % MODULE1 == 0) && (inputNum % MODULE2 != 0) || (inputNum % MODULE3 == 0)) {

            System.out.printf("the year %d is leap year\n", inputNum);

        } else {
            System.out.printf("the year %d is not leap year", inputNum);
        }

    }

}
