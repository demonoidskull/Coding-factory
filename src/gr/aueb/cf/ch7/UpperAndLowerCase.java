package gr.aueb.cf.ch7;

/**
 * Μετατρέπει ένα String σε εναλλάξ κεφαλαία και πεζά.
 * Άρτιο index: Uppercase
 * Περιττό index: Lowercase
 *
 * Παράδειγμα:
 * Coding Factory -> CoDiNg fAcToRy
 */
public class UpperAndLowerCase {

    public static void main(String[] args) {

        String str = "Coding Factory";

        String result = convertString(str);

        System.out.println(result);
    }

    public static String convertString(String str) {

        if (str == null) return null;

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {

            if (i % 2 == 0) {
                sb.append(Character.toUpperCase(str.charAt(i)));
            } else {
                sb.append(Character.toLowerCase(str.charAt(i)));
            }
        }

        return sb.toString();
    }
}