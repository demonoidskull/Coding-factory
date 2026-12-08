
package gr.aueb.cf.ch7;

public class LetterCount {

    public static void main(String[] args) {

        String s = "coding";

        System.out.println(countLetters(s, 'o'));

    }

    public static int countLetters(String s, char letter) {

        int count = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == letter) {
                count++;
            }

        }

        return count;
    }
}
