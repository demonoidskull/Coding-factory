package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * εμφανιζει ενα μενου επιλογων στον χρηστη μεχρι ο χρηστησ να επιλεξει 5 (εξοδος)
 */
public class DoMenu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("choose one of the following choices");
            System.out.println("1. insert produuct");
            System.out.println("2.update product");
            System.out.println("3. delete product");
            System.out.println("4 search product");
            System.out.println("5.exit");
            choice = sc.nextInt();
        } while (choice !=5);

        System.out.println("thank you for choosing");
    }
}
