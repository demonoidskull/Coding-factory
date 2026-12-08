package gr.aueb.cf.ch1;
import jdk.swing.interop.SwingInterOpUtils;

import java.util.Scanner;
public class date {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Δώσε 3 ακέραιους αριθμούς" );
        int num1 = input.nextInt();
        int num2= input.nextInt();
        int num3= input.nextInt();
        System.out.printf("Η ημερομινία ειναι %d / %d / %d" ,num1,num2,num3);
    }
}
