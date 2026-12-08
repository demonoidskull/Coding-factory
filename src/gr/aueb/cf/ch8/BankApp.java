package gr.aueb.cf.ch8;

import java.util.Scanner;

public class BankApp {
    static double balance = 0.0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double amount = 0.0;

        try {
            System.out.println("eisagete to poso katathesis");
            amount = scanner.nextDouble();
            deposit(amount);
            System.out.println("the deposit amount is " + amount);

        } catch (Exception e) {
            System.out.println("invalid input");

        }


    }

    public static void deposit(double amount) throws Exception {
        try {
            if (amount < 0) throw new Exception("the amount cant be negative");
            balance += amount;
        } catch (Exception e) {
            System.err.println("error" + e.getMessage());
            throw e;
        }
    }
}
