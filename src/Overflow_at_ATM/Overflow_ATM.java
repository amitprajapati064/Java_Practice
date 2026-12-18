package Overflow_at_ATM;

public class Overflow_ATM {
    public static void main(String[] args) {
        int a = Integer.MAX_VALUE;
        System.out.println("int a = " + a);
        System.out.println("a + 1 = " + (a + 1)); 

        long b = (long) Integer.MAX_VALUE + 1;
        System.out.println("long b = " + b);

        long totalWithdrawn = Integer.MAX_VALUE;
        long withdraw = 5000;
        totalWithdrawn = totalWithdrawn + withdraw;
        System.out.println("Total withdrawn today = " + totalWithdrawn);
    }
}
