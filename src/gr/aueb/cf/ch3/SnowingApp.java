package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 *
 *ο χρηστης εισαγει αν βρεχει και τη θερμοκρασια και το προγραμμα αποφασιζει αν χιονιζει.
 * χιονιζει σημαινει οτι η θερμοκρασια ειναι κατω απο 0 και βρεχει.
 *
 */
public class SnowingApp {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        boolean isRaining = false;
        int temperature = 0;
        boolean isSnowing = false;

        System.out.println("εισαγετε αν βρεχει true/false");
        isRaining = in.nextBoolean();

        System.out.println("εισαγετε την θερμοκρασια");
        temperature = in.nextInt();

        isSnowing = isRaining && (temperature < 0 );

        System.out.println("χιονιζει : " + isSnowing);


    }

}
