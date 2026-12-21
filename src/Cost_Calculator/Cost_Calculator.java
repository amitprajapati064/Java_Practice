package Cost_Calculator;

import java.util.Scanner;

public class Cost_Calculator {
        static final double GST = 0.18;
        static final double DRATE = 0.10;
        static final double FREE_DELIVERY_LIMIT = 500;
//        static final double DELIVERY_CHARGE = 50;

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter price: ");
            double price = sc.nextDouble();

            double discount = price * DRATE ;
            double dPrice = price - discount;
            double gst = dPrice * GST;
            double delivery;

            if (dPrice < FREE_DELIVERY_LIMIT) {
                delivery = 50;
            } else {
                delivery = 0;
            }

            double Amount = dPrice + gst + delivery;

            System.out.println("Discount: " + discount);
            System.out.println("Price after discount: " + dPrice);
            System.out.println("GST: " + gst);
            System.out.println("Delivery: " + delivery);
            System.out.println("Final Amount: " + Amount);
            sc.close();
        }
}
