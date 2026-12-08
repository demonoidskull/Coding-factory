package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * we handle arithmetic exception me try- catch
 */
public class Arithmetic2App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int result = 0;

        try {
            num1 = scanner.nextInt();
            num2 = scanner.nextInt();
            result = num1 / num2;
            System.out.println("the result is: " + result);
        } catch (Exception e) {
            System.out.println("error: no division with 0");
        }
    }
}
