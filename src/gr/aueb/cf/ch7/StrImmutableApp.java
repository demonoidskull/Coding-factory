package gr.aueb.cf.ch7;

/**
 * str tha deiksei se nea thesh sto heap enw to palio
 * string menei xwris anafora kai tha diagrafei apo ton garbage collector
 * epomenos ta strings einai immutable (ametavlita)
 */
public class StrImmutableApp {

    public static void main(String[] args) {
        String str = "Hello World";
        str = "goodbye world";

    }
}
