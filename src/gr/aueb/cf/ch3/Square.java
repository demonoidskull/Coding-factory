package gr.aueb.cf.ch3;

import java.util.Scanner;

public class Square {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("δωσε εναν αριθμο");

        int input = scanner.nextInt();
        int expected = input * input;
        int actual = square(input);

        System.out.println("result:" + actual);
        if (actual == expected) {
            System.out.println("pass");

        } else {
            System.out.println("fail");
        }


    }

    public static int square(int n) {
        int result = n * n;

        return result;
    }
}