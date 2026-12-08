package gr.aueb.cf.ch6;

import java.util.Scanner;

/**
 * anazitsi enos stoixeiou se enan pinaka
 */
public class ArraySearch {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int value = 0;
        int position = 0;

        System.out.println("insert a search value");
        value = in.nextInt();

        position = getPosistion(arr, value);

        if (position == -1 ){
            System.out.println("doent exist");
        } else {
            System.out.println("value : " + arr[position] + "found in position " + (position + 1)); // auto einai gia na einai pio filiko pros ton user na px an einai stin thesh 0 na emfanisti stin thesi 1
        }

    }

    public static int getPosistion(int[] arr, int value) {
        if (arr == null) return -1;
        int positionToReturn = -1;

        for (int i = 0; i<arr.length; i++){
            if (arr[i] == value){
                positionToReturn = i ;
                break;
            }
        }
            return positionToReturn;
    }

    public static int getPosistionV2(int[] arr, int value) {
        for (int i = 0; i<arr.length; i++) {
            if (arr[i] == value) {
                return i;
            }
        }
        return -1;
    }
}
