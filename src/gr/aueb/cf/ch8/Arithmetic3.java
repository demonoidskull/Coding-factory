package gr.aueb.cf.ch8;

/**
 * kanoume state checking
 */
import java.util.Scanner;

public class Arithmetic3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        int num1 = 0;
        int result = 0;

        if (num == num1) {
            System.out.println("den mporei na ginei dierisi me to 0");
        } else {
            result = num / num1;
            System.out.println("the result is: " + result);
        }
    }
}
