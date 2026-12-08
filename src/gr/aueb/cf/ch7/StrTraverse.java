package gr.aueb.cf.ch7;

/**
 * diasxisi ena string kai reverse me thn xrisi tis charat()
 */
public class StrTraverse {

    public static void main(String[] args) {
        String s = "coding factory";

        for (int i = 0; i < s.length(); i++) {
            System.out.print((char) s.charAt(i) + "");
        }
        System.out.println();
        for (int i = s.length() - 1; i >= 0; i--) {
            System.out.print((char) s.charAt(i) + "");
        }
        System.out.println();
        //string traverse me subtring
        for (int i = 0; i < s.length(); i++) {
            System.out.print(s.substring(i, i + 1) + "");
        }
    }
}
