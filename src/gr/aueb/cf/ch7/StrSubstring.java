package gr.aueb.cf.ch7;

import java.util.Scanner;

public class StrSubstring {

    public static void main(String[] args) {
        String str = "skeleton";

         // starindex  endindex - 1
        String str1 = str.substring(0,3);
        String str2 = str.substring(4); // ta pairnei apo to telos

        System.out.println(str1);
        System.out.println(str2);
    }
}
