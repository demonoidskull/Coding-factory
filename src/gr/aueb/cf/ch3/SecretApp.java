package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * user inserts integer numbers and tries to guess a secret int
 */
public class SecretApp {

    public static void main(String[] args) {
        final int SECRET = 12;

        Scanner sc = new Scanner(System.in);
        int guess = 0;

        System.out.println("try and guess the secret integer");
        guess = sc.nextInt();

        if (guess == SECRET) {
            System.out.println("gratz you have guest the our secret int");
        } else {

            System.out.println("try again");
        }
    }
}
