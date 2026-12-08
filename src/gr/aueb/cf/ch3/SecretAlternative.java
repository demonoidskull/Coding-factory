package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * looping try guess game
 */

public class SecretAlternative {
    public static void main(String[] args) {
        final int SECRET = 12;

        Scanner sc = new Scanner(System.in);
        int guess = 0;

        while (true) {
            System.out.println("guess the number or press 1 to exit");
            guess = sc.nextInt();

            if (guess != SECRET) {

                System.out.println("wrong choice try again");
                continue;
            }
            System.out.println("Congratz you have found our little secret number");
            break;
//            if (guess == SECRET){
//                System.out.println("you have found the secret number");
//
//            } else if (guess == 1) {
//                System.out.println("thanks for playing");
//                break;
//
//            }else {
//                System.out.println("try again");
//            }
        }
    }
}
