package gr.aueb.cf.ch2;

// demo on expressions syntax

public class expressions2 {

    public static void main(String[] args) {


        //Δήλωση και αρχικοποίηση μεταβλητών
        int num1 = 20;
        int num2 = 60;
        int num3 = 25;
        int result = 0;
        int times = 10;
        int counter = 0;
        int rightDigit = 0;
        int leftDigit = 0;

        // Επεξεργασία με expressions
        result = (num1 + 20) * (num2 - 30);
        counter = times++;
        counter = ++times;

        leftDigit = num3 / 10;
        rightDigit = num3 % 10;

        // Εκτύπωση αποτελεσμάτων
        System.out.println("result " + result);
        System.out.println("counter " + counter);
        System.out.println("left " + leftDigit);
        System.out.println("right " + rightDigit);

    }

}

