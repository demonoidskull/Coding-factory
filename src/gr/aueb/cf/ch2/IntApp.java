package gr.aueb.cf.ch2;

import jdk.swing.interop.SwingInterOpUtils;

// demoo int wrapper classes
public class IntApp {
    public static void main(String[] args) {
        System.out.printf("Type:int,  , Size: %d min: %,d max: %,d\n", Integer.BYTES, Integer.MAX_VALUE,Integer.MAX_VALUE);
        System.out.printf("TYPE:short , size: %d ,min %,d , max %,d\n",Short.BYTES,Short.MAX_VALUE,Short.MAX_VALUE);
        System.out.printf("TYPE:Byte , size: %d ,min %,d , max %,d\n",Byte.BYTES,Byte.MAX_VALUE,Byte.MAX_VALUE);
        System.out.printf("TYPE:long , size: %d ,min %,d , max %,d\n",Long.BYTES,Long.MAX_VALUE,Long.MAX_VALUE);

    }
}
