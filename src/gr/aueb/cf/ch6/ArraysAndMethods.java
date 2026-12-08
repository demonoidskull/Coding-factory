package gr.aueb.cf.ch6;

/**
 * πως περνάμε εναν πίνακα ως παράμετρο σε μια μέθοδο
 * και πώς καλούμε μια μέθοδο περνώντας πίνακα ως πραγματική παράμετρο
 */
public class ArraysAndMethods {

    public static void main(String[] args) {
        int[] arr = {1, 2, 7, 14, 71, 5, 100};


        printArray(arr);
        printArray(arr, 0, arr.length);
        printArray(arr, 1 , 5);

    }

    /**
     * prints the elements of an array
     * @param arr the unput array to print.
     */
    public static void printArray(int[] arr){
        for (int num : arr){
            System.out.print(num + " ");
        }
        System.out.println();
    }

    /**
     * prints a slice of array from low to high -1
     * to high is exclusive
     * @param arr
     * @param low
     * @param high
     */
    public static void  printArray(int[] arr, int low, int high){
        if (arr ==  null) return;;
        if (low < 0 || high > arr.length) return;
        if (low > high) return;

        for ( int i = low; i < high; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();


    }
}
