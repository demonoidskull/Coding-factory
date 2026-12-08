package gr.aueb.cf.ch3;

/**
 * εμφανιζει 10 οριζοντια αστερακια 10
 * δηλαδη 1 αστερακι 10 φορες
 */
public class Stars10 {

    public static void main(String[] args) {

        int i = 1;
        int k = 1;

        while (i <= 6) {
            System.out.print("*");
            i++;

        }

        while (k <= 5) {
            System.out.println("   *");
            k++;
        }
    }
}
