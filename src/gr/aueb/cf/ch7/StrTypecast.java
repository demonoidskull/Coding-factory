package gr.aueb.cf.ch7;

import java.util.Scanner;

public class StrTypecast {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
         String lexeme = "";
         int num = 0;

        System.out.println("give an integer num");
        lexeme = scanner.nextLine();
        num = Integer.parseInt(lexeme);
        System.out.println("the number is: " + num);
    }
}
