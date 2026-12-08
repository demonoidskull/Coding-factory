package gr.aueb.cf.ch1;
import java.util.Scanner;

public class MetatropiThermokrasias {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Δώσε θερμοκρασία σε Fahrenheit (ακέραιος): ");
        int fahrenheit = input.nextInt();

        int celsius = 5 * (fahrenheit - 32) / 9;

        System.out.println(fahrenheit + " °F = " + celsius + " °C");

        input.close();
    }

}
