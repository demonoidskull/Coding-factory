package gr.aueb.cf.ch6;

public class ArrCopy {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        int[] arr2 = copyArray(arr);

        arr[0]= 99;
    }

    public static int[] copyArray(int[] arr) {
        return arr;

    }
}
