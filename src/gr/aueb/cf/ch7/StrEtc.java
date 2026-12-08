package gr.aueb.cf.ch7;

import javax.print.DocFlavor;

public class StrEtc {

    public static void main(String[] args) {
        String str = "Athens uni of Eco and Business";
        String[] tokens;
        tokens = str.split(" "); // ston delimiter mporoume na valoume otidepote px " +" auto einai ena h persotero keno

        for (String token : tokens) {
            System.out.println(token);
        }


        //Concatenate strings
        String str2 = "coding";
        String str3 = "coding";
        String str4 = str2 + " " + str3;
        String str5 = str2.concat("").concat(str3); // Chaining

        //replace
        String str6 =str.replace("", "_");
        String str7 = str.replaceAll(" + ", "_");

        //format

        char row ='A';
        int col = 12;
        String seat = String.format("%c%d",row, col);

        //trim
        String str8 = "   Demonoid     ";
        String str9 = str7.trim();


        //TO upper/Lower case
        String str10 = "Codding Factory";
        String str11 = "coding factory";

        //normalize
        boolean  areEqualIgnoringCase = str10.toUpperCase().equals(str11.toUpperCase()); //equalsignorecase
    }
}
