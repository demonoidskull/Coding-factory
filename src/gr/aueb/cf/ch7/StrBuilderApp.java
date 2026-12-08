package gr.aueb.cf.ch7;

public class StrBuilderApp {

    public static void main(String[] args) {
        StringBuilder builder = new StringBuilder();
        String result = "";
        String reverse = "" ;
        builder.append("hello");
        builder.append("");
        builder.append("wolrd");

        result = builder.toString();
        reverse = builder.reverse().toString();
    }
}
