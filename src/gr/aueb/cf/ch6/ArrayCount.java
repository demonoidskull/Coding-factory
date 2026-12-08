package gr.aueb.cf.ch6;

import java.util.Scanner;

/**
 * metraei to plithos ton emfaniseon enos int number se ena array
 */
public class ArrayCount {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] arr = {1, 1, 1, 1, 4, 4, 4, 4, 4, 5, 5, 6, 7, 8, 8, 8, 9, 0, 7, 7, 7, 7, 12, 12, 3};
        int value = 0;

        System.out.println("give a number");
        value = in.nextInt();
    int  counter= getCount(arr, value);
        System.out.println(counter);

    }

    /**
     * upologizei to plithos ton emfaniseon enos stoixiou
     * se enan dosmeno pinaka
     *
     * @param arr   input array
     * @param value the value to count
     * @return the count of occurences of the value in the array of -1 if the array is null
     */
    public static int getCount(int[] arr, int value) {
        if (arr == null) return -1;
        int count = 0;
        for (int num : arr) {
            if (num == value) {
                count++;
            }
        }
        return count;
    }

}


