package gr.aueb.cf.ch6;

/**
 * finds the min of the array
 */
public class ArrayMin {

    public static void main(String[] args) {
        int[] arr ={1,2,3,4,5,6,7,8,9};

    }

    public static int getMinPosition(int[] arr) {
        int minPosition = 0;
        int minValue = arr[minPosition];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < minValue) {
                minPosition = i;
                minValue = arr[i];
            }
        }
        return minPosition;
    }

    public static int getMinPositionV2(int[] arr) {
        int minPosition = 0;
        int minValue = Integer.MAX_VALUE;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < minValue) {
                minPosition = i;
                minValue = arr[i];
            }
        }
        return minPosition;
    }

    public static int getMaxPosition(int[] arr){

        int maxPosition = 0;
        int maxValue = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length ; i++){
            if (arr[i] > maxValue) {
                maxPosition = i;
                maxValue = arr[i];
            }

        }
        return maxPosition;
    }
}
