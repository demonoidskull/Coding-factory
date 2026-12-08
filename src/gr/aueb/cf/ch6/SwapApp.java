package gr.aueb.cf.ch6;

/**
 * swaps two ints with arrays
 */
public class SwapApp {

    public static void main(String[] args) {

    }

    /**
     * pinaka duo stoixeion kai ta kanei swap
     * @param arr the input array
     */
    public static void swap(int[] arr){
        if (arr == null || arr.length != 2) return;

        int tmp = arr[0];
        arr [0] = arr [1];
        arr[1] = tmp;
    }
}

