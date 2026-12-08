package gr.aueb.cf.ch7;

/**
 * string equals and compare operations
 * in java we use .equals() για ισότητα.
 */
public class StrEqualsAndCompare {
    public static void main(String[] args) {


        String str = "Coding";
        String str2 = "Coding";

        System.out.println(str == str2);
        System.out.println(str.equals(str2)); // isotita perioxomenou

        String str3 = new String("Coding");
        System.out.println(str == str3); //false
        System.out.println(str3.equals(str3)); // true

        System.out.println(str3.equalsIgnoreCase(str)); // auth sou deixnei oti einai isa akoma kai an einai mikra- kefalea kai epistrefh true

        // compareTo()

         if (str.compareTo(str2) > 0) {
             System.out.println(str + " is greater than " + str2);

         }else if (str.compareTo(str2) < 0) {
             System.out.println(str + " is less than " + str2);

         }else  { //if(str.compareTo(str2 == 0))
             System.out.println(str + " is equal than " + str2);
         }

    }

}
