package gr.aueb.cf.ch6;

/**
 * traverse an array visit every clue in it
 */
public class ArrayTraverse {

    public static void main(String[] args) {
        int[] scores = { 10, 20, 30, 40, 50};

//        for (int i = 0; i < scores.length; i++){
//            System.out.print(scores[i] + " ");
//        }

        // enhacced for
        for (int element : scores){
            System.out.print(element + " ");
        }
    }
}
