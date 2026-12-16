package UPI_Split_Bill;

import java.util.Scanner;

public class UPI_Split_Bill {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Bill: ");
        int bill = sc.nextInt();

        int friend = 0;

        System.out.print("Number of friend: ");
        if(sc.hasNextInt()){
            friend = sc.nextInt();
        }else {
            System.out.println("Invalid Input!!! Try Again");
            return;
        }
        //logic
        if( bill < 0 || friend <= 0 ){
            System.out.println("Invalid Input");
        }else{
            double share = bill / (double) friend;
            double remainder = bill % friend;
            int remainderPaise = (int)(remainder * 100);

            int wholeShare = bill / friend;

            System.out.printf("Share : %.2f%n", share);
            System.out.println("Whole Share : " + wholeShare);
            System.out.printf("Remainder Paise : %d", remainderPaise);
        }
        sc.close();
    }
}