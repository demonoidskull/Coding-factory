package gr.aueb.cf.ch7;

import java.util.Scanner;

/**
 * string input/output
 */
public class StrIo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String str = "";
        String str2 = "";
        str = scanner.nextLine();
        str2 = scanner.next();

        System.out.println(str + "" + "" +str2);
    }
}
