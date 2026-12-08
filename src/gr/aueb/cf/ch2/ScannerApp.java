package gr.aueb.cf.ch2;

import java.util.Scanner;

// o user eisagi  2 akereous apo to keyboad stdin  kai upologizei to anthrisma kai to kanei print
public class ScannerApp {
    public static void main(String[] args) {
        //dilosi arxikopoish metavlitwn
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int sum = 0;

        // input
        System.out.println("eisage duo akeraious");
        num1= scanner.nextInt();
        num2 = scanner.nextInt();


        // process- epeksergasia dedomenon

        sum = num1 + num2;
        System.out.println(sum);
    }
}
