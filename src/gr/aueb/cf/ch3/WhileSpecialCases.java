package gr.aueb.cf.ch3;

/**
 * special cases of while
 * 1. zero itneractions
 * 2. one interaction
 * 3. infinite loop
 */

public class WhileSpecialCases {

    public static void main(String[] args) {
        int i = 1;

        while (i <= 0){
            System.out.println("never enters the while loop");
            i++;
        }

        //one iteration

        while (i <= 1){
            System.out.println("only one time");
        }

        //infine loop
        while (true){
            System.out.println("infinite loop");
        }
    }
}
