package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * alternative of do while
 * me while (true)
 */
public class DoMenu2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        while (true) {
            System.out.println("choose one of the following choices");
            System.out.println("1. insert produuct");
            System.out.println("2.update product");
            System.out.println("3. delete product");
            System.out.println("4 search product");
            System.out.println("5.exit");
            choice = sc.nextInt();

            if (choice == 5) {
                break;
            }
        }
    }
}
