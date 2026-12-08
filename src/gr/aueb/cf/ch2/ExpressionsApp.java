package gr.aueb.cf.ch2;

/**
 *
 * expressions demo
 */

public class ExpressionsApp {
    public static void main(String[] args) {
        int  wallet = 50;
        int productCost = 10;
        int productCount = 5;
        int totalCost = 0;
        totalCost = productCost * productCount;
        wallet -= totalCost; // anti na poume duo fores wallet to kanoume etsi me telesti suntmisis
        productCount++;
        productCost--;
        wallet += 100;

        System.out.printf("product count = %d , product cost = %d\n " , productCount , productCost);
        System.out.printf("wallet: %d",wallet);
    }
}
