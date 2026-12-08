package gr.aueb.cf.ch3;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    // 1. Οριζόντια αστεράκια
    public static void printHorizontal(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.print("*");
        }
        System.out.println();
    }

    // 2. Κάθετα αστεράκια
    public static void printVertical(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.println("*");
        }
    }

    // 3. Τετράγωνο αστεριών
    public static void printSquare(int n) {
        for (int i = 1; i <= n; i++) {
            printHorizontal(n);
        }
    }

    // 4. Αυξανόμενο τρίγωνο
    public static void printIncreasing(int n) {
        for (int i = 1; i <= n; i++) {
            printHorizontal(i);
        }
    }

    // 5. Μειούμενο τρίγωνο
    public static void printDecreasing(int n) {
        for (int i = n; i >= 1; i--) {
            printHorizontal(i);
        }
    }

    // Έλεγχος εγκυρότητας ακέραιας εισόδου
    public static int readInteger(String message) {

        while (true) {
            System.out.print(message);

            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }

            System.out.println("Λάθος είσοδος! Δώσε ακέραιο αριθμό.");
            scanner.next();
        }
    }

    // Έλεγχος θετικού αριθμού
    public static int readPositiveNumber() {

        int n;

        do {
            n = readInteger("Δώσε αριθμό για αστεράκια: ");

            if (n <= 0) {
                System.out.println("Ο αριθμός πρέπει να είναι θετικός!");
            }

        } while (n <= 0);

        return n;
    }

    // Εμφάνιση μενού
    public static void printMenu() {
        System.out.println("\n===== MENU =====");
        System.out.println("1. Εμφάνισε n αστεράκια οριζόντια");
        System.out.println("2. Εμφάνισε n αστεράκια κάθετα");
        System.out.println("3. Εμφάνισε n γραμμές με n αστεράκια");
        System.out.println("4. Εμφάνισε n γραμμές με αστεράκια 1 έως n");
        System.out.println("5. Εμφάνισε n γραμμές με αστεράκια n έως 1");
        System.out.println("6. Έξοδος");
    }

    // Διαχείριση εφαρμογής
    public static void runMenu() {

        int choice;

        do {
            printMenu();

            choice = readInteger("Δώσε επιλογή: ");

            if (choice >= 1 && choice <= 5) {

                int n = readPositiveNumber();

                switch (choice) {
                    case 1:
                        printHorizontal(n);
                        break;

                    case 2:
                        printVertical(n);
                        break;

                    case 3:
                        printSquare(n);
                        break;

                    case 4:
                        printIncreasing(n);
                        break;

                    case 5:
                        printDecreasing(n);
                        break;

                    default:
                        System.out.println("Μη έγκυρη επιλογή!");
                }

            } else if (choice == 6) {
                System.out.println("Έξοδος από το πρόγραμμα.");

            } else {
                System.out.println("Μη έγκυρη επιλογή! Δώσε αριθμό από 1 έως 6.");
            }

        } while (choice != 6);
    }

    public static void main(String[] args) {

        runMenu();

        scanner.close();
    }
}
