package gr.aueb.cf.ch7;

public class Candles {

    public static void main(String[] args) {

        int[] candles = {4, 4, 1, 4};

        int result = countCandles(candles);

        System.out.println("Max candles: " + result);
    }

    public static int countCandles(int[] candles) {

        if (candles == null) return -1;

        int max = candles[0];

        // Βρίσκουμε το μέγιστο ύψος
        for (int i = 1; i < candles.length; i++) {
            if (candles[i] > max) {
                max = candles[i];
            }
        }

        int count = 0;

        // Μετράμε πόσες φορές εμφανίζεται το μέγιστο
        for (int i = 0; i < candles.length; i++) {
            if (candles[i] == max) {
                count++;
            }
        }

        return count;
    }
}