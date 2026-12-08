package gr.aueb.cf.ch7;

/**
 * EPISTREFEI THN PRWTH THESI EMFANISEIS ENOS XARAKTIRA H ENOS SUB STRING MESA SE ENA ALLO STRIng
 */
public class StrIndexOf {

    public static void main(String[] args) {

        String s1 = "Coding Factory";

        int positionOding = s1.indexOf("y");

        System.out.println(positionOding);

        int posistionOfLasto = s1.lastIndexOf("o");
        System.out.println(posistionOfLasto);

        String fileName = "helllo.txt";
        String extension = fileName.substring(fileName.lastIndexOf(".") );
        System.out.println(extension);
        String filenameWithoutExtension = fileName.substring(0, fileName.lastIndexOf("."));
        System.out.println(filenameWithoutExtension);

        //charAt
        char c =s1.charAt(0);
        System.out.println(c);

    }
}
